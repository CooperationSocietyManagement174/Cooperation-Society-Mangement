package Teste.Final.demo.CooperativeMagmentSystem.Attendance;

import Teste.Final.demo.CooperativeMagmentSystem.Dividends.Dividend;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AttendanceService {
    private final AttendanceRepository attendanceRepository;

        public List<Attendance> getAllAttendance() {
            return attendanceRepository.findAll();
        }

        public Attendance getAttendanceById(Long id) {
            return attendanceRepository.findById(id).orElseThrow(()->new RuntimeException("No attendance records"));
        }

        public Attendance saveAttendance(Attendance attendance) {
            return attendanceRepository.save(attendance);
        }

        public Attendance udateAttendance(Long id, Attendance attendance) {

            Attendance existing = getAttendanceById(id);

            existing.setMeeting(attendance.getMeeting());
            existing.setMember(attendance.getMember());
            existing.setStatus(attendance.getStatus());
            existing.setRemarks(attendance.getRemarks());

            return attendanceRepository.save(existing);
        }


        public void deleteAttendance(Long id) {
            attendanceRepository.deleteById(id);
        }

}
