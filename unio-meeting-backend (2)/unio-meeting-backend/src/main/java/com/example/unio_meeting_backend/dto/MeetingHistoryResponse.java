package com.example.unio_meeting_backend.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MeetingHistoryResponse {
    private String meetingId;
    private String title;
    private String status;
    private String createdAt;
    private String endedAt;
}
