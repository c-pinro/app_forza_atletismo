package com.Atletismo.forza.entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "tipo_entrenamiento")
public class TipoEntrenamiento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;

    @Column(name = "nota_previa")
    private String notaPrevia;

    @Column(name = "nota_final")
    private String notaFinal;

    @Column(name = "etiqueta_a")
    private String etiquetaA;

    @Column(name = "etiqueta_b")
    private String etiquetaB;

    @OneToMany(mappedBy = "tipoEntrenamiento")
    @JsonManagedReference("tipo-semanas")
    private List<Semana> semanas = new ArrayList<>();

    @OneToMany(mappedBy = "tipoEntrenamiento")
    @JsonManagedReference("tipo-sesiones")
    private List<Sesion> sesiones = new ArrayList<>();

    protected TipoEntrenamiento() {
    }

    public TipoEntrenamiento(String nombre, String notaPrevia, String notaFinal,
                             String etiquetaA, String etiquetaB) {
        this.nombre = nombre;
        this.notaPrevia = notaPrevia;
        this.notaFinal = notaFinal;
        this.etiquetaA = etiquetaA;
        this.etiquetaB = etiquetaB;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getNotaPrevia() {
        return notaPrevia;
    }

    public void setNotaPrevia(String notaPrevia) {
        this.notaPrevia = notaPrevia;
    }

    public String getNotaFinal() {
        return notaFinal;
    }

    public void setNotaFinal(String notaFinal) {
        this.notaFinal = notaFinal;
    }

    public String getEtiquetaA() {
        return etiquetaA;
    }

    public void setEtiquetaA(String etiquetaA) {
        this.etiquetaA = etiquetaA;
    }

    public String getEtiquetaB() {
        return etiquetaB;
    }

    public void setEtiquetaB(String etiquetaB) {
        this.etiquetaB = etiquetaB;
    }

    public List<Semana> getSemanas() {
        return semanas;
    }

    public void setSemanas(List<Semana> semanas) {
        this.semanas = semanas;
    }

    public List<Sesion> getSesiones() {
        return sesiones;
    }

    public void setSesiones(List<Sesion> sesiones) {
        this.sesiones = sesiones;
    }
}