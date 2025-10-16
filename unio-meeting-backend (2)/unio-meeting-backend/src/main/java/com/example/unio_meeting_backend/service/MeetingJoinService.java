package com.example.unio_meeting_backend.service;

import com.example.unio_meeting_backend.dto.JoinMeetingRequest;
import com.example.unio_meeting_backend.dto.JoinMeetingResponse;

public interface MeetingJoinService {
    JoinMeetingResponse joinMeeting(JoinMeetingRequest request);
}
