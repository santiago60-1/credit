package com.coopcredit.infrastructure.persistence.jpa.member;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "members", uniqueConstraints = @UniqueConstraint(columnNames = "documento"))
public class MemberEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @Column(nullable = false, unique = true)
    private String documento;

    @Column(nullable = false)
    private String nombre;

    @Column(nullable = false)
    private double salario;

    @Column(nullable = false)
    private LocalDate fechaAfiliacion;

    @Column(nullable = false)
    private String estado;

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getDocumento() { return documento; }
    public void setDocumento(String documento) { this.documento = documento; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public double getSalario() { return salario; }
    public void setSalario(double salario) { this.salario = salario; }
    public LocalDate getFechaAfiliacion() { return fechaAfiliacion; }
    public void setFechaAfiliacion(LocalDate fechaAfiliacion) { this.fechaAfiliacion = fechaAfiliacion; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
}
