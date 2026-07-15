use personaltrainer;

-- a1
-- SELECT * from ExerciseCategory AS EC
-- JOIN Exercise as E on EC.ExerciseCategoryId = E.ExerciseCategoryId;

-- a2
-- Select EC.name, E.name from ExerciseCategory AS EC
-- JOIN Exercise as E on EC.ExerciseCategoryId = E.ExerciseCategoryId 
-- WHERE EC.ParentCategoryId is null;

-- a3
-- Select CategoryName.name, ExerciseName.name FROM ExerciseCategory as CategoryName
-- Join Exercise as ExerciseName on CategoryName.ExerciseCategoryId = ExerciseName.ExerciseCategoryId where CategoryName.ParentCategoryId is null;

-- a4
-- Select c.firstName, c.lastName, c.birthDate, l.emailAddress FROM client as c
-- join login as l on c.clientId = l.clientid where c.birthdate between '1990/01/01' and '1999/12/30';

-- a5
-- select w.name, c.firstName, c.lastname from clientworkOut as cw
-- join workout as w on cw.workoutId = w.workoutId
-- join client as c on cw.clientid = c.clientid
-- where c.lastname like "C%";

-- a6
-- select w.name,g.name from workout as w
-- join workoutgoal wg on w.workoutid = wg.workoutid
-- join goal as g on wg.goalid = g.goalid;

-- a7
-- select c.firstName,c.lastName,l.clientId, l.emailAddress from client as c
-- left join login as l on c.clientId = l.clientId;

-- select c.firstName,c.lastName,l.clientId, l.emailAddress from client as c
-- left join login as l on c.clientId = l.clientId
-- where l.clientId is null;

-- SELECT * FROM Client c
-- LEFT OUTER JOIN Login l ON c.ClientId = l.ClientId
-- WHERE c.FirstName = 'Romeo'
-- AND c.LastName = 'Seaward';

-- select p.name parentCategory, ec.name category from exerciseCategory ec join exerciseCategory p On ec.parentCategoryId = p.exerciseCategoryId;

-- select p.name parentCategory, ec.name category from exerciseCategory ec left join exerciseCategory p On ec.parentCategoryId = p.exerciseCategoryId;

-- select c.firstName,c.lastName from client c left join clientworkout cw on c.clientid = cw.clientid where cw.workoutid is null;

-- select w.name workoutName, w.levelId from client c
-- join clientgoal cg on c.clientid = cg.ClientId
-- join workoutgoal wg on cg.goalid = wg.goalid
-- join workout w on w.workoutid = wg.workoutid
-- where c.firstName = 'Shell'
-- And c.lastName = 'Creane'
-- and w.levelId = 1;

-- select w.name workout, g.name goal from workout w 
-- left join workoutgoal wg on w.workoutid = wg.workoutid and wg.goalid = 10
-- left join goal g on wg.goalid=g.goalid;

select w.name workoutname, e.name exercisename from workout w 
join workoutday wd on w.workoutid = wd.workoutid
join workoutdayexerciseinstance wdei on wd.workoutdayid = wdei.workoutdayid
join exerciseinstance ei on wdei.exerciseinstanceid=ei.exerciseinstanceid
join exercise e on ei.exerciseid=e.excersieid;