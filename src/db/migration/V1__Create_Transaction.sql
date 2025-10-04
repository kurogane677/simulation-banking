CREATE TABLE transactions(
	id CHAR(36) NOT NULL,
	from_account_number VARCHAR(20) NOT NULL,
	to_account_number VARCHAR(20) NOT NULL,
	amount DECIMAL(15,2),
	created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
	PRIMARY KEY (id)
)ENGINE=INNODB;

CREATE INDEX idx_from_account_number ON transctions(from_account_number);
CREATE INDEX idx_to_account_number ON transctions(to_account_number);