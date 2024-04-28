insert into player(player_name, number_of_wins, number_of_losses)
values ('player1', 2, 1),
       ('player2', 2, 4),
       ('player3', 3, 2),
       ('player4', 4, 3),
       ('player5', 5, 2),
       ('player6', 6, 2),
       ('player7', 7, 4)
returning *;

insert into game(game_id, winner, duration, date_and_time)
values (1, 'player1', 512, '2024-01-31'),
       (2, 'player2', 771, '2024-02-02'),
       (3, 'player3', 581, '2023-11-30'),
       (4, 'player4', 612, '2024-01-31'),
       (5, 'player5', 873, '2023-12-31'),
       (6, 'player6', 331, '2023-12-31')
returning *;

insert into moves(player_id, game_id, move_duration)
values (1, 3, 120),
       (5, 2, 160),
       (4, 1, 170),
       (2, 4, 133),
       (3, 5, 127)
returning *;