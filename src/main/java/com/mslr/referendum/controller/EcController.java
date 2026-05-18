package com.mslr.referendum.controller;

import com.mslr.referendum.domain.Referendum;
import com.mslr.referendum.domain.VoteOption;
import com.mslr.referendum.repository.ECOptionRepository;
import com.mslr.referendum.repository.ReferendumRepo;
import com.mslr.referendum.repository.VoterHistoryRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class EcController {

    @Autowired
    private ReferendumRepo referendumRepository;

    @Autowired
    private ECOptionRepository optionRepository;

    @Autowired
    private VoterHistoryRepo voterHistoryRepo;

    // 1. DASHBOARD
    @GetMapping("/commission-panel")
    public String showDashboard(Model model) {
        List<Referendum> allReferendums = referendumRepository.findAll();
        // Fix Null Statuses & Count Votes
        for (Referendum ref : allReferendums) {
            if (ref.getStatus() == null || ref.getStatus().isEmpty()) {
                ref.setStatus("CLOSED");
                referendumRepository.save(ref);
            }
            if (ref.getOptions() != null) {
                for (VoteOption opt : ref.getOptions()) {
                    Long count = voterHistoryRepo.countByVotedOptionId(opt.getOptId());
                    opt.setTempVoteCount(count != null ? count : 0L);
                }
            }
        }
        model.addAttribute("referendums", allReferendums);
        return "electioncomissionpanel";
    }


    @GetMapping("/referendumcreation")
    public String showCreateForm() {
        return "referendumcreation";
    }


    @PostMapping("/create-referendum")
    public String processCreateReferendum(@RequestParam String title, @RequestParam String description, @RequestParam String option1, @RequestParam String option2) {
        Referendum newRef = new Referendum();
        newRef.setTitle(title);
        newRef.setText(description);
        newRef.setStatus("CLOSED");

        referendumRepository.save(newRef);

        VoteOption opt1 = new VoteOption();
        opt1.setOptionText(option1);
        opt1.setReferendum(newRef);

        VoteOption opt2 = new VoteOption();
        opt2.setOptionText(option2);
        opt2.setReferendum(newRef);

        optionRepository.save(opt1);
        optionRepository.save(opt2);

        return "redirect:/commission-panel";
    }


    @GetMapping("/referendumedit")
    public String showEditForm(@RequestParam Integer id, Model model) {
        Referendum ref = referendumRepository.findById(id).orElse(null);
        if (ref == null || "OPEN".equals(ref.getStatus())) {
            return "redirect:/commission-panel?error=Cannot edit an open referendum";
        }
        model.addAttribute("referendum", ref);
        return "referendumedit";
    }


    @PostMapping("/referendumedit")
    public String processEditReferendum(@RequestParam Integer id, @RequestParam String title, @RequestParam String description, @RequestParam List<Integer> optionIds, @RequestParam List<String> optionTexts) {

        Referendum ref = referendumRepository.findById(id).orElse(null);
        if (ref != null) {
            ref.setTitle(title);
            ref.setText(description);
            referendumRepository.save(ref);


            for (int i = 0; i < optionIds.size(); i++) {
                Integer optId = optionIds.get(i);
                String optText = optionTexts.get(i);
                VoteOption opt = optionRepository.findById(optId).orElse(null);
                if (opt != null) {
                    opt.setOptionText(optText);
                    optionRepository.save(opt);
                }
            }
        }
        return "redirect:/commission-panel";
    }

    @PostMapping("/toggle-status")
    public String toggleStatus(@RequestParam Integer id) {
        Referendum ref = referendumRepository.findById(id).orElse(null);
        if (ref != null) {
            if ("OPEN".equals(ref.getStatus())) {
                ref.setStatus("CLOSED");
            } else {
                ref.setStatus("OPEN");
            }
            referendumRepository.save(ref);
        }
        return "redirect:/commission-panel";
    }
}