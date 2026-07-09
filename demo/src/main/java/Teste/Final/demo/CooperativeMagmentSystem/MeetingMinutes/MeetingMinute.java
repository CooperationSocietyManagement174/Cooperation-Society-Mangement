package Teste.Final.demo.CooperativeMagmentSystem.MeetingMinutes;

import Teste.Final.demo.CooperativeMagmentSystem.Meetings.Meeting;
import Teste.Final.demo.CooperativeMagmentSystem.User.User;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "meeting_minutes")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class MeetingMinute {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        @Column(name = "minute_id")
        private Long minuteId;

        @OneToOne
        @JoinColumn(name = "meeting_id", unique = true)
        private Meeting meeting;

        @Column(columnDefinition = "TEXT")
        private String minutes;

        @Column(columnDefinition = "TEXT")
        private String decisions;

        @Column(name = "action_items", columnDefinition = "TEXT")
        private String actionItems;

        @ManyToOne
        @JoinColumn(name = "recorded_by")
        private User recordedBy;

        @Column(name = "recorded_at")
        private LocalDateTime recordedAt;


}
