package com.coopcredit.application.controller.loan;

import com.coopcredit.application.dto.loan.*;
import com.coopcredit.application.port.in.loan.*;
import com.coopcredit.domain.model.loan.LoanRequest;
import com.coopcredit.domain.model.loan.LoanRequestStatus;
import com.coopcredit.domain.model.risk.RiskEvaluation;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/loans")
public class LoanController {

    private final CreateLoanRequestUseCase createLoanUseCase;
    private final ApproveLoanUseCase approveLoanUseCase;
    private final RejectLoanUseCase rejectLoanUseCase;
    private final EvaluateRiskUseCase evaluateRiskUseCase;
    private final GetLoanStatusUseCase getLoanStatusUseCase;

    public LoanController(
            CreateLoanRequestUseCase createLoanUseCase,
            ApproveLoanUseCase approveLoanUseCase,
            RejectLoanUseCase rejectLoanUseCase,
            EvaluateRiskUseCase evaluateRiskUseCase,
            GetLoanStatusUseCase getLoanStatusUseCase
    ) {
        this.createLoanUseCase = createLoanUseCase;
        this.approveLoanUseCase = approveLoanUseCase;
        this.rejectLoanUseCase = rejectLoanUseCase;
        this.evaluateRiskUseCase = evaluateRiskUseCase;
        this.getLoanStatusUseCase = getLoanStatusUseCase;
    }

    @PostMapping
    public ResponseEntity<LoanResponseDTO> createLoan(@RequestBody LoanRequestDTO dto) {
        LoanRequest loan = createLoanUseCase.createLoan(dto.getMemberId(), dto.getAmount().doubleValue());
        LoanResponseDTO response = new LoanResponseDTO();
        response.setLoanId(String.valueOf(loan.getId()));
        response.setStatus(loan.getStatus().name());
        response.setRejectionReason(loan.getRejectionReason());
        return ResponseEntity.ok(response);
    }

    @PostMapping("/{loanId}/approve")
    public ResponseEntity<Void> approveLoan(@PathVariable String loanId) {
        approveLoanUseCase.approveLoan(loanId);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/{loanId}/reject")
    public ResponseEntity<Void> rejectLoan(@PathVariable String loanId,
                                           @RequestBody RejectLoanDTO dto) {
        rejectLoanUseCase.rejectLoan(loanId, dto.getReason());
        return ResponseEntity.ok().build();
    }

    @GetMapping("/{loanId}/status")
    public ResponseEntity<LoanResponseDTO> getLoanStatus(@PathVariable String loanId) {
        LoanRequestStatus status = getLoanStatusUseCase.getStatus(loanId);
        LoanResponseDTO response = new LoanResponseDTO();
        response.setLoanId(loanId);
        response.setStatus(status.name());
        return ResponseEntity.ok(response);
    }

    @PostMapping("/{loanId}/evaluate")
    public ResponseEntity<RiskEvaluationDTO> evaluateRisk(@PathVariable String loanId) {
        RiskEvaluation evaluation = evaluateRiskUseCase.evaluateRisk(loanId);
        RiskEvaluationDTO dto = new RiskEvaluationDTO();
        dto.setScore(evaluation.getScore());
        dto.setRiskLevel(evaluation.getRiskLevel().name());
        dto.setDetail(evaluation.getDetail());
        return ResponseEntity.ok(dto);
    }
}
