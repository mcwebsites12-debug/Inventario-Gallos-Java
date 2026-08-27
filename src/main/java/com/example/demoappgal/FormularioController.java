package com.example.demoappgal;

import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.scene.control.CheckBox;
import javafx.scene.control.TextArea;

public class FormularioController {

    // 1. Declarar el menú
    @FXML private ComboBox<String> cmbTipoGallo;

    // 2. Declarar campos comunes (Todos los tienen)
    @FXML private TextField txtID;
    @FXML private TextField txtPadre;
    @FXML private TextField txtMadre;
    @FXML private TextField txtCruzasLinea;

    // 3. Declarar campos específicos de SEMENTAL y GALLINA
    @FXML private TextField txtHijos;
    @FXML private TextField txtPorHijos;
    @FXML private TextField txtCriadero;
    @FXML private CheckBox chkDesechado;
    @FXML private CheckBox chkTransmiteEnfermedades;

    // 4. Declarar campos específicos de JUGADO
    @FXML private TextArea txtVacunasymedicamentos;
    @FXML private TextField txtHeridas;
    @FXML private TextArea txtLugaresPeleas;
    @FXML private TextField txtVecesPeleado;
    @FXML private TextField txtEdadJugado;


    // --- MAGIA 1: Llenar el menú al abrir la ventana ---
    @FXML
    public void initialize() {
        cmbTipoGallo.getItems().addAll("Gallo Semental", "Gallo Jugado", "Gallina");
        apagarCamposEspecificos();
    }

    // --- MAGIA 2: Poner en gris (Deshabilitar) ---
    @FXML
    public void actualizarCampos() {
        // Apagamos todo primero
        apagarCamposEspecificos();

        String tipoSeleccionado = cmbTipoGallo.getValue();

        if (tipoSeleccionado != null) {
            if (tipoSeleccionado.equals("Gallo Semental")) {
                // Encendemos SOLO lo de Semental
                txtHijos.setDisable(false);
                txtPorHijos.setDisable(false);
                txtCriadero.setDisable(false);
                chkDesechado.setDisable(false);
                chkTransmiteEnfermedades.setDisable(false);
            }
            else if (tipoSeleccionado.equals("Gallo Jugado")) {
                // Encendemos SOLO lo de Jugado
                txtVacunasymedicamentos.setDisable(false);
                txtHeridas.setDisable(false);
                txtLugaresPeleas.setDisable(false);
                txtVecesPeleado.setDisable(false);
                txtEdadJugado.setDisable(false);
            }
            else if (tipoSeleccionado.equals("Gallina")) {
                // ¡Agregado! Encendemos SOLO Hijos
                txtHijos.setDisable(false);
            }
        }
    }

    // Método para apagar todos los campos específicos de un jalón
    private void apagarCamposEspecificos() {
        // Apaga Semental y Gallina
        txtHijos.setDisable(true);
        txtPorHijos.setDisable(true);
        txtCriadero.setDisable(true);
        chkDesechado.setDisable(true);
        if (chkTransmiteEnfermedades != null) chkTransmiteEnfermedades.setDisable(true);

        // Apaga Jugado
        txtVacunasymedicamentos.setDisable(true);
        txtHeridas.setDisable(true);
        txtLugaresPeleas.setDisable(true);
        txtVecesPeleado.setDisable(true);
        txtEdadJugado.setDisable(true);
    }

    // --- MAGIA 3: El botón de Guardar y separar texto ---
    @FXML
    public void guardarAve() {
        String tipo = cmbTipoGallo.getValue();

        // Validación extra: Si le dan a guardar sin elegir tipo, no hace nada
        if (tipo == null) {
            System.out.println("Por favor, selecciona un tipo de ave.");
            return;
        }

        if (tipo.equals("Gallo Semental")) {
            // Separamos la lista de hijos por comas
            String[] listaDeHijos = txtHijos.getText().split(",");

            // Leemos los booleanos (CheckBox)
            boolean desechado = chkDesechado.isSelected();
            boolean transmite = chkTransmiteEnfermedades.isSelected();

            System.out.println("Guardando Semental...");
            for (String hijo : listaDeHijos) {
                System.out.println("- Hijo: " + hijo.trim());
            }
            System.out.println("- Desechado: " + desechado);
        }
        else if (tipo.equals("Gallo Jugado")) {
            // Separamos vacunas y lugares de pelea por comas
            String[] listaVacunas = txtVacunasymedicamentos.getText().split(",");
            String[] listaLugares = txtLugaresPeleas.getText().split(",");

            System.out.println("Guardando Gallo Jugado...");
            for (String lugar : listaLugares) {
                System.out.println("- Peleó en: " + lugar.trim());
            }
        }
        else if (tipo.equals("Gallina")) {
            // ¡Agregado! Lógica para guardar la Gallina
            String[] listaDeHijos = txtHijos.getText().split(",");

            System.out.println("Guardando Gallina...");
            for (String hijo : listaDeHijos) {
                System.out.println("- Hijo: " + hijo.trim());
            }
        }
    }
}