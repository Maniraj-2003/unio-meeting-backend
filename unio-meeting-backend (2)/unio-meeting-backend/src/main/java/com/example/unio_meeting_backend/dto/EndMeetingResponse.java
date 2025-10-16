package com.example.unio_meeting_backend.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EndMeetingResponse {
    private String meetingId;
    private String status;   // "ENDED" or "DELETED"
    private String endedAt;
}
