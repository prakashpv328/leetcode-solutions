# Write your MySQL query statement below
-- select product_id,if(new_price is not null,new_price,10) as price
-- from (
--     select product_id,new_price,max(change_date)
--     from Products
--     where change_date<="2019-08-16"
--     group by product_id
-- ) as temp
-- order by price desc


select product_id,
    coalesce((select p1.new_price from Products p1
    where p1.product_id=p.product_id and
        p1.change_date<='2019-08-16'
    order by p1.change_date desc limit 1
    ),10) as price
from (
    select distinct product_id
    from Products
) as p
-- order by price desc

