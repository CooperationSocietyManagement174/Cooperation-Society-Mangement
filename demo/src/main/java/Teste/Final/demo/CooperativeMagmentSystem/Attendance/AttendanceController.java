package Teste.Final.demo.CooperativeMagmentSystem.Attendance;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/attendance")
@RequiredArgsConstructor
public class AttendanceController {
        private final AttendanceService service;

        @GetMapping
        public ResponseEntity<List<Attendance>> getAll() {
            return ResponseEntity.ok(service.getAllAttendance());
        }

        @GetMapping("/{id}")
        public ResponseEntity<Attendance> getById(@PathVariable Long id) {
            return ResponseEntity.ok(service.getAttendanceById(id));
        }

        @PostMapping
        public ResponseEntity<Attendance> save(@RequestBody Attendance attendance) {
            return ResponseEntity.ok(service.saveAttendance(attendance));
        }

        @PutMapping("/{id}")
        public ResponseEntity<Attendance> update(@PathVariable Long id,
                                                 @RequestBody Attendance attendance) {
            return ResponseEntity.ok(service.udateAttendance(id, attendance));
        }

        @DeleteMapping("/{id}")
        public ResponseEntity<String> delete(@PathVariable Long id) {
            service.deleteAttendance(id);
            return ResponseEntity.ok("Attendance deleted successfully");
        }

}
