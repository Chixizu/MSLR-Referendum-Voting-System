package com.mslr.referendum.repository;

import com.mslr.referendum.domain.SccCode;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SccCodeRepo extends JpaRepository<SccCode, String> {
    SccCode findByScc(String scc);
}