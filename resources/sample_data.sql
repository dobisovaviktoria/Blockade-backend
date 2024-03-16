insert into player(player_name, rank, number_of_games_played, number_of_wins, number_of_losses, percentage_of_games_won, avg_nr_of_moves_per_won_game, avg_duration_per_move)
values ('player1', 'rank1', 2, 1, 1, 50, 120, 178),
       ('player2', 'rank2', 4, 1, 3, 25, 115, 201),
       ('player3', 'rank3', 2, 2, 0, 100, 160, 181),
       ('player4', 'rank4', 3, 1, 2, 33, 241, 429),
       ('player5', 'rank5', 2, 1, 1, 50, 117, 200),
       ('player6', 'rank6', 2, 0, 2, 0, 131, 199),
       ('player7', 'rank7', 4, 3, 1, 75, 141, 211)
returning *;

insert into game(player_id, duration, date_and_time)
values (4, 512, '2024-01-31'),
       (5, 771, '2024-02-02'),
       (1, 581, '2023-11-30'),
       (2, 612, '2024-01-31'),
       (3, 873, '2023-12-31'),
       (4, 331, '2023-12-31')
returning *;

insert into player_statistics_per_game(player_id, game_id, avg_duration_per_move, number_of_moves, game_result)
values (1, 3, 120, 81, 'w'),
       (5, 2, 160, 77, 'w'),
       (4, 1, 170, 99, 'l'),
       (2, 4, 133, 117, 'l'),
       (3, 5, 127, 66, 'w')
returning *;