use personaltrainer;
-- select * from exercise

-- select * from client

-- select * from Client where city = 'Metairie';

-- select * from client where clientId = '818u7faf-7b4b-48a2-bf12-7a26c92de20c';

-- select * from goal;

-- select name, LevelId from workout;

-- select name, LevelId, Notes from workout where Levelid = 2;

-- select firstName,lastName,city from client 
-- where (city = 'Metairie') 
-- OR (city = 'Kenner') 
-- OR (city = 'Gretna');

-- Select firstname,lastname,birthdate from client where extract(year from birthdate)  >=1980  and extract(year from birthdate)<=1989;
-- Select firstname,lastname,birthdate from client where extract(year from birthdate) between 1980 AND 1989;
-- select * from login where emailAddress like "%.gov";
-- select * from login where emailAddress not like "%.com";
-- select firstName,lastname from client where birthdate is null;

-- select name from exercisecategory where parentcategoryid is not null;

-- select name,notes from workout where levelId = 3 and notes like "%you%";

-- SELECT FirstName, LastName, City FROM `client`
-- WHERE (LastName lIKE "L%" OR "M%" OR "N%") AND City = "LaPlace";

-- SELECT InvoiceId, Description, Price, Quantity, ServiceDate, (Price*Quantity) AS line_item_total FROM InvoiceLineItem
-- WHERE (Price*Quantity) BETWEEN 15 and 25;

-- SELECT EmailAddress FROM login
-- WHERE ClientId = (SELECT ClientId FROM 'client' WHERE FirstName = "Estrella" and LastName = "Bazely");

-- (SELECT 'Name' FROM goal WHERE GoalId IN (SELECT GoalId FROM workoutgoal WHERE WorkoutId = (SELECT WorkoutId FROM workout WHERE 'Name' = "This Is Parkour")));

-- SELECT WorkoutId FROM workout WHERE 'Name' = "This Is Parkour";