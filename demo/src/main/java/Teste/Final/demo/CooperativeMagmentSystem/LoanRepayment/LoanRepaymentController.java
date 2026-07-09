package Teste.Final.demo.CooperativeMagmentSystem.LoanRepayment;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/loanrepayment")
@RequiredArgsConstructor
public class LoanRepaymentController {
    private final LoanRepaymentService loanService;

    @GetMapping
    public ResponseEntity<List<LoanRepayment>> getAll() {
        return ResponseEntity.ok(loanService.getAllRepayments());
    }

    @GetMapping("/{id}")
    public ResponseEntity<LoanRepayment> getById(@PathVariable Long id) {
        return ResponseEntity.ok(loanService.getRepaymentById(id));
    }
    @PostMapping
    public ResponseEntity<LoanRepayment> save(@RequestBody LoanRepayment repayment) {
        return ResponseEntity.ok(loanService.saveRepayment(repayment));
    }

    @PutMapping("/{id}")
    public ResponseEntity<LoanRepayment> update(@PathVariable Long id,
                                                @RequestBody LoanRepayment repayment) {
        return ResponseEntity.ok(loanService.updateRepayment(id, repayment));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        loanService.deleteRepayment(id);
        return ResponseEntity.ok("Loan Repayment deleted successfully");
    }



}
