package com.coopcredit.application.service.loan;

import com.coopcredit.application.port.in.loan.EvaluateRiskUseCase;
import com.coopcredit.application.port.out.loan.LoanRepository;
import com.coopcredit.application.port.out.member.MemberRepository;
import com.coopcredit.application.port.out.risk.RiskEvaluator;
import com.coopcredit.domain.model.loan.LoanRequest;
import com.coopcredit.domain.model.member.Member;
import com.coopcredit.domain.model.risk.RiskEvaluation;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class EvaluateRiskUseCaseImpl implements EvaluateRiskUseCase {

    private final LoanRepository loanRepository;
    private final MemberRepository memberRepository;
    private final RiskEvaluator riskEvaluator;

    public EvaluateRiskUseCaseImpl(LoanRepository loanRepository,
                                   MemberRepository memberRepository,
                                   RiskEvaluator riskEvaluator) {
        this.loanRepository = loanRepository;
        this.memberRepository = memberRepository;
        this.riskEvaluator = riskEvaluator;
    }

    @Override
    @Transactional
    public RiskEvaluation evaluateRisk(String loanId) {
        // 1. Obtener la solicitud de crédito
        LoanRequest loanRequest = loanRepository.findById(loanId)
                .orElseThrow(() -> new IllegalArgumentException("Loan not found"));

        // 2. Obtener el miembro (requester ya está en loanRequest)
        Member member = loanRequest.getRequester();

        // 3. Evaluar riesgo usando el adaptador
        RiskEvaluation evaluation = riskEvaluator.evaluateRisk(
                member.getDocumentId(),
                loanRequest.getLoanAmount(),
                loanRequest.getTermMonths()
        );

        // 4. Actualizar estado de la solicitud según reglas de negocio
        if (member.getStatus() == Member.MemberStatus.ACTIVO &&
            canApproveLoan(loanRequest, evaluation, member)) {
            loanRequest.approve();
        } else {
            loanRequest.reject("Riesgo alto o condiciones no cumplidas");
        }

        // 5. Asociar la evaluación y persistir
        loanRequest.attachEvaluation(evaluation);
        loanRepository.save(loanRequest);

        return evaluation;
    }

    private boolean canApproveLoan(LoanRequest loanRequest, RiskEvaluation evaluation, Member member) {
        // Ejemplo de regla: score mínimo 500 y cuota < 40% salario
        java.math.BigDecimal monthlyInstallment = loanRequest.calculateMonthlyInstallment();
        return evaluation.getScore() >= 500 &&
               monthlyInstallment.doubleValue() <= member.getSalary().doubleValue() * 0.4;
    }
}
