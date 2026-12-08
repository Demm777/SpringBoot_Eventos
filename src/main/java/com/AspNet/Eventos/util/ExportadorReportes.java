package com.AspNet.Eventos.util;

import com.AspNet.Eventos.dto.EquipoDetalleDTO;
import com.AspNet.Eventos.dto.TorneoEquiposReporteDTO;
import com.AspNet.Eventos.model.Equipo;
import com.AspNet.Eventos.model.Torneo;
import com.lowagie.text.Document;
import com.lowagie.text.Font;
import com.lowagie.text.FontFactory;
import com.lowagie.text.PageSize;
import com.lowagie.text.Paragraph;
import com.lowagie.text.Phrase;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.awt.Color;
import java.io.OutputStream;
import java.text.SimpleDateFormat;
import java.util.List;

public class ExportadorReportes {

    // =========================================================================
    // 1. REPORTE DE EQUIPOS POR TORNEO (EXCEL / PDF)
    // =========================================================================

    public static void exportarTorneoEquiposExcel(TorneoEquiposReporteDTO dto, OutputStream outputStream) throws Exception {
        try (Workbook workbook = new XSSFWorkbook()) {
            Sheet hoja = workbook.createSheet("Equipos por Torneo");
            CellStyle estiloHeader = crearEstiloEncabezado(workbook);

            CellStyle estiloNegrita = workbook.createCellStyle();
            org.apache.poi.ss.usermodel.Font fuenteNegrita = workbook.createFont();
            fuenteNegrita.setBold(true);
            estiloNegrita.setFont(fuenteNegrita);

            int rowIdx = 0;

            Row filaTitulo = hoja.createRow(rowIdx++);
            Cell cellTitulo = filaTitulo.createCell(0);
            cellTitulo.setCellValue("REPORTE OFICIAL DE EQUIPOS POR TORNEO");
            cellTitulo.setCellStyle(estiloHeader);

            rowIdx++;

            Row rTorneo = hoja.createRow(rowIdx++);
            Cell cT1 = rTorneo.createCell(0); cT1.setCellValue("Torneo:"); cT1.setCellStyle(estiloNegrita);
            rTorneo.createCell(1).setCellValue(dto.getNombreTorneo() != null ? dto.getNombreTorneo() : "N/A");

            Row rCat = hoja.createRow(rowIdx++);
            Cell cC1 = rCat.createCell(0); cC1.setCellValue("Categoría:"); cC1.setCellStyle(estiloNegrita);
            rCat.createCell(1).setCellValue(dto.getCategoriaTorneo() != null ? dto.getCategoriaTorneo() : "N/A");

            Row rMun = hoja.createRow(rowIdx++);
            Cell cM1 = rMun.createCell(0); cM1.setCellValue("Municipio Sede:"); cM1.setCellStyle(estiloNegrita);
            rMun.createCell(1).setCellValue(dto.getMunicipioTorneo() != null ? dto.getMunicipioTorneo() : "N/A");

            rowIdx++;

            String[] columnas = {"ID Equipo", "Nombre Equipo", "Disciplina", "Localidad", "Entrenador Responsable", "Celular Entrenador"};
            Row filaHeader = hoja.createRow(rowIdx++);
            for (int i = 0; i < columnas.length; i++) {
                Cell celda = filaHeader.createCell(i);
                celda.setCellValue(columnas[i]);
                celda.setCellStyle(estiloHeader);
            }

            if (dto.getEquiposInscritos() != null && !dto.getEquiposInscritos().isEmpty()) {
                for (EquipoDetalleDTO eq : dto.getEquiposInscritos()) {
                    Row fila = hoja.createRow(rowIdx++);
                    fila.createCell(0).setCellValue(eq.getIdEquipo() != null ? eq.getIdEquipo() : 0);
                    fila.createCell(1).setCellValue(eq.getNombreEquipo() != null ? eq.getNombreEquipo() : "N/A");
                    fila.createCell(2).setCellValue(eq.getDisciplina() != null ? eq.getDisciplina() : "N/A");
                    fila.createCell(3).setCellValue(eq.getLocalidad() != null ? eq.getLocalidad() : "N/A");
                    fila.createCell(4).setCellValue(eq.getNombreEntrenador() != null ? eq.getNombreEntrenador() : "Sin Entrenador");
                    fila.createCell(5).setCellValue(eq.getCelularEntrenador() != null ? eq.getCelularEntrenador() : "N/A");
                }
            } else {
                Row filaVacia = hoja.createRow(rowIdx++);
                filaVacia.createCell(0).setCellValue("No hay equipos inscritos registrados para este torneo.");
            }

            for (int i = 0; i < columnas.length; i++) {
                hoja.autoSizeColumn(i);
            }
            workbook.write(outputStream);
        }
    }

