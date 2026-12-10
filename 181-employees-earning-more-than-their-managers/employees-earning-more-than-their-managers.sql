select a.name as Employee from Employee a where a.salary >(
    select b.salary from Employee b where(b.id=a.managerId)
);