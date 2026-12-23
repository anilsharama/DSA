# Write your MySQL query statement below
SELECT product_id ,year as  first_year , quantity,price
from Sales
where (Product_id ,year) in (
     SELECT product_id, MIN(year)
     from Sales
     group by product_id 
);