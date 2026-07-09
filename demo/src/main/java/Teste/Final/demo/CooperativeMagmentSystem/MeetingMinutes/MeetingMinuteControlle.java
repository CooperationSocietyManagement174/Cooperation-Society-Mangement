package Teste.Final.demo.CooperativeMagmentSystem.MeetingMinutes;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/meeting-minutes")
@RequiredArgsConstructor
public class MeetingMinuteControlle {
    private final MeetingMinuteService service;

    @GetMapping
    public ResponseEntity<List<MeetingMinute>> getAll() {
        return ResponseEntity.ok(service.getAllMinutes());
    }
    @GetMapping("/{id}")
    public ResponseEntity<MeetingMinute> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getMinuteById(id));
    }

    @PostMapping
    public ResponseEntity<MeetingMinute> save(@RequestBody MeetingMinute minute) {
        return ResponseEntity.ok(service.saveMinute(minute));
    }

    @PutMapping("/{id}")
    public ResponseEntity<MeetingMinute> update(@PathVariable Long id,
                                                @RequestBody MeetingMinute minute) {
        return ResponseEntity.ok(service.updateMinute(id, minute));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        service.deleteMinute(id);
        return ResponseEntity.ok("Meeting minute deleted successfully");
    }


}
