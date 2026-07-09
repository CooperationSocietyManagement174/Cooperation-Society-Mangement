package Teste.Final.demo.CooperativeMagmentSystem.FinancialSummaryReport;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Service
@RequiredArgsConstructor
public class FinancialSummaryReportService {
    private final FinancialSummaryReportRepository repository;

    public List<FinancialSummaryReport> getAllReports(){
        return repository.findAll();
    }
    public FinancialSummaryReport getReportById(Long id){
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("No report found"));
    }


    public FinancialSummaryReport saveReport(FinancialSummaryReport report){
        return repository.save(report);
    }
    public FinancialSummaryReport updateReport(Long id, FinancialSummaryReport report){
        FinancialSummaryReport report1= getReportById(id);
        report1.setReportPeriod(report.getReportPeriod());
        report1.setTotalIncome(report.getTotalIncome());
        report1.setTotalExpense(report.getTotalExpense());
        report.setTotalShares(report.getTotalShares());
        report.setTotalLoans(report.getTotalLoans());
        report.setTotalDividends(report.getTotalDividends());
        report.setGeneratedAt(report.getGeneratedAt());
        report.setGeneratedAt(report.getGeneratedAt());
        report.setGeneratedBy(report.getGeneratedBy());
        return  repository.save(report1);

    }
    public void  deleteReport(Long id){
        repository.deleteById(id);
    }
}
