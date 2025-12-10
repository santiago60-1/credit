package com.coopcredit.application.dto.loan;

public class RiskEvaluationDTO {
    private int score;
    private String riskLevel;
    private String detail;

    public int getScore() { return score; }
    public void setScore(int score) { this.score = score; }

    public String getRiskLevel() { return riskLevel; }
    public void setRiskLevel(String riskLevel) { this.riskLevel = riskLevel; }

    public String getDetail() { return detail; }
    public void setDetail(String detail) { this.detail = detail; }
}
