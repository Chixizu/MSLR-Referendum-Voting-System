package com.mslr.referendum.repository;

import com.mslr.referendum.domain.Voter;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VoterRepo extends JpaRepository<Voter, String> {

    Voter findByVoterEmail(String email);


    boolean existsBySsc(String ssc);
}