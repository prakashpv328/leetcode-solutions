# Write your MySQL query statement below
select name from SalesPerson s1
where s1.sales_id not in(
    select o.sales_id
    from  Orders o
        left join Company c on o.com_id=c.com_id
    where c.name="RED"
)