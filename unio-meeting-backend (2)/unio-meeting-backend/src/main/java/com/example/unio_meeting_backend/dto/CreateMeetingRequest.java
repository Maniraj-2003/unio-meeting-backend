package com.example.unio_meeting_backend.dto;

import lombok.Data;

@Data
public class CreateMeetingRequest {
    private String title;
    private Long hostId;
}
