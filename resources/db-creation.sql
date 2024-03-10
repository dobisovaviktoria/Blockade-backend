DROP DATABASE IF EXISTS blockade14;

CREATE DATABASE blockade14;

CREATE TABLE IF NOT EXISTS player
(
    id         serial PRIMARY KEY,
    player_name varchar(100) NOT NULL
    constraint uq_player_name UNIQUE,
    rank        varchar(100),
    number_of_games_played numeric,
    number_of_wins numeric,
    number_of_losses numeric,
    percentage_of_games_won numeric,
    avg_nr_of_moves_per_won_game numeric,
    avg_duration_per_move numeric
);

CREATE TABLE IF NOT EXISTS game
(
    game_id       serial PRIMARY KEY,
    player_id int
        CONSTRAINT fk_player_id REFERENCES player (id),
    duration numeric NOT NULL,
    date_and_time timestamp
);

CREATE TABLE IF NOT EXISTS player_statistics_per_game(
    player_id int
            constraint fk_player_id references player(id),
    game_id int
            constraint fk_game_id references game(game_id),
    avg_duration_per_move numeric,
    number_of_moves numeric,
    game_result char(1)
                constraint ch_game_result check (lower(game_result) like 'w' or lower(game_result) like 'l')

);