package Teste.Final.demo.CooperativeMagmentSystem.FinancialTransaction;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/financialtransaction")
@RequiredArgsConstructor
public class FinancialTransactionController {
    private final FinancialTransactionService service;

    @GetMapping
    public ResponseEntity<List<FinancialTransaction>> getAll() {
        return ResponseEntity.ok(service.getAllTransactions());
    }
    @GetMapping("/{id}")
    public ResponseEntity<FinancialTransaction> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getTransactionById(id));
    }
    @PostMapping
    public ResponseEntity<FinancialTransaction> save(@RequestBody FinancialTransaction transaction) {
        return ResponseEntity.ok(service.saveTransaction(transaction));
    }
    @PutMapping("/{id}")
    public ResponseEntity<FinancialTransaction> update(@PathVariable Long id,
                                                       @RequestBody FinancialTransaction transaction) {
        return ResponseEntity.ok(service.updateTransaction(id, transaction));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        service.deleteTransaction(id);
        return ResponseEntity.ok("Transaction deleted successfully");
    }
}
