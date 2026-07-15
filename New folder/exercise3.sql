use personaltrainer;

-- SELECT COUNT(clientid) from client;

-- SELECT count(client.birthdate) from client; -- some clients have null birthdate

-- SELECT city, count(clientId) from client GROUP by city;

-- SELECT invoiceid, sum(price*quantity) invoice_total from invoiceLineItem group by invoiceId;

-- SELECT invoiceid, sum(price*quantity) invoice_total from invoiceLineItem group by invoiceId having sum(price*quantity) > 500 order by sum(price*quantity) desc ;

-- select description, avg( price*quantity) from InvoiceLineItem group by description;



-- SELECT c.clientid, firstname, lastname, sum(price*quantity) as total FROM client AS c
-- JOIN Invoice AS i ON i.clientid = c.clientid
-- JOIN invoiceLineitem AS ili ON ili.invoiceid = i.invoiceid
-- WHERE i.invoicestatus = 2
-- group by lastname, firstName
-- having sum(ili.price*ili.quantity) > 1000
-- order BY lastname, firstname;



-- select ec.name, count(e.exerciseid) from exercisecategory ec 
-- join exercise e on ec.ExerciseCategoryId = e.ExerciseCategoryId
-- group by ec.name
-- order by count(e.exerciseid) desc;

-- select e.Name, min(ei.Sets), max(ei.Sets), avg(ei.sets)  from exercise e
-- join exerciseinstance ei on e.ExerciseId=ei.ExerciseId
-- group by e.name
-- order by e.name;

-- select * from workout w
-- join clientworkout cw on w.workoutid = cw.workoutid
-- join client 
