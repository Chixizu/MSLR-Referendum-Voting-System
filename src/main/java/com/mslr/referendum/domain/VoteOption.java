package com.mslr.referendum.domain;

import jakarta.persistence.*;

@Entity
@Table(name = "referendum_options")
public class VoteOption {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "opt_id")
    private Integer optId;

    @Column(name = "option_text", columnDefinition = "LONGTEXT")
    private String optionText;

    @ManyToOne
    @JoinColumn(name = "referendum_id")
    private Referendum referendum;




    @Transient
    private Long tempVoteCount = 0L;

    public Long getTempVoteCount() {
        return tempVoteCount;
    }

    public void setTempVoteCount(Long tempVoteCount) {
        this.tempVoteCount = tempVoteCount;
    }


    public Integer getOptId() {
        return optId;
    }

    public void setOptId(Integer optId) {
        this.optId = optId;
    }

    public String getOptionText() {
        return optionText;
    }

    public void setOptionText(String optionText) {
        this.optionText = optionText;
    }

    public Referendum getReferendum() {
        return referendum;
    }

    public void setReferendum(Referendum referendum) {
        this.referendum = referendum;
    }
}