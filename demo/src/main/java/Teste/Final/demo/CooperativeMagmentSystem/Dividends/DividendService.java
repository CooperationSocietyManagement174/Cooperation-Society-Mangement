package Teste.Final.demo.CooperativeMagmentSystem.Dividends;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DividendService {



        private final DividendRepository repository;


        public List<Dividend> getAllDividens() {
            return repository.findAll();
        }


        public Dividend getDividendById(Long id) {
            return repository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Dividend not found"));
        }


        public Dividend saveDividend(Dividend dividend) {
            return repository.save(dividend);
        }


        public Dividend updateDividend(Long id, Dividend dividend) {

            Dividend existing = getDividendById(id);

            existing.setMember(dividend.getMember());
            existing.setFinancialYear(dividend.getFinancialYear());
            existing.setTotalShare(dividend.getTotalShare());
            existing.setDividendRate(dividend.getDividendRate());
            existing.setDividendAmount(dividend.getDividendAmount());
            existing.setPaymentDate(dividend.getPaymentDate());
            existing.setStatus(dividend.getStatus());
            existing.setCreateAt(dividend.getCreateAt());

            return repository.save(existing);
        }


        public void deleteDividend(Long id) {
            repository.deleteById(id);
        }

}
