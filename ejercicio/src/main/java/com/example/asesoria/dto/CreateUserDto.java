package com.example.asesoria.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class CreateUserDto {
    @NotBlank(message = "El nombre es necesario")
    @Size(min = 2,max = 40, message = "min 2 y max 40 para el nombre")
    private String nombre;

    @NotBlank(message="El telefono es obligatorio")
    @Size(min=7,max=15,message="El numero tiene que estar entre 10 y 12 digitos")
    private String telefono;

    public CreateUserDto(String nombre, String telefono) {
        this.nombre = nombre;
        this.telefono = telefono;
    }

    public CreateUserDto() {
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }
}
