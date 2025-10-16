package com.example.unio_meeting_backend.Controller;

import com.example.unio_meeting_backend.dto.ApiResponse;
import com.example.unio_meeting_backend.dto.MeetingHistoryResponse;
import com.example.unio_meeting_backend.service.MeetingHistoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/meetings")
public class MeetingHistoryController {

    @Autowired
    private MeetingHistoryService meetingHistoryService;

    @GetMapping("/history")
    public ResponseEntity<ApiResponse<List<MeetingHistoryResponse>>> getMeetingHistory(@RequestParam Long hostId) {
        List<MeetingHistoryResponse> history = meetingHistoryService.getMeetingHistory(hostId);
        return ResponseEntity.ok(
                ApiResponse.<List<MeetingHistoryResponse>>builder()
                        .success(true)
                        .message("Fetched meeting history successfully")
                        .data(history)
                        .build()
        );
    }
}
