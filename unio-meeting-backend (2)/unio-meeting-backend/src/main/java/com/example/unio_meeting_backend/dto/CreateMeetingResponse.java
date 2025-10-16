package com.example.unio_meeting_backend.dto;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CreateMeetingResponse {
    private String meetingId;
    private String joinLink;
    private String createdAt;
}
