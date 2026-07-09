package Teste.Final.demo.CooperativeMagmentSystem.Meetings;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/meetings")
@RequiredArgsConstructor
public class MeetingController{
    private final MeetingService meetingService;
    @GetMapping
    public ResponseEntity<List<Meeting>> getAll(){
        return  ResponseEntity.ok(meetingService.getAllMeetings());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Meeting> getById(@PathVariable Long id){
        return ResponseEntity.ok(meetingService.getMeetingById(id));
    }

    @PostMapping
    public ResponseEntity<Meeting> save(@RequestBody Meeting meeting) {
        return ResponseEntity.ok(meetingService.saveMeeting(meeting));
    }
    @PutMapping("/{id}")
    public ResponseEntity<Meeting> update(@PathVariable Long id,
                                          @RequestBody Meeting meeting) {
        return ResponseEntity.ok(meetingService.updateMeeting(id, meeting));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        meetingService.deleteMeeting(id);
        return ResponseEntity.ok("Meeting deleted successfully");
    }

}
