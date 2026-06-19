package com.taskmanager.controller;

import com.taskmanager.dao.TarefaDAO;
import com.taskmanager.model.Tarefa;
import javafx.collections.*;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class TelaPrincipalController {
    @FXML
    private TableView<Tarefa> tabela;

    @FXML
    public void atualizarLista() {
        tabela.setItems(FXCollections.observableArrayList(new TarefaDAO().listar()));
    }

    @FXML
    public void novaTarefa() {
        Alert a = new Alert(Alert.AlertType.INFORMATION, "Use cadastro.fxml como próxima etapa.");
        a.showAndWait();
    }

    @FXML
    public void initialize() {
        atualizarLista();
    }
}