# Write your MySQL query statement below
select today.id from Weather  as today inner join Weather as yesterday  on 

    datediff(today.recordDate,yesterday.recordDate)=1 and today.temperature>yesterday.temperature;
