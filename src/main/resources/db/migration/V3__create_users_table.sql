CREATE TABLE users
(
    id BIGINT NOT NULL AUTO_INCREMENT,

    username VARCHAR(50) NOT NULL,

    password VARCHAR(255) NOT NULL,

    email VARCHAR(100) NOT NULL,

    enabled BOOLEAN NOT NULL DEFAULT TRUE,

    account_non_expired BOOLEAN NOT NULL DEFAULT TRUE,

    account_non_locked BOOLEAN NOT NULL DEFAULT TRUE,

    credentials_non_expired BOOLEAN NOT NULL DEFAULT TRUE,

    created_at DATETIME NOT NULL,

    updated_at DATETIME NOT NULL,

    CONSTRAINT pk_users
        PRIMARY KEY (id),

    CONSTRAINT uk_user_username
        UNIQUE (username),

    CONSTRAINT uk_user_email
        UNIQUE (email)
);