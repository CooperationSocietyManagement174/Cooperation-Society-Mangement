package Teste.Final.demo.CooperativeMagmentSystem.Attendance;

//import T.CooperativeMagmentSystem.Meetings.Meeting;
import Teste.Final.demo.CooperativeMagmentSystem.Meetings.Meeting;
import Teste.Final.demo.CooperativeMagmentSystem.Members.Member;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Attendance {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        @Column(name = "attendance_id")
        private Long attendanceId;

        @ManyToOne
        @JoinColumn(name = "meeting_id")
        private Meeting meeting;

        @ManyToOne
        @JoinColumn(name = "member_id")
        private Member member;

        private String status;

        @Column(columnDefinition = "TEXT")
        private String remarks;


}
