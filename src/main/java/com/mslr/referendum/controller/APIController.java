package com.mslr.referendum.controller;

import com.mslr.referendum.domain.Referendum;
import com.mslr.referendum.domain.SccCode; // Added
import com.mslr.referendum.domain.VoteOption;
import com.mslr.referendum.repository.ReferendumRepo;
import com.mslr.referendum.repository.SccCodeRepo; // Added
import com.mslr.referendum.repository.VoterHistoryRepo;
import com.mslr.referendum.repository.VoterRepo; // Added
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
// removed class-level @RequestMapping to allow custom paths for each method
public class APIController {

    @Autowired
    private ReferendumRepo referendumRepo;

    @Autowired
    private VoterHistoryRepo voterHistoryRepo;

    @Autowired
    private VoterRepo voterRepo;

    @Autowired
    private SccCodeRepo sccCodeRepo;

    //task2
    @GetMapping("/mslr/referendums")
    public ResponseEntity<Map<String, Object>> getReferendumsByStatus(
            @RequestParam(name = "status") String status) {

        List<Referendum> allRefs = referendumRepo.findAll();
        List<Map<String, Object>> responseList = new ArrayList<>();

        for (Referendum ref : allRefs) {
            if (ref.getStatus() != null && ref.getStatus().equalsIgnoreCase(status)) {
                responseList.add(buildReferendumJson(ref));
            }
        }

        Map<String, Object> finalResponse = new HashMap<>();
        finalResponse.put("Referendums", responseList);

        return ResponseEntity.ok(finalResponse);
    }

    @GetMapping("/mslr/referendum/{id}")
    public ResponseEntity<Map<String, Object>> getReferendumById(@PathVariable Integer id) {
        Referendum ref = referendumRepo.findById(id).orElse(null);

        if (ref == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(buildReferendumJson(ref));
    }


    @GetMapping("/api/check-email")
    public ResponseEntity<Map<String, Object>> checkEmail(@RequestParam String email) {
        Map<String, Object> response = new HashMap<>();

        // Check
        boolean exists = voterRepo.findByVoterEmail(email) != null;

        response.put("available", !exists);
        response.put("message", exists ? "Email is already registered" : "Email is available");
        return ResponseEntity.ok(response);
    }

    @GetMapping("/api/check-scc")
    public ResponseEntity<Map<String, Object>> checkSCC(@RequestParam String scc) {
        Map<String, Object> response = new HashMap<>();


        if (scc == null || scc.length() != 10) {
            response.put("valid", false);
            response.put("message", "Code must be 10 characters");
            return ResponseEntity.ok(response);
        }


        SccCode codeEntity = sccCodeRepo.findByScc(scc);

        if (codeEntity == null) {
            response.put("valid", false);
            response.put("message", "Invalid Citizen Code");
        } else if (codeEntity.getUsed() == 1) {
            response.put("valid", false);
            response.put("message", "Code already used");
        } else {
            response.put("valid", true);
            response.put("message", "Valid code");
        }

        return ResponseEntity.ok(response);
    }


    private Map<String, Object> buildReferendumJson(Referendum ref) {
        Map<String, Object> map = new LinkedHashMap<>();
        map.put("referendum_id", String.valueOf(ref.getReferendumId()));
        map.put("status", ref.getStatus() != null ? ref.getStatus().toLowerCase() : "closed");
        map.put("referendum_title", ref.getTitle());
        map.put("referendum_desc", ref.getText());

        List<Map<String, String>> optionsList = new ArrayList<>();
        if (ref.getOptions() != null) {
            for (VoteOption opt : ref.getOptions()) {
                Long count = voterHistoryRepo.countByVotedOptionId(opt.getOptId());

                Map<String, String> optMap = new LinkedHashMap<>();
                optMap.put(String.valueOf(opt.getOptId()), opt.getOptionText());
                optMap.put("votes", String.valueOf(count != null ? count : 0));

                optionsList.add(optMap);
            }
        }

        Map<String, Object> optionsWrapper = new HashMap<>();
        optionsWrapper.put("options", optionsList);
        map.put("referendum_options", optionsWrapper);

        return map;
    }
}