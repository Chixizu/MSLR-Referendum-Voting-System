package com.mslr.referendum.repository;

import com.mslr.referendum.domain.VoterHistory;
import com.mslr.referendum.domain.VoterHistoryId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface VoterHistoryRepo extends JpaRepository<VoterHistory, VoterHistoryId> {

    @Query("SELECT COUNT(v) FROM VoterHistory v WHERE v.votedOptionId = ?1")
    Long countByVotedOptionId(Integer optionId);
}