package co.edu.uniquindio.poo;

public class Mascota {
    private String nombre;
    private String especie;
    private String raza;
    private int edad;
    private String id;
    private Propietario propietario;


    public Mascota(String nombre,String especie,String raza,int edad,String id,Propietario propietario){
        this.nombre = nombre;
        this.especie = especie;
        this.raza = raza;
        this.edad = edad;
        this.id = id;
        this.propietario = propietario;
    }

    public String getNombre(){
        return nombre;
    }
    public String getEspecie(){
        return especie;
    }
    public String getRaza(){
        return raza;
    }
    public int getEdad(){
        return edad;
    }
    public String getId(){
        return id;
    }
    public void setNombre (String nombre){
        this.nombre = nombre;
    }
    public void setEspecie(String especie){
        this.especie = especie;
    }
    public void setRaza(String raza){
        this.raza = raza;
    }
    public void setEdad(int edad){
        this.edad = edad;
    }
    public void getId(String id){
        this.id = id;
    }
    public Propietario getDueño() {
        return propietario;
    }

    @Override
    public String toString(){
        return "Mascota {\n Nombre: " + nombre + "\n Especie: " + especie + "\n Raza: " + raza + "\n Edad: " + edad + "\n Id: " + id + "\n Dueño: " + propietario.getNombre() + "\n" + "}";
}

}
