package com.taskmanager.dao;

import com.taskmanager.database.DatabaseConnection;
import com.taskmanager.model.Tarefa;
import java.sql.*;
import java.util.*;

public class TarefaDAO {
    public TarefaDAO() {
        try (var c = DatabaseConnection.getConnection(); var s = c.createStatement()) {
            s.execute(
                    "CREATE TABLE IF NOT EXISTS tarefa(id INTEGER PRIMARY KEY AUTOINCREMENT,titulo TEXT,descricao TEXT,concluida INTEGER)");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void salvar(Tarefa t) {
        try (var c = DatabaseConnection.getConnection();
                var p = c.prepareStatement("INSERT INTO tarefa(titulo,descricao,concluida) VALUES(?,?,?)")) {
            p.setString(1, t.getTitulo());
            p.setString(2, t.getDescricao());
            p.setInt(3, t.isConcluida() ? 1 : 0);
            p.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Tarefa> listar() {
        List<Tarefa> l = new ArrayList<>();
        try (var c = DatabaseConnection.getConnection();
                var p = c.prepareStatement("SELECT * FROM tarefa");
                var r = p.executeQuery()) {
            while (r.next())
                l.add(new Tarefa(r.getInt("id"), r.getString("titulo"), r.getString("descricao"),
                        r.getInt("concluida") == 1));
        } catch (Exception e) {
            e.printStackTrace();
        }
        return l;
    }
}