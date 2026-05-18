package com.mslr.referendum.service;

import com.mslr.referendum.domain.Voter;
import com.mslr.referendum.repository.VoterRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class VoterInfoService implements UserDetailsService {
    @Autowired
    private VoterRepo voterRepo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        if ("ec@referendum.gov.sr".equals(email)) {
            return User.builder().username("ec@referendum.gov.sr").password(passwordEncoder.encode("Shangrilavote&2025@")).roles("ADMIN").build();
        }
        Voter voter = voterRepo.findByVoterEmail(email);
        if (voter != null) {
            return User.builder().username(voter.getVoterEmail()).password(voter.getPasswordhash()).roles("VOTER").build();
        }

        throw new UsernameNotFoundException("User not found");
    }
}

