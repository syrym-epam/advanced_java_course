###Advanced Java Task4

##start application with docker compose:
docker compose up -d --build product-db mvc-service

##start localy
docker compose up -d product-db

cd mvc
mvn spring-boot:run

##USERS

email:                      role:
viewer@example.com          VIEW_INFO
admin@example.com           VIEW_INFO, VIEW_ADMIN
standard@example.com        STANDARD

pass same: Password123!


##For check Onetime secret message:
You need authorized user with 
    email: standard@example.com
    pass: Password123!

Paths:  /secrets/create
        /secrets/created
        /secrets/view

