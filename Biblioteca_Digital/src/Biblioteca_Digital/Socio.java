package Biblioteca_Digital;

public class Socio {
    private String Nombre;
    private  int NumeroSocio;

    public void setNombre(String nombre) {
        this.Nombre = nombre;
    }
    public String getNombre(String nombre){
        return nombre;
    }

    public void setNumeroSocio(int numeroSocio) {
        if (numeroSocio > 0){
            this.NumeroSocio = numeroSocio;}
    }
    public int getNumeroSocio(int numeroSocio){
        return numeroSocio;
    }
}
