package com.example.unio_meeting_backend.dto;

import lombok.*;
import java.time.LocalDateTime;
import java.util.List;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class MeetingDto {
	private String meetingId;
	 private String title;
	 private Long hostId;
	 private LocalDateTime createdAt;
	 private String status;
	 private LocalDateTime endedAt;
}
