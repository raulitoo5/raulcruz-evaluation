
## RAÚL CRUZ EVALUATION

This project is a RESTful API built with Spring Boot that manages 
football-related data, including players, teams, and leagues. 
It demonstrates a **clean, hexagonal architecture** with a clear separation 
of concerns, and it includes full **CRUD operations** with robust **validation 
and custom exception handling**.

## 🛠️ Technologies Used
* **Framework:** Spring Boot
* **Build Tool:** Maven
* **Language:** Java 17
* **API:** Spring Web (REST controllers)
* **Database:** H2 In-Memory Database
* **Utilities:** Lombok, MapStruct, Postman (for testing endpoints)

##📋 Prerequisites
Before running the project, make sure you have installed:
* Java 17 or higher ✅
* Maven ✅
* Postman for testing REST endpoints ✅


💻 Installation
1.  **Clone the repository:**
    ```bash
    git clone https://gitlab.nfqsolutions.es/raul.cruz/raulcruz-evaluation
    cd raulcruz-evaluation
    ```
2.  **Build the project:**
    ```bash
    mvn clean install
    ```
3.  **Run the application:**
    ```bash
    mvn spring-boot:run
    ```
    The application will start at:
    `http://localhost:8080`
    You can access the H2 Console (optional) at:
    `http://localhost:8080/h2-console`


## ✅ Features & Endpoints

### 1. Entity: `Jugador` (Player) ⚽
* **Fields:** `id_jugador`, `nombre`, `apellidos`, `edad`, `email`, `equipo` (Team), `posicion` (List).
* **Validation:** All fields are non-empty. `email` must be a valid email address.
* **Endpoints:**
    * `POST /jugadores` → Create a new player.
    * `PATHC /jugadores/{id}` → Update an existing player by ID.
    * `DELETE /jugadores/{id}` → Delete a player by ID.
    * `GET /jugadores/{id}` → Find a player by ID (detailed view).
    * `GET /jugadores` → List all players (simplified view).

### 2. Entity: `Equipo` (Team) 🏆
* **Fields:** `id_equipo`, `nombre_equipo`, `jugadores` (List of Players), `liga` (League).
* **Validation:** `nombre_equipo` is non-empty.
* **Endpoints:**
    * `POST /equipos` → Create a new team.
    * `PUT /equipos/{id}` → Update an existing team by ID.
    * `DELETE /equipos/{id}` → Delete a team by ID. **(Note: Deleting a team with associated players will require handling the relationship properly)**
    * `GET /equipos/{id}` → Find a team by ID (detailed view).
    * `GET /equipos` → List all teams (simplified view).

### 3. Entity: `Liga` (League) 🌎
* **Fields:** `id_liga`, `nombre_liga`, `descripcion`, `activa` (boolean), `equipos` (List of Teams).
* **Validation:** `nombre_liga` is non-empty. `activa` has a default value of `false`.
* **Endpoints:**
    * `POST /ligas` → Create a new league.
    * `PUT /ligas/{id}` → Update an existing league by ID.
    * `DELETE /ligas/{id}` → Delete a league by ID. **(Note: Deleting a league with associated teams will require handling the relationship properly)**
    * `GET /ligas/{id}` → Find a league by ID (detailed view).
    * `GET /ligas` → List all leagues (simplified view).
* 

📝 Business Logic & Entity Relationships
This section explains key business rules and how to manage relationships between entities.

## League & Team Association 🏆
- You cannot associate a team with a league directly through a league endpoint.

- To link a team to a league, you must use the Team PATCH endpoint
(/equipos/{id}) and provide the league's ID in the request body.
The league's teams will be updated automatically.



## Team & Player Association 🤝
- You cannot add players to a team directly through a team endpoint.
- Instead, use the Player PATCH endpoint (/players/{id}) to assign a team to a player.


CORRECCIONES (APLICAR TAMBIÉN A EJERCICIO 5)

GUARDAR EN RESOURCES TODO LO DE POSTMAN. EXPORTAR FICHER 
CON LAS PRUEBAS DE LOS ENDPOINTS CREADOS. 
-------------------------------------------

EN TODOS SAVES SIEMPRE DEVOLVER EL DTO QUE ESTAMOS CREANDO (CORREGIR EN TODOS)
-------------------------------------------

REVISAR TODOS LOS DTOS PARA PONER NOTBLANK
-------------------------------------------

TODO EN INGLÉS (CAMBIAR VARIABLES)
-------------------------------------------

PONER LOS MISMOS ESPACIOS(ESTO SOBRE TODO EN DTOS) QUE ESTÉ TODO BIEN VISUALMENTE
-------------------------------------------

QUITAR LOS COMENTARIOS QUE NO APORTEN
-------------------------------------------

EN LOS UPDATES PONERLOS CON MAPPERS EN VEZ DE SETEAR

UPDATE PLAYER DONE AND REVIEW
UPDATE TEAM DONE AND REVIEW
I DON´T HAVE TO REVIEW UPDATE LEAGUE BECAUSE YOU CAN´T
I don’t have to review updateLeague because you can’t update the list 
of teams that belong to a league. This update is done through 
updating the team.

-------------------------------------------


EN EL CONTROLADOR PONER LOS CÓDIGOS BIEN, USAR BODY Y HTTPSTATUS (REVISAR TODOS)

-------------------------------------------

CAMBIAR ERROR HANDLER POR TRY CATCH 

PONER EN LA DECLARACIÓN DE LOS MÉTODOS CUANDO LANCE UNA EXCEPCIÓN

¿QUE HACE @JOINCOLUMN? BUSCARLO

AL MOSTRAR EQUIPO MOSTRAR TAMBIEN DATOS DE LIGA (ESTO EN EL SIMPLE DTO CUANDO HACEMOS 

GET ALL PLAYERS POR EJEMPLO)

PONER THROW EN LOS MÉTODOS CUANDO SALTEN EXCEPCIONES. MOTIVOS:
PARA JAVADOC LO PONGA
PARA QUIEN USE MI CÓDIGO

CUANDO CREMOS UN OBJETO EN EL MÉTODO SAVE. SI TIENE RELACIONES COMPROBAR QUE ESE OBJETO
ASOCIADO EXISTE YA QUE SINO SALTA UN CONSTRAINT DE LA BASE DE DATOS