package Biblioteca_Digital;

public class Libro {
    public String Titulo;
    private String TipodeLibro;
    private int NumeroIdentificador; /* necessitamos un numero para identificar cada libro de manera indibidual */

    public void setTitulo(String titulo){
        this.Titulo=titulo;
    }

    public String getTitulo(String titulo){
        return titulo;
    }

    public void setTipodeLibro(String tipodeLibro){
        this.TipodeLibro=tipodeLibro;
    }

    public String getTipodeLibro(String tipodeLibro){
        return tipodeLibro;
    }

    public void setNumeroIdentificador(int numeroIdentificador){
        this.NumeroIdentificador=numeroIdentificador;
    }

    public int getNumeroIdentificador(int numeroIdentificador){
        return numeroIdentificador;
    }
}
