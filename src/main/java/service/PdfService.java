package service;

import java.io.File;
import java.io.IOException;
import java.time.LocalDate;

import org.apache.pdfbox.Loader;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.PDPageContentStream.AppendMode;
import org.apache.pdfbox.pdmodel.font.Standard14Fonts;
import org.apache.pdfbox.pdmodel.font.PDType1Font;

public class PdfService {

    public void generarCertificado(String nombre) throws IOException {

        PDDocument documento = new PDDocument();

        PDPage pagina = new PDPage();
        documento.addPage(pagina);

        PDPageContentStream contenido =
                new PDPageContentStream(documento, pagina);

        contenido.beginText();

        contenido.setFont(
                new PDType1Font(Standard14Fonts.FontName.HELVETICA_BOLD),
                24);

        contenido.newLineAtOffset(180, 700);
        contenido.showText("CERTIFICADO");

        contenido.newLineAtOffset(-100, -80);

        contenido.setFont(
                new PDType1Font(Standard14Fonts.FontName.HELVETICA),
                14);

        contenido.showText("Se certifica que " + nombre);

        contenido.newLineAtOffset(0, -30);

        contenido.showText(
                "completo satisfactoriamente el curso de Java.");

        contenido.newLineAtOffset(0, -50);

        contenido.showText("Fecha: " + LocalDate.now());

        contenido.endText();
        contenido.close();

        String nombreArchivo =
                "Certificado_" +
                nombre.replace(" ", "_") +
                ".pdf";

        documento.save(nombreArchivo);
        documento.close();
    }

    public void modificarPDF(String rutaPDF, String texto)
            throws IOException {

        try (PDDocument documento =
                     Loader.loadPDF(new File(rutaPDF))) {

            PDPage pagina = documento.getPage(0);

            try (PDPageContentStream contenido =
                         new PDPageContentStream(
                                 documento,
                                 pagina,
                                 AppendMode.APPEND,
                                 true)) {

                contenido.beginText();

                contenido.setFont(
                        new PDType1Font(
                                Standard14Fonts.FontName.HELVETICA_BOLD),
                        14);

                contenido.newLineAtOffset(50, 80);

                contenido.showText(texto);

                contenido.endText();
            }

            String nuevoNombre =
                    rutaPDF.replace(
                            ".pdf",
                            "_Modificado.pdf");

            documento.save(nuevoNombre);
        }
    }
}