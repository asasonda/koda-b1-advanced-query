INSERT into category(name) VALUES
('Bug'), ('Error'), ('Network')
on CONFLICT (name) do nothing