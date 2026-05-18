package com.mslr.referendum.controller;

import com.mslr.referendum.domain.Referendum;
import com.mslr.referendum.domain.VoterHistory;
import com.mslr.referendum.repository.ReferendumRepo;
import com.mslr.referendum.repository.VoterHistoryRepo;
import com.mslr.referendum.repository.VoterRepo; // may remove later
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;


@Controller
public class MSLRdashboardHub {

    @Autowired
    private ReferendumRepo referendumRepo;
    @Autowired
    private VoterHistoryRepo voterHistoryRepo;
    @Autowired
    private com.mslr.referendum.repository.VoterRepo voterRepo;

    @GetMapping("/dashboard")
    public String routeUserToArea(Authentication auth, Model model) {

        if (auth.getAuthorities().contains(new SimpleGrantedAuthority("ROLE_ADMIN"))) {
            return "redirect:/commission-panel";
        }
        model.addAttribute("referendums", referendumRepo.findAll());
        return "voterdashboardarea";
    }

    @PostMapping("/cast-vote")
    public String castVote(@RequestParam Integer referendumId, @RequestParam(required = false) Integer optionId, Authentication auth) {

        if (optionId == null) {
            return "redirect:/dashboard?error=Please select an option.";
        }


        Referendum ref = referendumRepo.findById(referendumId).orElse(null);
        if (ref == null || !"OPEN".equals(ref.getStatus())) {
            return "redirect:/dashboard?error=Voting is currently CLOSED for this referendum.";
        }

        try {
            VoterHistory vote = new VoterHistory();
            vote.setVoterEmail(auth.getName());
            vote.setReferendumId(referendumId);
            vote.setVotedOptionId(optionId);

            voterHistoryRepo.save(vote);


            long totalVoters = voterRepo.count();
            long votesForThisOption = voterHistoryRepo.countByVotedOptionId(optionId);

            if (totalVoters > 0 && votesForThisOption >= (totalVoters * 0.5)) {
                ref.setStatus("CLOSED");
                referendumRepo.save(ref);
            }
            return "redirect:/dashboard?success=Vote Recorded!";
        } catch (Exception e) {
            return "redirect:/dashboard?error=You have already voted on this referendum.";
        }
    }
}