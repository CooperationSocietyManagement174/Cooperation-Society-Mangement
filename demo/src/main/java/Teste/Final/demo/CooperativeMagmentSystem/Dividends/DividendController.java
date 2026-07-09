package Teste.Final.demo.CooperativeMagmentSystem.Dividends;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/dividends")
@RequiredArgsConstructor
public class DividendController {
    private final DividendService dividendService;

    @GetMapping
    public ResponseEntity<List<Dividend>> getAll(){
        return  ResponseEntity.ok(dividendService.getAllDividens());
    }
    @GetMapping("/{id}")
    public ResponseEntity<Dividend> getById(@PathVariable Long id) {
        return ResponseEntity.ok(dividendService.getDividendById(id));
    }

    @PostMapping
    public ResponseEntity<Dividend> save(@RequestBody Dividend dividend) {
        return ResponseEntity.ok(dividendService.saveDividend(dividend));
    }
    @PutMapping("/{id}")
    public ResponseEntity<Dividend> update(@PathVariable Long id,
                                           @RequestBody Dividend dividend) {
        return ResponseEntity.ok(dividendService.updateDividend(id, dividend));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        dividendService.deleteDividend(id);
        return ResponseEntity.ok("Dividend deleted successfully");
    }

}
