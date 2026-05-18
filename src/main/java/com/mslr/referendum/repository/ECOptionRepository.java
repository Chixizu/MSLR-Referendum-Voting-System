package com.mslr.referendum.repository;

import com.mslr.referendum.domain.VoteOption; // <--- WAS MISSING
import org.springframework.data.jpa.repository.JpaRepository; // <--- WAS MISSING

public interface ECOptionRepository extends JpaRepository<VoteOption, Integer> {
}
