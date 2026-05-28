package model;

public class Cromo {
    private String id;
    private String nombre;
    private String seleccion;
    private boolean esEspecial;

    public Cromo(String id, String nombre, String seleccion, boolean esEspecial) {
        this.id = id;
        this.nombre = nombre;
        this.seleccion = seleccion;
        this.esEspecial = esEspecial;
    }

    public String getId() { return id; }
    public String getNombre() { return nombre; }
    public String getSeleccion() { return seleccion; }
    public boolean isEsEspecial() { return esEspecial; }
}