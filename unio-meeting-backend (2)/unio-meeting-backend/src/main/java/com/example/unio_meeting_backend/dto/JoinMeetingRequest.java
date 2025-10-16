package com.example.unio_meeting_backend.dto;

import lombok.Data;

@Data
public class JoinMeetingRequest {
    private String meetingId;
    private Long userId;
}
