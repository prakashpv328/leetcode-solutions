# Write your MySQL query statement below
(select u.name as results
from Users u left join MovieRating m
    on u.user_id=m.user_id
group by u.user_id
order by count(*) desc,u.name asc
limit 1)

union all

(select m.title as result
from Movies m left join MovieRating mr
    on m.movie_id=mr.movie_id
where created_at between '2020-02-01' and '2020-02-29'
group by m.movie_id
order by avg(mr.rating) desc,m.title asc
limit 1)


