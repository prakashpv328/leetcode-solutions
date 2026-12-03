-- SELECT 
--     p.product_id,
--     p.product_name
-- FROM Product p
-- WHERE EXISTS (
--     SELECT 1
--     FROM Sales s
--     WHERE s.product_id = p.product_id
--       AND s.sale_date BETWEEN '2019-01-01' AND '2019-03-31'
-- )
-- AND NOT EXISTS (
--     SELECT 1
--     FROM Sales s
--     WHERE s.product_id = p.product_id
--       AND s.sale_date NOT BETWEEN '2019-01-01' AND '2019-03-31'
-- );

select product_id,product_name
from Product
where product_id in (
    select product_id
    from Sales s
    where sale_date between '2019-01-01' and '2019-03-31'
)
and product_id not in (
    select product_id
    from Sales s
    where sale_date not between '2019-01-01' and '2019-03-31'
)