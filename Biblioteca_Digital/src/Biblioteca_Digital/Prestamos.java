package Biblioteca_Digital;



import public class Socio;
import public class   Libro;



public class Prestamos {
    private String inventario;
    private String Pedidor;
    private boolean Estado;
    /*inventario es el material bibliográfico que estamos prestando con nombre y numero identificador,
    El Pedidor es el socio que lo esta resiviendo con nombre y NumeroSocio,
    El Estado es si esta siendo prestado o no, verdadero SI, falso NO*/

    public void setInventario(String Titulo, int NumeroIdentificador, String TipodeLibro){
        this.inventario = ("Titulo:" + Titulo) + ("numerIDE:" + NumeroIdentificador) + ("Tipo:" + TipodeLibro);
    }
    public String getInventario(String inventario){
        return inventario;
    }
    public void setPedidor(String Nombre , int NumeroSocio){
        this.Pedidor ="Nombre Socio" + Nombre + " numero Socio" + NumeroSocio;

    }
    public String  getPedidor(String Pedidor){
        return Pedidor;
    }
    public void setEstado(boolean estado){
        this.Estado=estado;
    }
    public boolean getEstado(boolean estado){
        return estado;
    }

}
