package com.dtm.dtmweb.entity;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.sql.Timestamp;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "attempts")
public class Attempt implements Serializable {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @JsonProperty("user_id")
    @Column(name = "user_id")
    private Long userId;

    @JsonProperty("subject1_name")
    @Column(name = "subject1_name")
    private String subject1Name;

    @JsonProperty("subject1_score")
    @Column(name = "subject1_score")
    private int subject1Score;

    @JsonProperty("subject2_name")
    @Column(name = "subject2_name")
    private String subject2Name;

    @JsonProperty("subject2_score")
    @Column(name = "subject2_score")
    private int subject2Score;

    @JsonProperty("matem_score")
    @Column(name = "matem_score")
    private int matemScore;

    @JsonProperty("tarix_score")
    @Column(name = "tarix_score")
    private int tarixScore;

    @JsonProperty("ona_tili_score")
    @Column(name = "ona_tili_score")
    private int onaTiliScore;

    @Column(name = "created_at")
    private Timestamp createdAt;

}
