package com.Atletismo.forza.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "sesion")
public class Sesion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "tipo_entrenamiento_id", nullable = false)
    @JsonBackReference("tipo-sesiones")
    private TipoEntrenamiento tipoEntrenamiento;

    private Integer circuito;

    @OneToMany(mappedBy = "sesion")
    @JsonManagedReference("sesion-lineas")
    private List<LineaEjercicio> lineasEjercicio = new ArrayList<>();

    protected Sesion() {
    }

    public Sesion(TipoEntrenamiento tipoEntrenamiento, Integer circuito) {
        this.tipoEntrenamiento = tipoEntrenamiento;
        this.circuito = circuito;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public TipoEntrenamiento getTipoEntrenamiento() {
        return tipoEntrenamiento;
    }

    public void setTipoEntrenamiento(TipoEntrenamiento tipoEntrenamiento) {
        this.tipoEntrenamiento = tipoEntrenamiento;
    }

    public Integer getCircuito() {
        return circuito;
    }

    public void setCircuito(Integer circuito) {
        this.circuito = circuito;
    }

    public List<LineaEjercicio> getLineasEjercicio() {
        return lineasEjercicio;
    }

    public void setLineasEjercicio(List<LineaEjercicio> lineasEjercicio) {
        this.lineasEjercicio = lineasEjercicio;
    }
}