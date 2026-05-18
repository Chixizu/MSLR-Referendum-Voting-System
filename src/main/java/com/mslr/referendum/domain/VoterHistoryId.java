package com.mslr.referendum.domain;

import java.io.Serializable;
import java.util.Objects;

public class VoterHistoryId implements Serializable {
    private String voterEmail;
    private Integer referendumId;

    public VoterHistoryId() {
    }

    public VoterHistoryId(String voterEmail, Integer referendumId) {
        this.voterEmail = voterEmail;
        this.referendumId = referendumId;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        VoterHistoryId that = (VoterHistoryId) o;
        return Objects.equals(voterEmail, that.voterEmail) && Objects.equals(referendumId, that.referendumId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(voterEmail, referendumId);
    }
}