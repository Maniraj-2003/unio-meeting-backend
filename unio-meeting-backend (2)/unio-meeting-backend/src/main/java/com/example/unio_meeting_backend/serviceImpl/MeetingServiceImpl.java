package com.example.unio_meeting_backend.serviceImpl;

import java.time.LocalDateTime;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.unio_meeting_backend.Entity.Meeting;
import com.example.unio_meeting_backend.Entity.User;
import com.example.unio_meeting_backend.Repository.MeetingRepository;
import com.example.unio_meeting_backend.Repository.UserRepository;
import com.example.unio_meeting_backend.dto.CreateMeetingRequest;
import com.example.unio_meeting_backend.dto.CreateMeetingResponse;
import com.example.unio_meeting_backend.service.EmailService;
import com.example.unio_meeting_backend.service.MeetingService;

@Service

public class MeetingServiceImpl implements MeetingService {
@Autowired
     MeetingRepository meetingRepository;
@Autowired
    EmailService emailservice; 
    @Autowired
    UserRepository userepo;
    @Override
    public CreateMeetingResponse createMeeting(CreateMeetingRequest request) {

        // Generate Unique Meeting ID
        String meetingId = "UNIO-" + UUID.randomUUID().toString().substring(0, 6).toUpperCase();

        // Save Meeting
        Meeting meeting = Meeting.builder()
                .meetingId(meetingId)
                .title(request.getTitle())
                .hostId(request.getHostId())
                .createdAt(LocalDateTime.now())
                .status("ACTIVE")
                .build();

        meetingRepository.save(meeting);
        String meetinglink="https://unio.app/meet/" + meetingId;
        User user=userepo.getById(request.getHostId());
        
        
         emailservice.sendEmail(user.getEmail(),meetinglink );
        // Return Response
        return CreateMeetingResponse.builder()
                .meetingId(meetingId)
                .joinLink(meetinglink)
                .createdAt(meeting.getCreatedAt().toString())
                .build();
    }
    
   
}
