package Teste.Final.demo.CooperativeMagmentSystem.Meetings;

import Teste.Final.demo.CooperativeMagmentSystem.Members.MemberRepository;
import lombok.RequiredArgsConstructor;
import org.apache.tomcat.websocket.server.WsContextListener;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MeetingService {
    private  final MeetingRepository meetingRepository;

    public List<Meeting> getAllMeetings(){
        return meetingRepository.findAll();
    }
    public Meeting getMeetingById(Long id){
        return  meetingRepository.findById(id).orElseThrow(()->new RuntimeException("no meeting yet"));
    }

    public Meeting saveMeeting(Meeting meeting){
        return  meetingRepository.save(meeting);
    }
    public Meeting updateMeeting(Long id, Meeting meeting){
        Meeting meeting1 = getMeetingById(id);

        meeting1.setMeetingDate(meeting1.getMeetingDate());
        meeting1.setVenue(meeting.getVenue());
        meeting1.setCreatedBy(meeting1.getCreatedBy());
        meeting1.setCreatedAt(meeting1.getCreatedAt());
        meeting1.setAttendances(meeting1.getAttendances());
        return  meetingRepository.save(meeting1);
    }
    public void deleteMeeting(Long id){
        meetingRepository.deleteById(id);
    }



}
