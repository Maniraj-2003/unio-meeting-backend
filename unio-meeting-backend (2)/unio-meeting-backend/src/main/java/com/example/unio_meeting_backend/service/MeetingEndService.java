package com.example.unio_meeting_backend.service;

import com.example.unio_meeting_backend.dto.EndMeetingResponse;

public interface MeetingEndService {
    String endMeeting(String meetingId);
    EndMeetingResponse deleteMeeting(String meetingId);
}

