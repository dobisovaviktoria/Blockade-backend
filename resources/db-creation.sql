--DROP DATABASE IF EXISTS game;

--CREATE DATABASE game;

CREATE TABLE IF NOT EXISTS player
(
    id         int PRIMARY KEY,
    player_name varchar(100) NOT NULL
    constraint uq_player_name UNIQUE,
    number_of_wins numeric,
    number_of_losses numeric
);

CREATE TABLE IF NOT EXISTS game
(
    game_id       int PRIMARY KEY,
    winner          varchar(100),
    duration numeric NOT NULL,
    date_and_time timestamp
);

CREATE TABLE IF NOT EXISTS moves(
    move_id serial primary key,
    player_id int,
            /*constraint fk_player_id references player(id),*/
    game_id int,
            /*constraint fk_game_id references game(game_id),*/
    move_duration numeric(7,2)
);