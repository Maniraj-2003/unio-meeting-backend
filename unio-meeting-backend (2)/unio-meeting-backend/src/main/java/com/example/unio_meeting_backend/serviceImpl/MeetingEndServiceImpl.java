package com.example.unio_meeting_backend.serviceImpl;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.unio_meeting_backend.Entity.Meeting;
import com.example.unio_meeting_backend.Repository.MeetingRepository;
import com.example.unio_meeting_backend.dto.EndMeetingResponse;
import com.example.unio_meeting_backend.service.MeetingEndService;

@Service
public class MeetingEndServiceImpl implements MeetingEndService {

    @Autowired
    private MeetingRepository meetingRepository;

    @Override
    public String endMeeting(String meetingId) {
        Meeting meeting = meetingRepository.findByMeetingId(meetingId);
        if (meeting == null) {
            return "Meeting not found";
        }
        meeting.setStatus("ENDED");
        meeting.setEndedAt(LocalDateTime.now());
        meetingRepository.save(meeting);
        return "Meeting ended successfully";
    }


    public EndMeetingResponse deleteMeeting(String meetingId) {
    	meetingRepository.deleteByMeetingId(meetingId);

        return EndMeetingResponse.builder()
                .meetingId(meetingId)
                .status("DELETED")
                .endedAt(LocalDateTime.now().toString())
                .build();
    }
}
