package com.dtm.dtmweb.entity;


import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.sql.Timestamp;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "questions")
public class Question {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @JsonProperty("subject_id")
    @Column(name = "subject_id", nullable = false)
    private Long subjectId;

    @JsonProperty("subject_name")
    @Column(name = "subject_name", nullable = false)
    private String subjectName;

    @JsonProperty("text")
    @Column(name = "text", nullable = false, columnDefinition = "TEXT")
    private String text;

    @JsonProperty("image_url")
    @Column(name = "image_url", columnDefinition = "TEXT")
    private String imageUrl;

    @JsonProperty("option_a")
    @Column(name = "option_a", nullable = false, columnDefinition = "TEXT")
    private String optionA;

    @JsonProperty("option_b")
    @Column(name = "option_b", nullable = false, columnDefinition = "TEXT")
    private String optionB;

    @JsonProperty("option_c")
    @Column(name = "option_c", nullable = false, columnDefinition = "TEXT")
    private String optionC;

    @JsonProperty("option_d")
    @Column(name = "option_d", nullable = false, columnDefinition = "TEXT")
    private String optionD;

    @JsonProperty("correct_option")
    @Column(name = "correct_option", nullable = false, length = 1)
    private String correctOption;

    @JsonProperty("created_at")
    @Column(name = "created_at")
    private Timestamp createdAt;
}
