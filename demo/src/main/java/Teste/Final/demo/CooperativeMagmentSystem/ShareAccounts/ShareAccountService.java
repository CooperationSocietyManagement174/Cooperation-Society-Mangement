package Teste.Final.demo.CooperativeMagmentSystem.ShareAccounts;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ShareAccountService {
    private  final  ShareRepository repository;

    public List<ShareAccount> getAllAccounts(){
        return  repository.findAll();
    }
    public ShareAccount getAccountById(Long id){
        return  repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Share Account not found"));
    }

    public  ShareAccount saveAccount(ShareAccount account){
        return  repository.save(account);
    }
    public ShareAccount updateAccount(Long id, ShareAccount account){
        ShareAccount existing = getAccountById(id);

        existing.setMember(account.getMember());
        existing.setTotalShare(account.getTotalShare());
        existing.setTotalShare(account.getTotalShare());
        existing.setLastUpdate(account.getLastUpdate());

        return  repository.save(existing);


    }

    public void deleteAccount(Long id) {
        repository.deleteById(id);
    }
}
