# Write your MySQL query statement below
select 
    DATE_FORMAT(trans_date, '%Y-%m') as month,
    country,
    count(*) trans_count,
    sum(state="approved") as approved_count,
    sum(amount) as trans_total_amount,
    sum(if(state="approved",amount,0)) as approved_total_amount
from Transactions t
group by month,country