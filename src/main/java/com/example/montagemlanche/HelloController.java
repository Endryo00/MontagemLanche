package com.example.montagemlanche;


import javafx.fxml.FXML;
import javafx.scene.control.*;

public class HelloController {

    @FXML
    private TextField txtNome;

    @FXML
    private ComboBox<String> comboPao;

    @FXML
    private RadioButton rbBovina, rbFrango, rbSoja;

    @FXML
    private CheckBox cbQueijo, cbBacon, cbSalada, cbMolho;

    @FXML
    private Label lblResultado;

    @FXML
    public void initialize() {

        comboPao.getItems().addAll(
                "Francês",
                "Integral",
                "Australiano"
        );

        ToggleGroup grupoCarne = new ToggleGroup();
        rbBovina.setToggleGroup(grupoCarne);
        rbFrango.setToggleGroup(grupoCarne);
        rbSoja.setToggleGroup(grupoCarne);
    }

    @FXML
    protected void onGerarPedido() {

        String nome = txtNome.getText();
        String pao = comboPao.getValue();

        String carne = "";
        if (rbBovina.isSelected()) carne = "bovina";
        else if (rbFrango.isSelected()) carne = "de frango";
        else if (rbSoja.isSelected()) carne = "de soja";

        String adicionais = "";

        if (cbQueijo.isSelected()) adicionais += "queijo, ";
        if (cbBacon.isSelected()) adicionais += "bacon, ";
        if (cbSalada.isSelected()) adicionais += "salada, ";
        if (cbMolho.isSelected()) adicionais += "molho, ";

        if (adicionais.endsWith(", ")) {
            adicionais = adicionais.substring(0, adicionais.length() - 2);
        }

        if (nome.isEmpty() || pao == null || carne.isEmpty()) {
            lblResultado.setText("Preencha todas as opções obrigatórias!");
            return;
        }

        String texto = "Pedido de " + nome + ": pão " + pao.toLowerCase()
                + " com carne " + carne;

        if (!adicionais.isEmpty()) {
            texto += ", com " + adicionais + ".";
        } else {
            texto += ".";
        }

        lblResultado.setText(texto);
    }
}