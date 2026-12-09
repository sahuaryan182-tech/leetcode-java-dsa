# Write your MySQL query statement below
SELECT (select DISTINCT(salary) 
from Employee
Order by salary  DESC 
LIMIT 1 OFFSET 1
) as SecondHighestSalary;