SELECT id, movie, description, rating
FROM Cinema
where id%2 = 1
and description != 'boring'
ORDER BY rating DESC