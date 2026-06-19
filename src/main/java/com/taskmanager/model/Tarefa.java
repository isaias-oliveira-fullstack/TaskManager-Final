package com.taskmanager.model;

public class Tarefa {
    private int id;
    private String titulo, descricao;
    private boolean concluida;

    public Tarefa() {
    }

    public Tarefa(int id, String t, String d, boolean c) {
        this.id = id;
        titulo = t;
        descricao = d;
        concluida = c;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String v) {
        titulo = v;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String v) {
        descricao = v;
    }

    public boolean isConcluida() {
        return concluida;
    }

    public void setConcluida(boolean v) {
        concluida = v;
    }
}