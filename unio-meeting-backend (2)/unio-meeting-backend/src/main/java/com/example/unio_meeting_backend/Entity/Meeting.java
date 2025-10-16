package com.example.unio_meeting_backend.Entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "meetings")
public class Meeting {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String meetingId;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false)
    private Long hostId;

    private LocalDateTime createdAt;
    private LocalDateTime endedAt;

    private String status; // ACTIVE, ENDED, etc.
}
