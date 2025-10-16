package com.example.unio_meeting_backend.serviceImpl;

import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.unio_meeting_backend.Entity.Meeting;
import com.example.unio_meeting_backend.Entity.MeetingParticipant;
import com.example.unio_meeting_backend.Repository.MeetingParticipantRepository;
import com.example.unio_meeting_backend.Repository.MeetingRepository;
import com.example.unio_meeting_backend.dto.JoinMeetingRequest;
import com.example.unio_meeting_backend.dto.JoinMeetingResponse;
import com.example.unio_meeting_backend.service.MeetingJoinService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class MeetingJoinServiceImpl implements MeetingJoinService {

    private final MeetingRepository meetingRepository;
    private final MeetingParticipantRepository participantRepository;

    @Override
    public JoinMeetingResponse joinMeeting(JoinMeetingRequest request) {

        Optional<Meeting> meetingOpt = meetingRepository.findAll()
                .stream()
                .filter(m -> m.getMeetingId().equals(request.getMeetingId()))
                .findFirst();

        if (meetingOpt.isEmpty()) {
            return new JoinMeetingResponse(null, "Meeting not found", "FAILED");
        }

        Meeting meeting = meetingOpt.get();

        if (!"ACTIVE".equalsIgnoreCase(meeting.getStatus())) {
            return new JoinMeetingResponse(meeting.getMeetingId(), "Meeting is not active", "FAILED");
        }

        // Save participant (optional)
        MeetingParticipant participant = MeetingParticipant.builder()
                .meetingId(meeting.getMeetingId())
                .userId(request.getUserId())
                .role("PARTICIPANT")
                .build();

        participantRepository.save(participant);

        return new JoinMeetingResponse(meeting.getMeetingId(), "Joined successfully", "SUCCESS");
    }
}
