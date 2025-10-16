package com.example.unio_meeting_backend.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.unio_meeting_backend.Entity.User;
import com.example.unio_meeting_backend.Repository.UserRepository;
import com.example.unio_meeting_backend.dto.CreateMeetingRequest;
import com.example.unio_meeting_backend.dto.CreateMeetingResponse;
import com.example.unio_meeting_backend.dto.MeetingDto;
import com.example.unio_meeting_backend.service.MeetingService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/meetings")
@RequiredArgsConstructor
public class CreateMeetingController {

    private final MeetingService meetingService;
    @Autowired
    UserRepository userRepository;
    
    @PostMapping("/register")
    public User saveUser(@RequestBody User user) {
    	return userRepository.save(user);
    }
    

    @PostMapping("/create")
    public CreateMeetingResponse createMeeting(@RequestBody CreateMeetingRequest request) {
        return meetingService.createMeeting(request);
    }
    
}
