package Teste.Final.demo.CooperativeMagmentSystem.LoanApplication;

import Teste.Final.demo.CooperativeMagmentSystem.Attendance.Attendance;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor


public class LoanApplicationService {
    private final LoanApplicationRepository repository;


    public List<LoanApplication> getAllLoans() {
        return repository.findAll();
    }


    public LoanApplication getLoanById(Long id) {
        return repository.findById(id).orElseThrow(()->new RuntimeException("No attendance records"+id));
    }


    public LoanApplication saveLoan(LoanApplication loanApplication) {
        return repository.save(loanApplication);
    }


    public LoanApplication updateLoan(Long id,  LoanApplication loanApplication) {

        LoanApplication existing = getLoanById(id);

        existing.setMember(loanApplication.getMember());
        existing.setApplicationDate(loanApplication.getApplicationDate());
        existing.setAmountRequested(loanApplication.getAmountRequested());
        existing.setInterestRate(loanApplication.getInterestRate());
        existing.setDurationMonths(loanApplication.getDurationMonths());
        existing.setPurpose(loanApplication.getPurpose());
        existing.setStatus(loanApplication.getStatus());
        existing.setApprovedAmount(loanApplication.getApprovedAmount());
        existing.setApplicationDate(loanApplication.getApplicationDate());

        return repository.save(existing);
    }


    public void deleteLoan(Long id) {
        repository.deleteById(id);
    }



}
