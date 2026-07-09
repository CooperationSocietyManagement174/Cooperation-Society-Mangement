package Teste.Final.demo.CooperativeMagmentSystem.LoanRepayment;

import Teste.Final.demo.CooperativeMagmentSystem.LoanApplication.LoanApplication;
import Teste.Final.demo.CooperativeMagmentSystem.LoanApplication.LoanApplicationRepository;
import Teste.Final.demo.CooperativeMagmentSystem.LoanApplication.LoanApplicationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class LoanRepaymentService {

        private final LoanRepaymentRepository repository;


        public List<LoanRepayment> getAllRepayments() {
            return repository.findAll();
        }


        public LoanRepayment getRepaymentById(Long id) {
            return repository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Loan repayment not found"+id));
        }


        public LoanRepayment saveRepayment(LoanRepayment repayment) {
            return repository.save(repayment);
        }


        public LoanRepayment updateRepayment(Long id, LoanRepayment repayment) {

            LoanRepayment existing = getRepaymentById(id);

            existing.setLoan(repayment.getLoan());
            existing.setInstallmentNo(repayment.getInstallmentNo());
            existing.setDueDate(repayment.getDueDate());
            existing.setPrincipalAmount(repayment.getPrincipalAmount());
            existing.setInterestAmount(repayment.getInterestAmount());
            existing.setTotalDue(repayment.getTotalDue());
            existing.setAmountPaid(repayment.getAmountPaid());
            existing.setPaymentDate(repayment.getPaymentDate());
            existing.setBalanceAmount(repayment.getBalanceAmount());
            existing.setStatus(repayment.getStatus());

            return repository.save(existing);
        }


        public void deleteRepayment(Long id) {
            repository.deleteById(id);
        }









}
