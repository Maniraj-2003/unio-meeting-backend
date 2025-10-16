package com.example.unio_meeting_backend.service;

import com.example.unio_meeting_backend.dto.MeetingHistoryResponse;
import java.util.List;

public interface MeetingHistoryService {
    List<MeetingHistoryResponse> getMeetingHistory(Long hostId);
}
