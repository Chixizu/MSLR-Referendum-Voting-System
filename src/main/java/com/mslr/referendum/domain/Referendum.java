package com.mslr.referendum.domain;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "referendum")
public class Referendum {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer referendumId;

    @Column(columnDefinition = "LONGTEXT")
    private String text;


    @OneToMany(mappedBy = "referendum", cascade = CascadeType.ALL)
    private List<VoteOption> options;

    // Gget and set

    public Integer getReferendumId() {
        return referendumId;
    }

    public void setReferendumId(Integer referendumId) {
        this.referendumId = referendumId;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public List<VoteOption> getOptions() {
        return options;
    }

    public void setOptions(List<VoteOption> options) {
        this.options = options;
    }

//  new qu 1.2


    private String title;
    private String description;
    private String status;


    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}