package Teste.Final.demo.CooperativeMagmentSystem.SHAReCONTRIBUTIONs;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/sahrecontributions")
@RequiredArgsConstructor
public class ShareContributionController {
    private final ShareContributionService serviceShare;

    @GetMapping
    public ResponseEntity<List<ShareContribution>> getAll(){
        return ResponseEntity.ok(serviceShare.getAllContributions());
    }
    @GetMapping("/{id}")
    public ResponseEntity<ShareContribution>getById(@PathVariable Long id){
        return ResponseEntity.ok(serviceShare.getContributionById(id));
    }
    @PostMapping
    public ResponseEntity<ShareContribution> save(@RequestBody ShareContribution contribution) {
        return ResponseEntity.ok(serviceShare.saveContribution(contribution));
    }
    @PutMapping("/{id}")
    public ResponseEntity<ShareContribution> update(@PathVariable Long id,
                                                    @RequestBody ShareContribution contribution) {
        return ResponseEntity.ok(serviceShare.updateContribution(id, contribution));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        serviceShare.deleteContribution(id);
        return ResponseEntity.ok("Share Contribution deleted successfully");
    }

}
