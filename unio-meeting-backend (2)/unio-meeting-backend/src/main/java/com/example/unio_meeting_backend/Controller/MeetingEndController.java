package com.example.unio_meeting_backend.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.unio_meeting_backend.dto.ApiResponse;
import com.example.unio_meeting_backend.dto.EndMeetingResponse;
import com.example.unio_meeting_backend.service.MeetingEndService;

import jakarta.transaction.Transactional;

@RestController
@RequestMapping("/api/meetings")
public class MeetingEndController {

    @Autowired
    private MeetingEndService meetingEndService;

    // 🟢 END Meeting
    @PatchMapping("/{meetingId}/end")
    public String endMeeting(@PathVariable String meetingId) {
    return meetingEndService.endMeeting(meetingId);
    }

    //  DELETE Meeting
    @Transactional
    @DeleteMapping("/{meetingId}")
    public ResponseEntity<ApiResponse<EndMeetingResponse>> deleteMeeting(@PathVariable String meetingId) {
        try {
            EndMeetingResponse response = meetingEndService.deleteMeeting(meetingId);

            return ResponseEntity.ok(ApiResponse.<EndMeetingResponse>builder()
                    .success(true)
                    .message("Meeting deleted successfully")
                    .data(response)
                    .build());

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ApiResponse.<EndMeetingResponse>builder()
                            .success(false)
                            .message("Error deleting meeting: " + e.getMessage())
                            .data(null)
                            .build());
        }
    }
}
