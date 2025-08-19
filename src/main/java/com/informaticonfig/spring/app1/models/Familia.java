package com.informaticonfig.spring.app1.models;

public class Familia {
private String nombre;
private String apellido;
private String parentesco;
private int edad;
public Familia() {
}
public Familia(String nombre, String apellido, String parentesco, int edad) {
    this.nombre = nombre;
    this.apellido = apellido;
    this.parentesco = parentesco;
    this.edad = edad;
}
public String getNombre() {
    return nombre;
}
public void setNombre(String nombre) {
    this.nombre = nombre;
}
public String getApellido() {
    return apellido;
}
public void setApellido(String apellido) {
    this.apellido = apellido;
}
public String getParentesco() {
    return parentesco;
}
public void setParentesco(String parentesco) {
    this.parentesco = parentesco;
}
public int getEdad() {
    return edad;
}
public void setEdad(int edad) {
    this.edad = edad;
}

}
