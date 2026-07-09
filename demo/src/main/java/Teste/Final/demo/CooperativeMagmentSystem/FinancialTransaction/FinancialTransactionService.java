package Teste.Final.demo.CooperativeMagmentSystem.FinancialTransaction;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class FinancialTransactionService {

    private final FinancialTransactionRepository repository;

    public List<FinancialTransaction> getAllTransactions() {
        return repository.findAll();
    }
    public FinancialTransaction getTransactionById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Transaction not found"));
    }


    public FinancialTransaction saveTransaction(FinancialTransaction transaction) {
        return repository.save(transaction);
    }

    public FinancialTransaction updateTransaction(Long id, FinancialTransaction transaction) {

        FinancialTransaction existing = getTransactionById(id);

        existing.setTransactionDate(transaction.getTransactionDate());
        existing.setType(transaction.getType());
        existing.setCategory(transaction.getCategory());
        existing.setDescription(transaction.getDescription());
        existing.setAmount(transaction.getAmount());
        existing.setPaymentMethod(transaction.getPaymentMethod());
        existing.setReferenceNo(transaction.getReferenceNo());
        existing.setCreatedBy(transaction.getCreatedBy());

        return repository.save(existing);
    }
    public void deleteTransaction(Long id) {
        repository.deleteById(id);
    }

}
