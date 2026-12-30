package br.com.habittracker.controller;


import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import br.com.habittracker.model.Habito;
import java.util.ArrayList;
import java.util.List;
import javafx.scene.control.ListView;

public class Controller {
    @FXML
    private Label mensagem;

    @FXML 
    private TextField campoHabito;

    @FXML
    private ListView<String> listaHabitos;

    private List<Habito> habitos = new ArrayList<>();

    @FXML
    public void adicionarHabito() {
        String nome = campoHabito.getText().trim();

        if (nome.isEmpty()) {
            mensagem.setText("Atenção! Nome do hábito não pode estar vazio.");
        } else {
            Habito habito = new Habito(nome);
            habitos.add(habito);
            listaHabitos.getItems().add(habito.getNome());
            campoHabito.clear();
            mensagem.setText("Hábito adicionado: " + nome);
        }
    }

    @FXML
    public void concluirHabito() {
        int indice = listaHabitos.getSelectionModel().getSelectedIndex();

        if (indice == -1) {
            mensagem.setText("Selecione um hábito primeiro.");
        } else {
            Habito habito = habitos.get(indice);

            habito.setStatus(!habito.getStatus());

            if (habito.getStatus()) {
                listaHabitos.getItems().set( indice, "✓ " + habito.getNome());
            } else {
                listaHabitos.getItems().set(indice, habito.getNome());
            }
        }
    }
}