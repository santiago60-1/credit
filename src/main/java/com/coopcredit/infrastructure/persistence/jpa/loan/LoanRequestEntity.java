package com.coopcredit.infrastructure.persistence.jpa.loan;

import jakarta.persistence.*;
import com.coopcredit.domain.model.loan.LoanRequestStatus;
import com.coopcredit.infrastructure.persistence.jpa.member.MemberEntity;
import com.coopcredit.infrastructure.persistence.jpa.risk.RiskEvaluationEntity;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "loan_requests")
public class LoanRequestEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "member_id")
    private MemberEntity member;

    private BigDecimal monto;
    private int plazo;
    private double tasa;
    private LocalDate fechaSolicitud;

    @Enumerated(EnumType.STRING)
    private LoanRequestStatus estado;

    @OneToOne(cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JoinColumn(name = "risk_evaluation_id")
    private RiskEvaluationEntity evaluacion;

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public MemberEntity getMember() { return member; }
    public void setMember(MemberEntity member) { this.member = member; }
    public BigDecimal getMonto() { return monto; }
    public void setMonto(BigDecimal monto) { this.monto = monto; }
    public int getPlazo() { return plazo; }
    public void setPlazo(int plazo) { this.plazo = plazo; }
    public double getTasa() { return tasa; }
    public void setTasa(double tasa) { this.tasa = tasa; }
    public LocalDate getFechaSolicitud() { return fechaSolicitud; }
    public void setFechaSolicitud(LocalDate fechaSolicitud) { this.fechaSolicitud = fechaSolicitud; }
    public LoanRequestStatus getEstado() { return estado; }
    public void setEstado(LoanRequestStatus estado) { this.estado = estado; }
    public RiskEvaluationEntity getEvaluacion() { return evaluacion; }
    public void setEvaluacion(RiskEvaluationEntity evaluacion) { this.evaluacion = evaluacion; }
}
