-- liquibase formatted sql

-- changeset shayan:1771847750568-1
CREATE SEQUENCE IF NOT EXISTS insurance_provider_seq START WITH 1 INCREMENT BY 1;

-- changeset shayan:1771847750568-2
CREATE SEQUENCE IF NOT EXISTS insurance_quotes_seq START WITH 1 INCREMENT BY 1;

-- changeset shayan:1771847750568-3
CREATE TABLE insurance_providers
(
    id         BIGINT NOT NULL,
    title      VARCHAR(100),
    logo       VARCHAR(100),
    rate       DECIMAL(23, 8),
    created_at TIMESTAMP WITHOUT TIME ZONE,
    updated_at TIMESTAMP WITHOUT TIME ZONE,
    deleted_at TIMESTAMP WITHOUT TIME ZONE,
    CONSTRAINT pk_insurance_providers PRIMARY KEY (id)
);

-- changeset shayan:1771847750568-4
CREATE TABLE insurance_quotes
(
    id                 BIGINT NOT NULL,
    provider_id        BIGINT,
    coverage           VARCHAR(255),
    amount             DECIMAL(23, 8),
    tax_amount         DECIMAL(23, 8),
    grand_total_amount DECIMAL(23, 8),
    created_at         TIMESTAMP WITHOUT TIME ZONE,
    updated_at         TIMESTAMP WITHOUT TIME ZONE,
    deleted_at         TIMESTAMP WITHOUT TIME ZONE,
    CONSTRAINT pk_insurance_quotes PRIMARY KEY (id)
);

-- changeset shayan:1771847750568-5
ALTER TABLE insurance_quotes
    ADD CONSTRAINT FK_INSURANCE_QUOTES_ON_PROVIDER FOREIGN KEY (provider_id) REFERENCES insurance_providers (id);

