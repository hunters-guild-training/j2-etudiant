CREATE TABLE hunter_entity (
       id bigint PRIMARY KEY AUTO_INCREMENT,
       name VARCHAR(250) NOT NULL,
       rank NUMERIC NOT NULL,
       experience NUMERIC NOT NULL,
       status VARCHAR(250) NOT NULL,
       hunter_class VARCHAR(250) NOT NULL,
       mana NUMERIC,
       strength NUMERIC
);

CREATE TABLE quest_entity (
      id bigint PRIMARY KEY AUTO_INCREMENT,
      title VARCHAR(250) NOT NULL,
      description VARCHAR(250) NOT NULL,
      danger_level NUMERIC NOT NULL,
      hunter_type VARCHAR(50) NOT NULL,
      xp_reward NUMERIC NOT NULL,
      gold_reward NUMERIC NOT NULL,
      status VARCHAR(250) NOT NULL,
      paid BOOLEAN DEFAULT FALSE NOT NULL,
      hunter_id bigint,
      FOREIGN KEY (hunter_id) REFERENCES hunter_entity(id)
);

CREATE TABLE users (
       id UUID PRIMARY KEY,
       username VARCHAR(250) NOT NULL,
       password VARCHAR(250) NOT NULL,
       role VARCHAR(250) NOT NULL
);