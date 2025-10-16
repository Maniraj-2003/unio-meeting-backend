package com.example.unio_meeting_backend.dto;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class JoinMeetingResponse {
    private String meetingId;
    private String message;
    private String status;
}
