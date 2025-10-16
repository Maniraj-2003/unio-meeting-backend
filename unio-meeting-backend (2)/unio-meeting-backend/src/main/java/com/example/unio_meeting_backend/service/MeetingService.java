package com.example.unio_meeting_backend.service;

import com.example.unio_meeting_backend.dto.CreateMeetingRequest;
import com.example.unio_meeting_backend.dto.CreateMeetingResponse;

public interface MeetingService {
    CreateMeetingResponse createMeeting(CreateMeetingRequest request);

}
