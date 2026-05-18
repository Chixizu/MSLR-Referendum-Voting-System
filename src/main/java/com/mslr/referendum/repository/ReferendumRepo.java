package com.mslr.referendum.repository;

import com.mslr.referendum.domain.Referendum;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReferendumRepo extends JpaRepository<Referendum, Integer> {


}
