package com.mslr.referendum.domain;

import jakarta.persistence.*;

@Entity
@Table(name = "voter_history")
@IdClass(VoterHistoryId.class)
public class VoterHistory {

    @Id
    @Column(name = "voter_email")
    private String voterEmail;

    @Id
    @Column(name = "referendum_id")
    private Integer referendumId;

    @Column(name = "voted_option_id")
    private Integer votedOptionId;


    public String getVoterEmail() {
        return voterEmail;
    }

    public void setVoterEmail(String voterEmail) {
        this.voterEmail = voterEmail;
    }

    public Integer getReferendumId() {
        return referendumId;
    }

    public void setReferendumId(Integer referendumId) {
        this.referendumId = referendumId;
    }

    public Integer getVotedOptionId() {
        return votedOptionId;
    }

    public void setVotedOptionId(Integer votedOptionId) {
        this.votedOptionId = votedOptionId;
    }
}