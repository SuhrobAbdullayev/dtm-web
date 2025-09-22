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
@Table(name = "users")
public class User implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @JsonProperty("user_id")
    @Column(name = "user_id")
    private Long userId;

    private String username;

    private String refferal;

    private int count;

    @Column(name = "is_join")
    @JsonProperty("is_join")
    private boolean isJoin;

    @Column(name = "secret")
    @JsonProperty("secret")
    private String secret;

    @Column(name = "uuid")
    @JsonProperty("uuid")
    private String uuid; //this

    @Column(name = "major1_subject_id")
    @JsonProperty("major1_subject_id")
    private Long major1Id; //this

    @Column(name = "major2_subject_id")
    @JsonProperty("major2_subject_id")
    private Long major2Id;  //this

    @Column(name = "has_attempted")
    @JsonProperty("has_attempted")
    private boolean hasAttempted; //this

    @Column(name = "is_blocked")
    @JsonProperty("is_blocked")
    private boolean isBlocked;

    @Column(name = "created_at")
    private Timestamp createdAt;
}
