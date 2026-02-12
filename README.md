Requirements: 

 Java 17
 Maven 
 PostgreSQL (install via `brew install postgresql@16 && brew services start postgresql@16`)
 Node.js 


Create the postgres DB: (data gets filled later when running the backend)
createdb urlshortener


Run backend on port 3001:

Make sure you are in backend directory 
mvn spring-boot:run


Running front end:

Make sure you are in the front end directory
npm install
npm run dev

Running tests in backend: 

mvn test (in backend directory)

Architecture: 

Front end: React
Backend: Java (Springboot)
Database: postgresql 


Justifications for tools used: 

Java - Personally I am the most familiar with java and springboot. I have used graphql before but java is just more familiar. I chose JDBC template because the queries are pretty simple and it lowers complexity compared to using JPA and hibernate. 

React - react has a lot of prebuilt tools and frameworks that I can use like Material UI. This allowed the configuration to be setup easily and did alot of leg work using existing code. 

postgresql: This project was simple enough to use alot of different databases, but postgres is well known and robust and works well with springboot and JDBC template. 

APIs: 
 POST  /api/v1/links  Create a short link wiht a slug
 GET  /api/v1/links  List all links with click counts 
 GET  /api/v1/links/{id}  Get a single link 
 DELETE  /api/v1/links/{id}  Delete a link and its clicks 
 GET  /api/v1/links/{id}/analytics  Total clicks, clicks by day, recent clicks 
 GET  /{slug} 302 redirect to target URL, this records the clicks 


What I used ai for: 

Data creation, for a test database it can be pretty tedious to manually create so much data so I fed the database structure to AI and used that. 

Some of the pom configurations it helps making sure versioning is compatiable and correct. 

I also used AI to help me with the UI layout. UI styles can be tedious and I am not a UI designer and dont have any mock ups so AI helps with making sure its designed well. 

I also used AI to help me create test cases. Althought I wrote the tests, it helped me create robust tests and test edge cases I could have possibly missed. 


HOW AM I PREVENTING REGRESSION:

1. I added robust tests that way if any changes are made that break existing code the tests will catch that. Benefits to test driven development. 
2. I also have alot of fault tolerance, consistency through the project using objects, errors. Also using a MVC model in a way even though the view is its own seperate project the backend has models and controllers to allow for easier expansion. Also if we were to create a large scale application off of this project it would be easy to add additional microservices. 