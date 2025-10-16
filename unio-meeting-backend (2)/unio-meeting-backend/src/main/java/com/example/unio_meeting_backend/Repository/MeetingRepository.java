package com.example.unio_meeting_backend.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.unio_meeting_backend.Entity.Meeting;
@Repository
public interface MeetingRepository extends JpaRepository<Meeting, Long> {
    boolean existsByMeetingId(String meetingId);
    
	Meeting findByMeetingId(String meetingId);

	void deleteByMeetingId(String meetingId);

	List<Meeting> findByHostId(Long hostId);
}
