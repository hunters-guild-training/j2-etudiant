-- DROP TABLE IF EXISTS quest_entity;
-- DROP TABLE IF EXISTS hunter_entity;
-- DROP TABLE IF EXISTS users;



INSERT INTO hunter_entity(name, rank, experience, status, hunter_class, mana, strength) VALUES
('Geralt', 5, 0, 'AVAILABLE', 'Warrior', null, 10),
('Yennefer', 7, 0, 'BUSY', 'Mage', 20, null),
('Ciri', 3, 0, 'AVAILABLE', 'Warrior', null, 8);

INSERT INTO quest_entity(title, description, danger_level, hunter_type, xp_reward, gold_reward, status, hunter_id) VALUES
('Chasse au dragon', 'Il faut tuer le mechant dragon', 6, 'Mixte', 500, 500, 'TODO', null),
('Fantome dans le grenier', 'Chasser ce maudit fantome effrayant', 12, 'Warrior', 200, 100, 'DONE', 2),
('Ramener de la viande', 'Chasser quelques sangliers pour le repas du soir', 8, 'Mage', 100, 50, 'PENDING', 2),
('Cueillir des fleurs', 'Cueillir 3 paquerettes pour ma grand mere', 2 , 'Mixte', 10, 10, 'TODO', null);

INSERT INTO users(id, username, password, role) VALUES
    ('a4b09236-2048-4748-aa14-4a9626a2b051', 'admin', '{noop}pass', 'ADMIN'),
    ('afe96fab-e126-44e1-9345-58a1356a8eb1', 'userA', '{noop}pass', 'USER');