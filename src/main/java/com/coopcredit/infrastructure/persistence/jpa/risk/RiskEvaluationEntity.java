package com.coopcredit.infrastructure.persistence.jpa.risk;

import com.coopcredit.domain.model.risk.RiskLevel;
import jakarta.persistence.*;

@Entity
@Table(name = "risk_evaluations")
public class RiskEvaluationEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    private int score;

    @Enumerated(EnumType.STRING)
    private RiskLevel nivelRiesgo;

    private String detalle;

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public int getScore() { return score; }
    public void setScore(int score) { this.score = score; }
    public RiskLevel getNivelRiesgo() { return nivelRiesgo; }
    public void setNivelRiesgo(RiskLevel nivelRiesgo) { this.nivelRiesgo = nivelRiesgo; }
    public String getDetalle() { return detalle; }
    public void setDetalle(String detalle) { this.detalle = detalle; }
}
