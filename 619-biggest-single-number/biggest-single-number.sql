
SELECT MAX(num) as num
FROM MyNumbers
where num IN (
    select num
    from MyNumbers
    GROUP BY num
    HAVING COUNT(NUM)=1
);
