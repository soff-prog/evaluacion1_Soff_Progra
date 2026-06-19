package com.itsqmet.evaluacion1soffp.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.Optional;

@Entity
@Table (name = "vehiculo")
public class Vehiculo {

    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "El campo modelo no puede ir vacio")
    @Size(min = 3, max = 100, message = "El nombre no cumple con el rango de 3 a 100 caracteres")
    private String modelo;

    @NotNull(message = "El campo es obligatorio")
    @NotBlank(message = "El campo categoria no puede ir vacio")
    private String categoria;

    @Size(min = 1, max = 255, message = "Excedio el limite de caracteres")
    private String descripcion;

    @NotNull(message = "El precio por dia no puede ir en blanco")
    @Min(value = 1, message = "El precio debe ser mayor a 0")
    private Double precioPorDia;

    @NotNull(message = "El campo unidades Disponibles no puede estar vacio")
    @Min(value = 0, message = "Las unidades deben ser mayor o igual a 0")
    private Integer unidadesDisponibles;

    public Vehiculo() {
    }

    public Vehiculo(Long id, String modelo, String categoria, String descripcion, Double precioPorDia, Integer unidadesDisponibles) {
        this.id = id;
        this.modelo = modelo;
        this.categoria = categoria;
        this.descripcion = descripcion;
        this.precioPorDia = precioPorDia;
        this.unidadesDisponibles = unidadesDisponibles;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Double getPrecioPorDia() {
        return precioPorDia;
    }

    public void setPrecioPorDia(Double precioPorDia) {
        this.precioPorDia = precioPorDia;
    }

    public Integer getUnidadesDisponibles() {
        return unidadesDisponibles;
    }

    public void setUnidadesDisponibles(Integer unidadesDisponibles) {
        this.unidadesDisponibles = unidadesDisponibles;
    }
}
