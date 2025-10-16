package com.example.unio_meeting_backend.serviceImpl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.unio_meeting_backend.Entity.Meeting;
import com.example.unio_meeting_backend.Repository.MeetingRepository;
import com.example.unio_meeting_backend.dto.MeetingHistoryResponse;
import com.example.unio_meeting_backend.service.MeetingHistoryService;

@Service
public class MeetingHistoryServiceImpl implements MeetingHistoryService {

    @Autowired
    private MeetingRepository meetingRepository;

    @Override
    public List<MeetingHistoryResponse> getMeetingHistory(Long hostId) {
        List<String> statuses = List.of("ENDED", "DELETED");

        List<Meeting> meetings = meetingRepository.findByHostId(hostId);

        return meetings.stream()
                .map(m -> MeetingHistoryResponse.builder()
                        .meetingId(m.getMeetingId())
                        .title(m.getTitle())
                        .status(m.getStatus())
                        .endedAt(m.getEndedAt() != null ? m.getEndedAt().toString() : null)
                        .createdAt(m.getCreatedAt() != null ? m.getCreatedAt().toString() : null)
                        .build())
                .collect(Collectors.toList());
    }
}
