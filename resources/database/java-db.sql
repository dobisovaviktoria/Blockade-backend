DROP
DATABASE IF EXISTS ascii02;

CREATE
DATABASE ascii02;

DROP TABLE IF EXISTS INT_leaderboard;

CREATE TABLE INT_leaderboard
(
    id          SERIAL primary key,
    player_name varchar(255) not null,
    move        numeric(2)   not null,
    score       numeric(3)   not null
);

INSERT INTO INT_leaderboard(player_name, move, score)
VALUES ('Team2',10,12);
