package com.mslr.referendum.controller;

import com.mslr.referendum.domain.SccCode;
import com.mslr.referendum.domain.Voter;
import com.mslr.referendum.repository.SccCodeRepo;
import com.mslr.referendum.repository.VoterRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;
import java.time.Period;

@Controller
public class VoterRegistrationController {

    @Autowired
    private VoterRepo voterRepo;

    @Autowired
    private SccCodeRepo sccCodeRepo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @PostMapping("/register")
    public String processRegistration(@RequestParam String email, @RequestParam String firstName,
                                      @RequestParam String lastName,
                                      @RequestParam String dob, @RequestParam String password, @RequestParam String scc, Model model) {

        // 18+ checks
        LocalDate birthDate = LocalDate.parse(dob);
        LocalDate today = LocalDate.now();
        int age = Period.between(birthDate, today).getYears();

        if (age < 18) {
            return "redirect:/register?error=You must be at least 18 years old to register.";
        }

        //Email dupe Check
        if (voterRepo.findByVoterEmail(email) != null) {
            return "redirect:/register?error=Email already registered";
        }


        SccCode sccEntity = sccCodeRepo.findByScc(scc);
        if (sccEntity == null) {
            return "redirect:/register?error=Invalid Citizen Code (SCC)";
        }
        if (sccEntity.getUsed() == 1) {
            return "redirect:/register?error=This SCC has already been used";
        }


        Voter newVoter = new Voter();
        newVoter.setVoterEmail(email);
        newVoter.setFullname(firstName + " " + lastName); // Concate
        newVoter.setDob(dob);
        newVoter.setPasswordhash(passwordEncoder.encode(password));
        newVoter.setSsc(scc);


        voterRepo.save(newVoter);
        sccEntity.setUsed(1);
        sccCodeRepo.save(sccEntity);

        return "redirect:/login?success=Registration complete. Please login.";
    }
}