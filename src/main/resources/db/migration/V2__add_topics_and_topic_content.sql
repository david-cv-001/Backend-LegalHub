-- This migration changes the content model from two levels (unit -> subtopic)
-- to three levels (unit -> topic -> subtopic), and allows content, cards and
-- questions to belong to either a topic or a subtopic.
--
-- The current development database has no subtopics, content, cards or questions.
-- Fail explicitly instead of silently dropping data if that assumption changes.

DO $$
BEGIN
    IF EXISTS (SELECT 1 FROM subtopics) THEN
        RAISE EXCEPTION
            'V2 requires subtopics to be empty. Delete subtopics before applying this migration.';
    END IF;
END $$;

CREATE TABLE topics (
    id         BIGSERIAL PRIMARY KEY,
    unit_id    BIGINT NOT NULL REFERENCES units(id) ON DELETE CASCADE,
    code       VARCHAR(20) NOT NULL CHECK (code ~ '^[0-9]+\.[0-9]+$'),
    title      VARCHAR(255) NOT NULL,
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    updated_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    CONSTRAINT uq_topic_code_per_unit UNIQUE (unit_id, code)
);

CREATE INDEX idx_topics_unit_id ON topics(unit_id);

ALTER TABLE subtopics DROP CONSTRAINT uq_subtopic_code_per_unit;
DROP INDEX idx_subtopics_unit_id;
ALTER TABLE subtopics DROP COLUMN unit_id;
ALTER TABLE subtopics
    ADD COLUMN topic_id BIGINT NOT NULL REFERENCES topics(id) ON DELETE CASCADE;
ALTER TABLE subtopics
    ADD CONSTRAINT uq_subtopic_code_per_topic UNIQUE (topic_id, code);

CREATE INDEX idx_subtopics_topic_id ON subtopics(topic_id);

ALTER TABLE subtopic_content RENAME TO contents;
ALTER TABLE contents RENAME CONSTRAINT subtopic_content_pkey TO contents_pkey;
ALTER TABLE contents DROP CONSTRAINT subtopic_content_subtopic_id_key;
ALTER TABLE contents
    ADD COLUMN topic_id BIGINT REFERENCES topics(id) ON DELETE CASCADE;
ALTER TABLE contents ALTER COLUMN subtopic_id DROP NOT NULL;
ALTER TABLE contents
    ADD CONSTRAINT chk_contents_one_owner
        CHECK ((topic_id IS NOT NULL) <> (subtopic_id IS NOT NULL));

CREATE UNIQUE INDEX uq_contents_topic_id
    ON contents(topic_id)
    WHERE topic_id IS NOT NULL;

CREATE UNIQUE INDEX uq_contents_subtopic_id
    ON contents(subtopic_id)
    WHERE subtopic_id IS NOT NULL;

ALTER TABLE reinforcement_cards
    ADD COLUMN topic_id BIGINT REFERENCES topics(id) ON DELETE CASCADE;
ALTER TABLE reinforcement_cards ALTER COLUMN subtopic_id DROP NOT NULL;
ALTER TABLE reinforcement_cards
    ADD CONSTRAINT chk_cards_one_owner
        CHECK ((topic_id IS NOT NULL) <> (subtopic_id IS NOT NULL));

CREATE INDEX idx_cards_topic_id ON reinforcement_cards(topic_id);

ALTER TABLE questions
    ADD COLUMN topic_id BIGINT REFERENCES topics(id) ON DELETE CASCADE;
ALTER TABLE questions ALTER COLUMN subtopic_id DROP NOT NULL;
ALTER TABLE questions
    ADD CONSTRAINT chk_questions_one_owner
        CHECK ((topic_id IS NOT NULL) <> (subtopic_id IS NOT NULL));

CREATE INDEX idx_questions_topic_id ON questions(topic_id);
