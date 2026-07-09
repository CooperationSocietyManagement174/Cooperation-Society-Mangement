package Teste.Final.demo.CooperativeMagmentSystem.Meetings;

import Teste.Final.demo.CooperativeMagmentSystem.Attendance.Attendance;
import Teste.Final.demo.CooperativeMagmentSystem.MeetingMinutes.MeetingMinute;
import Teste.Final.demo.CooperativeMagmentSystem.User.User;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "meetings")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Meeting {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        @Column(name = "meeting_id")
        private Long meetingId;

        @Column(name = "meeting_date")
        private LocalDate meetingDate;

        @Column(length = 100)
        private String venue;

        @Column(columnDefinition = "TEXT")
        private String agenda;

        @ManyToOne
        @JoinColumn(name = "created_by")
        private User createdBy;

        @Column(name = "created_at")
        private LocalDateTime createdAt;

        @JsonIgnore
        @OneToMany(mappedBy = "meeting", cascade = CascadeType.ALL)
        private List<Attendance> attendances = new ArrayList<>();

        @JsonIgnore
        @OneToOne(mappedBy = "meeting", cascade = CascadeType.ALL)
        private MeetingMinute meetingMinute;

    }



