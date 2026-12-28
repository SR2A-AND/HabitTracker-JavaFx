package br.com.habittracker.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class Controller {
    @FXML
    private Label mensagem;

    @FXML 
    private Button botao;

    @FXML 
    private TextField campoHabito;

    @FXML
    public void mostrarMensagem() {
        mensagem.setText("Meu primeiro evento no javafx!");
    }

    @FXML
    public void adicionarHabito() {
    String nome = campoHabito.getText().trim();

    if (nome.isEmpty()) {
        mensagem.setText("Atenção! Nome do hábito não pode estar vazio.");
    } else {
        mensagem.setText("Hábito adicionado: " + nome);
        campoHabito.clear();
    }
}
}