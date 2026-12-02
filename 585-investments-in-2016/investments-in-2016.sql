# Write your MySQL query statement below
with tiv2015 as(
    select tiv_2015
    from Insurance
    group by tiv_2015
    having count(*)>1
),
latlon as(
    select lat,lon
    from Insurance
    group by lat,lon
    having count(*)=1
)

select round(sum(tiv_2016),2) tiv_2016
from Insurance
where tiv_2015 in(
    select tiv_2015
    from tiv2015
)
and (lat,lon) in(
    select lat,lon
    from latlon
)