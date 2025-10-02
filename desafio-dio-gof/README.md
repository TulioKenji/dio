CREATE USER 'springuser'@'localhost' IDENTIFIED BY '';
GRANT ALL PRIVILEGES ON desafiogof.* TO 'springuser'@'localhost';

o root não nega o acesso do spring caso esteja sem senha, necessário criar outro user no banco