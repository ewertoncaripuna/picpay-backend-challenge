CREATE EXTENSION IF NOT EXISTS "pgcrypto";

ALTER TABLE tb_transfer ADD COLUMN transaction_id uuid;

UPDATE tb_transfer SET transaction_id = gen_random_uuid();

ALTER TABLE tb_transfer ALTER COLUMN transaction_id SET NOT NULL;

ALTER TABLE tb_transfer ADD CONSTRAINT uk_transaction_id UNIQUE (transaction_id);