package com.coopcredit.application.port.service.loan;

import com.coopcredit.application.port.in.loan.CreateLoanRequestUseCase;
import com.coopcredit.application.port.out.loan.LoanRepository;
import com.coopcredit.application.port.out.member.MemberRepository;
import com.coopcredit.application.port.out.risk.RiskEvaluator;
import com.coopcredit.domain.model.loan.LoanRequest;
import com.coopcredit.domain.model.risk.RiskEvaluation;
import com.coopcredit.domain.model.risk.RiskLevel;
import com.coopcredit.domain.model.member.Member;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Service
@Transactional
public class CreateLoanRequestUseCaseImpl implements CreateLoanRequestUseCase {

    private final LoanRepository loanRepository;
    private final MemberRepository memberRepository;
    private final RiskEvaluator riskEvaluator;

    public CreateLoanRequestUseCaseImpl(LoanRepository loanRepository,
                                        MemberRepository memberRepository,
                                        RiskEvaluator riskEvaluator) {
        this.loanRepository = loanRepository;
        this.memberRepository = memberRepository;
        this.riskEvaluator = riskEvaluator;
    }

    @Override
    public LoanRequest createLoan(String memberId, double amount) {
        Member member = memberRepository.findById(memberId)
                .orElseThrow(() -> new IllegalArgumentException("Member not found"));
        // Evaluate risk
        RiskEvaluation evaluation = riskEvaluator.evaluateRisk(memberId, BigDecimal.valueOf(amount), 12);
        boolean approved = evaluation.getRiskLevel() == RiskLevel.BAJO || evaluation.getRiskLevel() == RiskLevel.MEDIO;

        // Build domain LoanRequest (use sensible defaults for term and rate)
        BigDecimal amountBd = BigDecimal.valueOf(amount);
        int defaultTermMonths = 12;
        BigDecimal defaultAnnualRate = BigDecimal.valueOf(12.0);

        LoanRequest loanRequest = new LoanRequest(
            null,
            member,
            amountBd,
            defaultTermMonths,
            defaultAnnualRate,
            LocalDateTime.now()
        );

        // Attach evaluation and set decision on the domain object
        String rejectionReason = approved ? null : evaluation.getDetail();
        loanRequest.attachEvaluation(evaluation, approved, rejectionReason);

        return loanRepository.save(loanRequest);
    }
}

