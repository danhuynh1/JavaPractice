use world;

-- a1;
-- ID : ai int, primarykey
-- Name : char(35)
-- country code : char(3)
-- District : char(20)
-- Population : int
-- select * from city limit 10;

-- primary key code, name, continent, region, surface area, indepyear, population, lifeexpectancy,gnp,gnpold,localname,governmentform,headofstate
-- select * from country limit 10;

-- pk code : ;language, isofficial , percentange
-- select * from countrylanguage limit 10;

-- a2 

-- SELECT * from city where population <10000 order by population desc;

-- a3

-- select c.name cityName, co.name countryName, co.region from city c
-- join country co on c.countrycode = co.Code
-- order by co.region, co.name, c.name;

-- SELECT c.`Name` CountryName, ci.`Name` CityName, c.Region  FROM country as c
-- JOIN city AS ci ON ci.CountryCode = c.`Code`
-- order by c.region, c.`name`, ci.`name`;

-- a4 
-- select c.name, cl.Language,cl.Percentage from country c
-- join countrylanguage cl on c.code = cl.countrycode
-- where cl.language = "French" and cl.percentage > 0
-- order by cl.percentage desc;

-- a5
-- select name,continent,Population from country where IndepYear is null order by name;

-- a6
-- select c.name countryName, cl.Language, cl.percentage from country c
-- left join countrylanguage cl on cl.CountryCode = c.Code
-- order by c.name, cl.percentage desc;

-- a7
-- select c.name countryName, c.continent from country c
-- left join countrylanguage cl on cl.CountryCode = c.Code
-- where cl.language is null
-- order by c.continent,c.name;

-- a8 
-- select co.name, sum(c.population) TotalCityPopulation from city c 
-- join country co on co.code = c.CountryCode
-- group by co.name
-- order by sum(c.population);


-- a9
-- select co.continent, avg(c.population) averageCityPopulation from city c 
-- join country co on co.code = c.CountryCode
-- group by co.continent
-- order by  avg(c.population) desc ;


-- a10
-- select name,gnp from country 
-- order by gnp desc 
-- limit 10;

-- a11
-- select c.name as City,	co.Name as Country, c.population as Population, cl.Language as languageSpoken from city c 
-- join country co ON c.countrycode = co.code
-- join countryLanguage cl on co.code = cl.countrycode
-- where cl.IsOfficial = 'T'
-- order by c.name;



-- a12
-- select co.name as Country, c.name as Capital from city c
-- right join country co on co.Code=c.CountryCode
-- where c.id = co.Capital or co.capital is null
-- order by co.name;