    public static void exportarTorneoEquiposPDF(TorneoEquiposReporteDTO dto, OutputStream outputStream) throws Exception {
        Document document = new Document(PageSize.A4.rotate());
        PdfWriter.getInstance(document, outputStream);
        document.open();

        Font fuenteTitulo = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 16, Color.BLUE);
        Paragraph titulo = new Paragraph("Reporte Oficial de Equipos - " + (dto.getNombreTorneo() != null ? dto.getNombreTorneo() : ""), fuenteTitulo);
        titulo.setAlignment(Paragraph.ALIGN_CENTER);
        titulo.setSpacingAfter(12);
        document.add(titulo);

        Font fuenteEtiqueta = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 11, Color.BLACK);
        Font fuenteValor = FontFactory.getFont(FontFactory.HELVETICA, 11, Color.DARK_GRAY);

        Paragraph info = new Paragraph();
        info.setSpacingAfter(15);
        info.add(new Phrase("Categoría: ", fuenteEtiqueta));
        info.add(new Phrase((dto.getCategoriaTorneo() != null ? dto.getCategoriaTorneo() : "N/A") + "    |    ", fuenteValor));
        info.add(new Phrase("Municipio Sede: ", fuenteEtiqueta));
        info.add(new Phrase((dto.getMunicipioTorneo() != null ? dto.getMunicipioTorneo() : "N/A") + "\n", fuenteValor));
        info.add(new Phrase("Total Equipos Inscritos: ", fuenteEtiqueta));
        info.add(new Phrase(String.valueOf(dto.getEquiposInscritos() != null ? dto.getEquiposInscritos().size() : 0), fuenteValor));
        document.add(info);

        PdfPTable tabla = new PdfPTable(6);
        tabla.setWidthPercentage(100);
        tabla.setWidths(new float[]{1.2f, 3f, 2.5f, 2.5f, 3.5f, 2.5f});

        Font fuenteCabecera = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 10, Color.WHITE);
        Color colorCabecera = new Color(41, 128, 185);

        String[] columnas = {"ID", "Nombre Equipo", "Disciplina", "Localidad", "Entrenador Responsable", "Celular"};
        for (String col : columnas) {
            PdfPCell celda = new PdfPCell(new Phrase(col, fuenteCabecera));
            celda.setBackgroundColor(colorCabecera);
            celda.setPadding(6);
            celda.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
            tabla.addCell(celda);
        }

        Font fuenteCuerpo = FontFactory.getFont(FontFactory.HELVETICA, 9, Color.BLACK);
        if (dto.getEquiposInscritos() != null && !dto.getEquiposInscritos().isEmpty()) {
            for (EquipoDetalleDTO eq : dto.getEquiposInscritos()) {
                tabla.addCell(new Phrase(String.valueOf(eq.getIdEquipo() != null ? eq.getIdEquipo() : ""), fuenteCuerpo));
                tabla.addCell(new Phrase(eq.getNombreEquipo() != null ? eq.getNombreEquipo() : "N/A", fuenteCuerpo));
                tabla.addCell(new Phrase(eq.getDisciplina() != null ? eq.getDisciplina() : "N/A", fuenteCuerpo));
                tabla.addCell(new Phrase(eq.getLocalidad() != null ? eq.getLocalidad() : "N/A", fuenteCuerpo));
                tabla.addCell(new Phrase(eq.getNombreEntrenador() != null ? eq.getNombreEntrenador() : "Sin Entrenador", fuenteCuerpo));
                tabla.addCell(new Phrase(eq.getCelularEntrenador() != null ? eq.getCelularEntrenador() : "N/A", fuenteCuerpo));
            }
        } else {
            PdfPCell celdaVacia = new PdfPCell(new Phrase("No hay equipos inscritos registrados para este torneo.", fuenteCuerpo));
            celdaVacia.setColspan(6);
            celdaVacia.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
            tabla.addCell(celdaVacia);
        }

        document.add(tabla);
        document.close();
    }

    // =========================================================================
    // 2. LISTADO GENERAL DE EQUIPOS / TORNEOS (EXCEL / PDF)
    // =========================================================================

    public static void exportarEquiposExcel(List<Equipo> equipos, String tituloReporte, OutputStream outputStream) throws Exception {
        try (Workbook workbook = new XSSFWorkbook()) {
            Sheet hoja = workbook.createSheet("Equipos");
            CellStyle estiloHeader = crearEstiloEncabezado(workbook);

            Row filaTitulo = hoja.createRow(0);
            Cell cellTitulo = filaTitulo.createCell(0);
            cellTitulo.setCellValue(tituloReporte);
            cellTitulo.setCellStyle(estiloHeader);

            String[] columnas = {"ID", "Nombre", "Disciplina", "Localidad", "Entrenador", "Celular"};
            Row filaHeader = hoja.createRow(2);
            for (int i = 0; i < columnas.length; i++) {
                Cell celda = filaHeader.createCell(i);
                celda.setCellValue(columnas[i]);
                celda.setCellStyle(estiloHeader);
            }

            int numFila = 3;
            if (equipos != null) {
                for (Equipo e : equipos) {
                    Row fila = hoja.createRow(numFila++);
                    fila.createCell(0).setCellValue(e.getIdEquipo() != null ? e.getIdEquipo() : 0);
                    fila.createCell(1).setCellValue(e.getNombre() != null ? e.getNombre() : "N/A");
                    fila.createCell(2).setCellValue(e.getDisciplina() != null ? e.getDisciplina() : "N/A");
                    fila.createCell(3).setCellValue(e.getLocalidad() != null ? e.getLocalidad() : "N/A");

                    String entrenador = (e.getEntrenador() != null)
                            ? e.getEntrenador().getNombres() + " " + e.getEntrenador().getApellidos()
                            : "Sin Entrenador";
                    String celular = (e.getEntrenador() != null && e.getEntrenador().getCelular() != null)
                            ? e.getEntrenador().getCelular()
                            : "N/A";

                    fila.createCell(4).setCellValue(entrenador);
                    fila.createCell(5).setCellValue(celular);
                }
            }

            for (int i = 0; i < columnas.length; i++) {
                hoja.autoSizeColumn(i);
            }
            workbook.write(outputStream);
        }
    }

    public static void exportarEquiposPDF(List<Equipo> equipos, String tituloReporte, OutputStream outputStream) throws Exception {
        Document document = new Document(PageSize.A4.rotate());
        PdfWriter.getInstance(document, outputStream);
        document.open();

        Font fuenteTitulo = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 16, Color.BLUE);
        Paragraph titulo = new Paragraph(tituloReporte, fuenteTitulo);
        titulo.setAlignment(Paragraph.ALIGN_CENTER);
        titulo.setSpacingAfter(20);
        document.add(titulo);

        PdfPTable tabla = new PdfPTable(6);
        tabla.setWidthPercentage(100);
        tabla.setWidths(new float[]{1.2f, 3f, 2.5f, 2.5f, 3.5f, 2.5f});

        Font fuenteCabecera = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 10, Color.WHITE);
        Color colorCabecera = new Color(41, 128, 185);

        String[] columnas = {"ID", "Nombre", "Disciplina", "Localidad", "Entrenador", "Celular"};
        for (String col : columnas) {
            PdfPCell celda = new PdfPCell(new Phrase(col, fuenteCabecera));
            celda.setBackgroundColor(colorCabecera);
            celda.setPadding(6);
            celda.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
            tabla.addCell(celda);
        }

        Font fuenteCuerpo = FontFactory.getFont(FontFactory.HELVETICA, 9, Color.BLACK);
        if (equipos != null) {
            for (Equipo e : equipos) {
                tabla.addCell(new Phrase(String.valueOf(e.getIdEquipo() != null ? e.getIdEquipo() : ""), fuenteCuerpo));
                tabla.addCell(new Phrase(e.getNombre() != null ? e.getNombre() : "N/A", fuenteCuerpo));
                tabla.addCell(new Phrase(e.getDisciplina() != null ? e.getDisciplina() : "N/A", fuenteCuerpo));
                tabla.addCell(new Phrase(e.getLocalidad() != null ? e.getLocalidad() : "N/A", fuenteCuerpo));

                String entrenador = (e.getEntrenador() != null)
                        ? e.getEntrenador().getNombres() + " " + e.getEntrenador().getApellidos()
                        : "Sin Entrenador";
                String celular = (e.getEntrenador() != null && e.getEntrenador().getCelular() != null)
                        ? e.getEntrenador().getCelular()
                        : "N/A";

                tabla.addCell(new Phrase(entrenador, fuenteCuerpo));
                tabla.addCell(new Phrase(celular, fuenteCuerpo));
            }
        }

        document.add(tabla);
        document.close();
    }

    public static void exportarTorneosExcel(List<Torneo> torneos, String tituloReporte, OutputStream outputStream) throws Exception {
        try (Workbook workbook = new XSSFWorkbook()) {
            Sheet hoja = workbook.createSheet("Torneos");
            CellStyle estiloHeader = crearEstiloEncabezado(workbook);

            Row filaTitulo = hoja.createRow(0);
            Cell cellTitulo = filaTitulo.createCell(0);
            cellTitulo.setCellValue(tituloReporte);
            cellTitulo.setCellStyle(estiloHeader);

            String[] columnas = {"ID", "Nombre", "Categoría", "Fecha Inicio", "Fecha Fin", "Municipio"};
            Row filaHeader = hoja.createRow(2);
            for (int i = 0; i < columnas.length; i++) {
                Cell celda = filaHeader.createCell(i);
                celda.setCellValue(columnas[i]);
                celda.setCellStyle(estiloHeader);
            }

            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            int numFila = 3;
            if (torneos != null) {
                for (Torneo t : torneos) {
                    Row fila = hoja.createRow(numFila++);
                    fila.createCell(0).setCellValue(t.getIdTorneo() != null ? t.getIdTorneo() : 0);
                    fila.createCell(1).setCellValue(t.getNombre() != null ? t.getNombre() : "N/A");
                    fila.createCell(2).setCellValue(t.getCategoria() != null ? t.getCategoria() : "N/A");
                    fila.createCell(3).setCellValue(t.getFechaInicio() != null ? sdf.format(t.getFechaInicio()) : "N/A");
                    fila.createCell(4).setCellValue(t.getFechaFin() != null ? sdf.format(t.getFechaFin()) : "N/A");
                    fila.createCell(5).setCellValue(t.getMunicipio() != null ? t.getMunicipio().getNombre() : "N/A");
                }
            }

            for (int i = 0; i < columnas.length; i++) {
                hoja.autoSizeColumn(i);
            }
            workbook.write(outputStream);
        }
    }

    public static void exportarTorneosPDF(List<Torneo> torneos, String tituloReporte, OutputStream outputStream) throws Exception {
        Document document = new Document(PageSize.A4.rotate());
        PdfWriter.getInstance(document, outputStream);
        document.open();

        Font fuenteTitulo = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 16, Color.BLUE);
        Paragraph titulo = new Paragraph(tituloReporte, fuenteTitulo);
        titulo.setAlignment(Paragraph.ALIGN_CENTER);
        titulo.setSpacingAfter(20);
        document.add(titulo);

        PdfPTable tabla = new PdfPTable(6);
        tabla.setWidthPercentage(100);
        tabla.setWidths(new float[]{1.2f, 3f, 2.5f, 2.5f, 2.5f, 3f});

        Font fuenteCabecera = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 10, Color.WHITE);
        Color colorCabecera = new Color(41, 128, 185);

        String[] columnas = {"ID", "Nombre", "Categoría", "Fecha Inicio", "Fecha Fin", "Municipio"};
        for (String col : columnas) {
            PdfPCell celda = new PdfPCell(new Phrase(col, fuenteCabecera));
            celda.setBackgroundColor(colorCabecera);
            celda.setPadding(6);
            celda.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
            tabla.addCell(celda);
        }

        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        Font fuenteCuerpo = FontFactory.getFont(FontFactory.HELVETICA, 9, Color.BLACK);
        if (torneos != null) {
            for (Torneo t : torneos) {
                tabla.addCell(new Phrase(String.valueOf(t.getIdTorneo() != null ? t.getIdTorneo() : ""), fuenteCuerpo));
                tabla.addCell(new Phrase(t.getNombre() != null ? t.getNombre() : "N/A", fuenteCuerpo));
                tabla.addCell(new Phrase(t.getCategoria() != null ? t.getCategoria() : "N/A", fuenteCuerpo));
                tabla.addCell(new Phrase(t.getFechaInicio() != null ? sdf.format(t.getFechaInicio()) : "N/A", fuenteCuerpo));
                tabla.addCell(new Phrase(t.getFechaFin() != null ? sdf.format(t.getFechaFin()) : "N/A", fuenteCuerpo));
                tabla.addCell(new Phrase(t.getMunicipio() != null ? t.getMunicipio().getNombre() : "N/A", fuenteCuerpo));
            }
        }

        document.add(tabla);
        document.close();
    }

    private static CellStyle crearEstiloEncabezado(Workbook workbook) {
        CellStyle estiloHeader = workbook.createCellStyle();
        org.apache.poi.ss.usermodel.Font fuenteHeader = workbook.createFont();
        fuenteHeader.setBold(true);
        fuenteHeader.setColor(IndexedColors.WHITE.getIndex());
        estiloHeader.setFont(fuenteHeader);
        estiloHeader.setFillForegroundColor(IndexedColors.DARK_BLUE.getIndex());
        estiloHeader.setFillPattern(FillPatternType.SOLID_FOREGROUND);
        return estiloHeader;
    }
}