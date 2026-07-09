package Teste.Final.demo.CooperativeMagmentSystem.ShareAccounts;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/shareAccount")
@RequiredArgsConstructor
public class ShareAccountController {
    private final ShareAccountService accountService;

    @GetMapping
    public ResponseEntity<List<ShareAccount>> getAll(){

        return ResponseEntity.ok(accountService.getAllAccounts());

    }


    @GetMapping("/{id}")
    public ResponseEntity<ShareAccount> getById(
            @PathVariable Long id) {

        return ResponseEntity.ok(accountService.getAccountById(id));
    }

    @PostMapping
    public ResponseEntity<ShareAccount> save(
            @RequestBody ShareAccount account) {

        return ResponseEntity.ok(accountService.saveAccount(account));

    }

    @PutMapping("/{id}")
    public ResponseEntity<ShareAccount> update(
            @PathVariable Long id,
            @RequestBody ShareAccount account) {

        return ResponseEntity.ok(accountService.updateAccount(id, account));

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(
            @PathVariable Long id) {

        accountService.deleteAccount(id);

        return ResponseEntity.ok(
                "Share account deleted successfully"
        );

    }
}