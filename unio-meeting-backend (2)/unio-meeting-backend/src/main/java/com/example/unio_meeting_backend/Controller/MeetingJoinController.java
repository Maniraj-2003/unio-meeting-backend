package com.example.unio_meeting_backend.Controller;

import com.example.unio_meeting_backend.dto.ApiResponse;
import com.example.unio_meeting_backend.dto.JoinMeetingRequest;
import com.example.unio_meeting_backend.dto.JoinMeetingResponse;
import com.example.unio_meeting_backend.service.MeetingJoinService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/meetings")
public class MeetingJoinController {

    @Autowired
    private MeetingJoinService meetingJoinService;

    @PostMapping("/join")
    public ResponseEntity<ApiResponse<JoinMeetingResponse>> joinMeeting(@RequestBody JoinMeetingRequest request) {
        try {
            JoinMeetingResponse response = meetingJoinService.joinMeeting(request);

            return ResponseEntity.ok(ApiResponse.<JoinMeetingResponse>builder()
                    .success(true)
                    .message("Join meeting processed successfully")
                    .data(response)
                    .build());

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ApiResponse.<JoinMeetingResponse>builder()
                            .success(false)
                            .message("Error joining meeting: " + e.getMessage())
                            .data(null)
                            .build());
        }
    }
}
