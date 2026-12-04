# Write your MySQL query statement below
select name as Employee
from Employee e1
where e1.salary > (
    select salary
    from Employee e2
    where e2.id=e1.managerid
)

-- select name as Employee
-- from Employee e1
-- left join Employee e2
-- on e1.manager_id=e2.id
-- where e1.salary>e2.salary