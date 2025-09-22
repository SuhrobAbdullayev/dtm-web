CREATE TABLE users
(
    id                BIGSERIAL PRIMARY KEY,
    user_id           BIGINT UNIQUE,
    username          VARCHAR(255),
    refferal          VARCHAR(255),
    count             INT       DEFAULT 0,
    is_join           BOOLEAN   DEFAULT FALSE,
    secret            VARCHAR(255) NOT NULL UNIQUE,
    uuid              UUID NOT NULL DEFAULT gen_random_uuid(),
    major1_subject_id INT,
    major2_subject_id INT,
    has_attempted     BOOLEAN NOT NULL DEFAULT FALSE,
    is_blocked        BOOLEAN DEFAULT FALSE NOT NULL,
    created_at        TIMESTAMP DEFAULT NOW() NOT NULL
);

CREATE EXTENSION IF NOT EXISTS "pgcrypto";

CREATE TABLE attempts
(
    id             BIGSERIAL PRIMARY KEY,
    user_id        BIGINT       NOT NULL,
    subject1_name  VARCHAR(255) NOT NULL,
    subject1_score INT          NOT NULL DEFAULT 0,
    subject2_name  VARCHAR(255) NOT NULL,
    subject2_score INT          NOT NULL DEFAULT 0,
    matem_score    INT          NOT NULL DEFAULT 0,
    tarix_score    INT          NOT NULL DEFAULT 0,
    ona_tili_score INT          NOT NULL DEFAULT 0,
    created_at     TIMESTAMP DEFAULT NOW() NOT NULL
);

CREATE TABLE subjects
(
    id         BIGSERIAL PRIMARY KEY,
    name       TEXT UNIQUE NOT NULL,
    count      INT         NOT NULL,
    created_at TIMESTAMPTZ NOT NULL DEFAULT now()
);

CREATE TABLE questions
(
    id             BIGSERIAL PRIMARY KEY,
    subject_id     BIGINT NOT NULL REFERENCES subjects (id),
    subject_name   VARCHAR(255) NOT NULL,
    text           TEXT NOT NULL,
    image_url      TEXT NOT NULL,
    option_a       TEXT NOT NULL,
    option_b       TEXT NOT NULL,
    option_c       TEXT NOT NULL,
    option_d       TEXT NOT NULL,
    correct_option VARCHAR(10) NOT NULL,
    created_at     TIMESTAMPTZ DEFAULT now()
);
