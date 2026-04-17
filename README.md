# Aplicació de Gestió de Visites Mèdiques

Aplicació web desenvolupada amb Spring Boot per gestionar visites mèdiques amb operacions CRUD completes.

## Característiques

- **CRUD complet**: Crear, Llegir, Actualitzar i Eliminar visites mèdiques
- **Arquitectura MVC**: Separació clara entre Model, Vista i Controlador
- **Base de dades flexible**: Compatible amb H2, MySQL i PostgreSQL
- **Validacions**: Validacions de dades al servidor
- **Interfície web**: Interfície Bootstrap responsiva amb Thymeleaf

## Requisits

- Java 17 o superior
- Maven 3.6+
- (Opcional) MySQL o PostgreSQL si no vols usar H2

## Estructura del Projecte

```
visites-mediques/
├── src/
│   └── main/
│       ├── java/cat/exemple/visitesmediques/
│       │   ├── VisitesMediquesApplication.java     # Classe principal
│       │   ├── model/
│       │   │   └── VisitaMedica.java               # Entitat JPA
│       │   ├── repository/
│       │   │   └── VisitaMedicaRepository.java     # Capa d'accés a dades
│       │   ├── service/
│       │   │   ├── VisitaMedicaService.java        # Interfície del servei
│       │   │   └── VisitaMedicaServiceImpl.java    # Implementació del servei
│       │   └── controller/
│       │       └── VisitaMedicaController.java     # Controlador MVC
│       └── resources/
│           ├── application.properties               # Configuració
│           └── templates/visites/                   # Vistes Thymeleaf
│               ├── llista.html
│               ├── formulari.html
│               └── detall.html
└── pom.xml
```

## Configuració de la Base de Dades

### H2 (Per defecte)
L'aplicació usa H2 per defecte. No cal configurar res addicional.
- Console H2: http://localhost:8080/h2-console
- URL JDBC: `jdbc:h2:mem:visitesdb`
- Usuari: `sa`
- Contrasenya: (buida)

### MySQL
1. Crea una base de dades anomenada `visitesmediques`
2. Edita `application.properties` i descomenta les línies de MySQL
3. Actualitza l'usuari i contrasenya si cal

### PostgreSQL
1. Crea una base de dades anomenada `visitesmediques`
2. Edita `application.properties` i descomenta les línies de PostgreSQL
3. Actualitza l'usuari i contrasenya si cal

## Executar l'Aplicació

### Amb Maven
```bash
mvn spring-boot:run
```

### Compilar i executar el JAR
```bash
mvn clean package
java -jar target/visites-mediques-1.0.0.jar
```

## Accedir a l'Aplicació

Un cop iniciada l'aplicació, obre el navegador a:
- **URL principal**: http://localhost:8080/visites

## Funcionalitats

### 1. Llistar Visites
- Mostra totes les visites en format taula
- Visualitza: ID, Pacient, Metge, Data i Diagnòstic (abreujat)
- Accions disponibles: Veure, Editar, Eliminar

### 2. Crear Nova Visita
- Formulari amb tots els camps obligatoris
- Validació al servidor i client
- Límits de caràcters: Pacient i Metge (40), Diagnòstic (250)

### 3. Veure Detall
- Visualitza tots els detalls d'una visita específica
- Opcions per editar o eliminar

### 4. Editar Visita
- Formulari preomplit amb les dades actuals
- Mateixa validació que la creació

### 5. Eliminar Visita
- Confirmació abans d'eliminar
- Missatge de confirmació després de l'eliminació

## Especificacions de la Base de Dades

- **Taula**: `VisitesMediques`
- **Columnes**:
  - `Id_Visita` (BIGINT, PK, AUTO_INCREMENT)
  - `Nom_Pacient` (VARCHAR(40), NOT NULL)
  - `Nom_Metge` (VARCHAR(40), NOT NULL)
  - `Data` (DATE, NOT NULL)
  - `Diagnostic` (VARCHAR(250), NOT NULL)

## Tecnologies Utilitzades

- **Spring Boot 3.2.4**
- **Spring Data JPA**
- **Thymeleaf**
- **Bootstrap 5.3**
- **H2 Database** (per defecte)
- **Maven**

## Patró MVC

- **Model**: `VisitaMedica` - Representa l'entitat de negoci
- **Vista**: Templates Thymeleaf (llista.html, formulari.html, detall.html)
- **Controlador**: `VisitaMedicaController` - Gestiona les peticions HTTP

## Autor

Desenvolupat com a activitat acadèmica per a la gestió de visites mèdiques.
