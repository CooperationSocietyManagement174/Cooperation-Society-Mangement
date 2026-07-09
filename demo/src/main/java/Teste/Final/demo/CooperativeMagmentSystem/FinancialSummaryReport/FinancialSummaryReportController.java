package Teste.Final.demo.CooperativeMagmentSystem.FinancialSummaryReport;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/financialsummaryreports")
@RequiredArgsConstructor
public class FinancialSummaryReportController {
    private final FinancialSummaryReportService service;

    @GetMapping
    public ResponseEntity<List<FinancialSummaryReport>> getAll() {
        return ResponseEntity.ok(service.getAllReports());
    }

    @GetMapping("/{id}")
    public ResponseEntity<FinancialSummaryReport> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getReportById(id));
    }

    @PostMapping
    public ResponseEntity<FinancialSummaryReport> save(@RequestBody FinancialSummaryReport report) {
        return ResponseEntity.ok(service.saveReport(report));
    }

    @PutMapping("/{id}")
    public ResponseEntity<FinancialSummaryReport> update(@PathVariable Long id,
                                                         @RequestBody FinancialSummaryReport report) {
        return ResponseEntity.ok(service.updateReport(id, report));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        service.deleteReport(id);
        return ResponseEntity.ok("Financial Summary Report deleted successfully");
    }

}
