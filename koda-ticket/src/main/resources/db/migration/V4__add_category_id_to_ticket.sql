ALTER TABLE tickets add COLUMN category_id bigint;
ALTER Table tickets add CONSTRAINT fk_tickets_category FOREIGN KEY(category_id) REFERENCES category (id) on DELETE RESTRICT;

CREATE INDEX idx_tickets_category_id on tickets (category_id);