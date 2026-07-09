package Teste.Final.demo.CooperativeMagmentSystem.SHAReCONTRIBUTIONs;

import Teste.Final.demo.CooperativeMagmentSystem.Attendance.Attendance;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ShareContributionService {
    private final ShareContributionRepository repository;

    public List<ShareContribution> getAllContributions() {
        return repository.findAll();
    }

    public ShareContribution getContributionById(Long id) {
        return repository.findById(id).orElseThrow(()->new RuntimeException("No attendance records"));
    }

    public ShareContribution saveContribution(ShareContribution shareContribution) {
        return repository.save(shareContribution);
    }

    public ShareContribution updateContribution(Long id,  ShareContribution share) {

        ShareContribution existing = getContributionById(id);

        existing.setMember(share.getMember());
        existing.setAmount(share.getAmount());
        existing.setPaymentMethod(share.getPaymentMethod());
        existing.setReceiptNo(share.getReceiptNo());
        existing.setCreatedAt(share.getCreatedAt());

        return repository.save(existing);
    }


    public void deleteContribution(Long id) {
        repository.deleteById(id);
    }
}
