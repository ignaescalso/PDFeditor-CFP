package controller;

import java.io.File;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.FileChooser;
import service.PdfService;

public class controller {

    @FXML
    private TextField txtNombre;

    @FXML
    private Label lblMensaje;

    private File pdfSeleccionado;

    @FXML
    private void generarPDF() {

        String nombre = txtNombre.getText().trim();

        if (nombre.isEmpty()) {

            lblMensaje.setText(
                    "Debe ingresar un nombre.");

            return;
        }

        try {

            PdfService pdfService =
                    new PdfService();

            pdfService.generarCertificado(
                    nombre);

            lblMensaje.setText(
                    "PDF generado correctamente.");

            txtNombre.clear();

        } catch (Exception e) {

            lblMensaje.setText(
                    "Error al generar PDF.");

            e.printStackTrace();
        }
    }

    @FXML
    private void seleccionarPDF() {

        FileChooser chooser =
                new FileChooser();

        chooser.setTitle(
                "Seleccionar PDF");

        chooser.getExtensionFilters().add(
                new FileChooser.ExtensionFilter(
                        "Archivos PDF",
                        "*.pdf"));

        pdfSeleccionado =
                chooser.showOpenDialog(null);

        if (pdfSeleccionado != null) {

            lblMensaje.setText(
                    "PDF seleccionado: "
                    + pdfSeleccionado.getName());

        } else {

            lblMensaje.setText(
                    "No se seleccionó ningún PDF.");
        }
    }

    @FXML
    private void modificarPDF() {

        if (pdfSeleccionado == null) {

            lblMensaje.setText(
                    "Debe seleccionar un PDF.");

            return;
        }

        String texto =
                txtNombre.getText().trim();

        if (texto.isEmpty()) {

            lblMensaje.setText(
                    "Ingrese un texto para agregar.");

            return;
        }

        try {

            PdfService pdfService =
                    new PdfService();

            pdfService.modificarPDF(
                    pdfSeleccionado.getAbsolutePath(),
                    texto);

            lblMensaje.setText(
                    "PDF modificado correctamente.");

            txtNombre.clear();

        } catch (Exception e) {

            lblMensaje.setText(
                    "Error al modificar PDF.");

            e.printStackTrace();
        }
    }
}