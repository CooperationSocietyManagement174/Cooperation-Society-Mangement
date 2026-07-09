package Teste.Final.demo.CooperativeMagmentSystem.MeetingMinutes;

import Teste.Final.demo.CooperativeMagmentSystem.Attendance.Attendance;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MeetingMinuteService {
    private final MeetingMinuteRepository repository;

    public List<MeetingMinute> getAllMinutes() {
        return repository.findAll();
    }
    public MeetingMinute getMinuteById(Long id) {
        return repository.findById(id).orElseThrow(()->new RuntimeException("No attendance records"));
    }

    public MeetingMinute saveMinute(MeetingMinute minute) {
        return repository.save(minute);
    }

    public MeetingMinute updateMinute(Long id,  MeetingMinute minute) {

        MeetingMinute existing =getMinuteById(id);

        existing.setMeeting(minute.getMeeting());
        existing.setMinutes(minute.getMinutes());
        existing.setDecisions(minute.getDecisions());
        existing.setActionItems(minute.getActionItems());
        existing.setRecordedBy(minute.getRecordedBy());
        existing.setRecordedAt(minute.getRecordedAt());

        return repository.save(existing);
    }


    public void deleteMinute(Long id) {
        repository.deleteById(id);
    }



}
