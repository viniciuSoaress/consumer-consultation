CREATE TABLE consultation(
    id UUID PRIMARY KEY,
    hours TIMESTAMP,
    description VARCHAR(70),
    user_id UUID,
    user_name VARCHAR(30),
    user_email VARCHAR
);