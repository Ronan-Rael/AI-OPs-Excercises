CREATE TABLE bank_account (
    AccountNumber   BIGINT AUTO_INCREMENT PRIMARY KEY,
    CustomerId    INT NOT NULL,
    AccountType VARCHAR(10) NOT NULL CHECK (AccountType in ("CURRENT", "SAVINGS")),
    Balance DECIMAL(12,2) DEFAULT 0.00,
    DateCreated DATE,
    InterestRate DECIMAL(12,2) DEFAULT 0.0,
    CONSTRAINT fk_customer
		FOREIGN KEY (CustomerId)
        REFERENCES customer(CustomerId)
        ON DELETE CASCADE
        ON UPDATE CASCADE
);

CREATE TABLE bank_transaction (
	TransactionId INT AUTO_INCREMENT PRIMARY KEY,
    AccountNumber BIGINT,
    TransactionType VARCHAR(20) NOT NULL CHECK (TransactionType in ("DEPOSIT", "WITHDRAWL", "TRANSFER")),
    Amount DECIMAL(12,2),
    TransactionReference VARCHAR(50),
    TransactionDate TIMESTAMP,
    CONSTRAINT fk_account
		FOREIGN KEY (AccountNumber)
        REFERENCES bank_account(AccountNumber)
        ON DELETE CASCADE
        ON UPDATE CASCADE
);

DELIMITER $$
CREATE TRIGGER after_transaction_insert
AFTER INSERT ON bank_transaction
FOR EACH ROW
BEGIN
	DECLARE csv VARCHAR(100);
    DECLARE firstParty BIGINT;
    DECLARE secondParty BIGINT;
    SET csv = NEW.TransferReference;
    IF NEW.transaction_type IN ('DEPOSIT') THEN
        UPDATE bank_account 
        SET Balance = Balance + NEW.Amount 
        WHERE AccountNumber = NEW.AccountNumber;
        
    ELSEIF NEW.transaction_type IN ('WITHDRAWAL') THEN
        UPDATE bank_account 
        SET Balance = Balance - NEW.Amount 
        WHERE AccountNumber = NEW.AccountNumber;
        
	ELSEIF NEW.transaction_type IN ('TRANSFER') THEN
		-- Write Code Here
    END IF;
END$$

DELIMITER ;