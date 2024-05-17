insert into player(id, player_name, number_of_wins, number_of_losses)
values (1, 'player1', 2, 1),
       (2, 'player2', 2, 4),
       (3, 'player3', 3, 2),
       (4, 'player4', 4, 3),
       (5, 'player5', 5, 2),
       (6, 'player6', 6, 2),
       (7, 'player7', 7, 4)
returning *;

insert into game(game_id, winner, duration, date_and_time)
values (1, 'player1', 9, '2024-01-31'),
       (2, 'player2', 45, '2024-02-02'),
       (3, 'player3', 581, '2023-11-30'),
       (4, 'player4', 61, '2024-01-31'),
       (5, 'player5', 80, '2023-12-31'),
       (6, 'player6', 1, '2023-12-31')
returning *;

insert into moves(player_id, game_id, move_duration)
values (1, 1, 1.2),
       (2, 2, 16),
       (3, 3, 1.4),
       (4, 4, 1.6),
       (5, 5, 1.2)
returning *;