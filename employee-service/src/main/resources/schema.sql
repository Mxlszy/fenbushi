CREATE TABLE IF NOT EXISTS employee (
    empid VARCHAR(64) PRIMARY KEY,
    ename VARCHAR(64) NOT NULL,
    email VARCHAR(128) NOT NULL,
    age INT,
    address VARCHAR(255),
    salary DOUBLE,
    hiredate VARCHAR(64)
);

