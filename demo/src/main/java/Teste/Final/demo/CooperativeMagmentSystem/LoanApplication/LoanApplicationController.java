package Teste.Final.demo.CooperativeMagmentSystem.LoanApplication;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/loanapplication")
@RequiredArgsConstructor

public class LoanApplicationController {
    private final LoanApplicationService serviceApplication;

    @GetMapping
    public ResponseEntity<List<LoanApplication>> getAll() {
        return ResponseEntity.ok(serviceApplication.getAllLoans());
    }

    @GetMapping("/{id}")
    public ResponseEntity<LoanApplication> getById(@PathVariable Long id) {
        return ResponseEntity.ok(serviceApplication.getLoanById(id));
    }
    @PostMapping
    public ResponseEntity<LoanApplication> save(@RequestBody LoanApplication loan) {
        return ResponseEntity.ok(serviceApplication.saveLoan(loan));
    }

    @PutMapping("/{id}")
    public ResponseEntity<LoanApplication> update(@PathVariable Long id,
                                                  @RequestBody LoanApplication loan) {
        return ResponseEntity.ok(serviceApplication.updateLoan(id, loan));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        serviceApplication.deleteLoan(id);
        return ResponseEntity.ok("Loan deleted successfully");
    }

}
