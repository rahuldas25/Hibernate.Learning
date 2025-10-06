# **Hibernate ORM Tutorials With Spring Data JPA**

# **ORM**

Mapping Data Objects to database tables  like add, fetch, access etc.

# **Why ORM use?**

1. Eliminate Boilerplate Code of JDBC.
2. Automatic transaction Managment.
3. Probability across different database.
4. Reduce SQL dependency with HQL (Hibernate Query Language).

# **JDBC vs JPA vs Hibernate**

1. JDBC - Direct Database interaction Using SQL (mySQL, PostgresSQL, Oracle, MS SQL).
2. JPA(Java Persistance API) - API Specification for ORM Used by Hibernate etc. JPA (Java Persistence API) is a specification, not a framework, Hibernate is one of its implementations. It Just like a rules book.
3. Hibernate - Popular JPA implementation with Advance features. Hibernate is an Object-Relational Mapping (ORM) tool that maps your Java class to a database table automatically — no need for manual SQL.

# **Hibernate Architecture And Workflow**


                                                               ┌──────────────────────────────┐
                                                               │        Application Layer     │
                                                               │  (Your Java Code + Entity)   │
                                                               └──────────────┬───────────────┘
                                                                              │
                                                                              ▼
                                                               ┌──────────────────────────────┐
                                                               │      Hibernate Framework     │
                                                               │ ┌──────────────────────────┐ │
                                                               │ │  SessionFactory          │ │
                                                               │ │  Session (1 per request) │ │
                                                               │ │  Transaction Manager     │ │
                                                               │ │  Query/Criteria API      │ │
                                                               │ └──────────────────────────┘ │
                                                               └──────────────┬───────────────┘
                                                                              │
                                                                              ▼
                                                               ┌──────────────────────────────┐
                                                               │       JDBC & Database        │
                                                               │ (Driver, Connection, Tables) │
                                                               └──────────────────────────────┘


# **Hibernate LifeCycle and Workflow**


| Step | Process              | Description                                                              |
| ---- | -------------------- | ------------------------------------------------------------------------ |
| 1️⃣  | Load Configuration   | Hibernate reads `hibernate.cfg.xml` for DB settings and entity mappings. |
| 2️⃣  | Build SessionFactory | Hibernate builds metadata and connection pool.                           |
| 3️⃣  | Open Session         | A session connects Hibernate to the database.                            |
| 4️⃣  | Begin Transaction    | Starts a DB transaction (ensures atomicity).                             |
| 5️⃣  | Create Object        | You create a Java object (Transient state).                              |
| 6️⃣  | Save Object          | Hibernate converts object → SQL INSERT automatically.                    |
| 7️⃣  | Commit Transaction   | SQL executes, changes are saved in DB.                                   |
| 8️⃣  | Close Session        | Connection is released, object becomes Detached.                         |



# **Let's Connect the Hibernate Step By Step**

1. Connect the Hibernate dependency using Maven in pom.xml
  <!-- https://mvnrepository.com/artifact/org.hibernate/hibernate-core -->
    <dependency>
        <groupId>org.hibernate</groupId>
        <artifactId>hibernate-core</artifactId>
        <version>7.1.2.Final</version>
        <type>pom</type>
    </dependency>

2. 
