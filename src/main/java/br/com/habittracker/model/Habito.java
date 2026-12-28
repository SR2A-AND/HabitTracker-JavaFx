package br.com.habittracker.model;

public class Habito{ 
    private String nome;
    private boolean status;


    public Habito(String nome){
        this.nome = nome;
        this.status = false;
    }

    public String getNome(){
        return nome;
    }

    public boolean getStatus(){
        return status;
    }

    public void setNome(String nome){
        this.nome = nome;
    }

    public void setStatus(boolean status){
        this.status = status;
    }

}

