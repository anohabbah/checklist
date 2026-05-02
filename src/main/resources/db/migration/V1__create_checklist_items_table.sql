CREATE TABLE checklist_items
(
    id          BIGSERIAL PRIMARY KEY,
    title       VARCHAR(255) NOT NULL,
    description VARCHAR(2000),
    done    BOOLEAN      NOT NULL DEFAULT FALSE
);
