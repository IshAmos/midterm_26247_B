# Entity Relationship Diagram (ERD) Explanation

This document explains the database design for the Smart Tourist Transport System, fulfilling the requirement for a 5+ table schema with clear logic.

## 1. Database Schema Overview
The system consists of 7 primary tables designed to manage transport infrastructure and users.

### PlantUML Source Code
You can copy the code from [erd.puml](file:///c:/Users/Mugisha/Desktop/SMART-TOURIST-TRANSPORT-SYSTEM/erd.puml) or use the snippet below in a PlantUML editor:

```plantuml
@startuml
!theme plain
top to bottom direction
skinparam linetype ortho

enum "ELocation" as elocation_enum {
  Province
  District
  Sector
  Cell
  Village
}

entity "Location" as location {
  * id : BIGINT <<generated>>
  --
  * name : VARCHAR(255)
  * code : VARCHAR(255) <<unique>>
  description : VARCHAR(1000)
  * type : ELocation <<Enum>>
  parent_id : BIGINT <<FK>>
}

entity "User" as user {
  * id : BIGINT <<generated>>
  --
  * email : VARCHAR(255) <<unique>>
  * username : VARCHAR(255)
  * password : VARCHAR(255)
  location_id : BIGINT <<FK>>
}

entity "UserProfile" as user_profile {
  * id : BIGINT <<generated>>
  --
  firstName : VARCHAR(255)
  lastName : VARCHAR(255)
  phoneNumber : VARCHAR(255)
  address : VARCHAR(255)
  * user_id : BIGINT <<FK, unique>>
}

entity "Route" as route {
  * id : BIGINT <<generated>>
  --
  * routeName : VARCHAR(255) <<unique>>
  * origin : VARCHAR(255)
  * destination : VARCHAR(255)
  distanceKm : DOUBLE
  * location_id : BIGINT <<FK>>
}

entity "Vehicle" as vehicle {
  * id : BIGINT <<generated>>
  --
  * plateNumber : VARCHAR(255) <<unique>>
  * type : VARCHAR(255)
}

entity "VehicleDetail" as vehicle_detail {
  * id : BIGINT <<generated>>
  --
  capacity : INT
  manufacturer : VARCHAR(255)
  yearOfManufacture : INT
  color : VARCHAR(255)
  * vehicle_id : BIGINT <<FK, unique>>
}

entity "route_vehicle" as route_vehicle {
  * route_id : BIGINT <<FK>>
  * vehicle_id : BIGINT <<FK>>
}

location ||--o{ location : "parent-child"
location ||--o{ user : "residence"
location ||--o{ route : "hub"
user ||--|| user_profile : "profile"
route ||--|{ route_vehicle : "has"
vehicle ||--|{ route_vehicle : "serves"
vehicle ||--|| vehicle_detail : "details"

location ..> elocation_enum : "uses"

@enduml
```

## 2. Table Descriptions & Logic

### A. Location Table (Self-Join Hierarchy)
- **Logic**: This table stores administrative units (Provinces, Districts, etc.) and tourist sites.
- **Relationship**: It uses a **Self-Join** (`parent_id`) to create a hierarchy. For example, a District row points to a Province row as its parent.
- **Requirement Check**: Supports One-to-Many (Province -> User) and One-to-Many (Location -> Route).

### B. User & UserProfile (One-to-One)
- **Logic**: User details are split into two tables to keep the authentication table (`users`) lean.
- **Relationship**: A **One-to-One** mapping ensures data integrity where each login account has exactly one set of personal details.

### C. Route & Location (One-to-Many)
- **Logic**: Each transport route is physically anchored to a Location (serving as its primary hub or tourist destination).
- **Relationship**: A **One-to-Many** relationship where one Location can host multiple different Routes.

### D. Route & Vehicle (Many-to-Many)
- **Logic**: In a real transport system, one vehicle can serve many routes throughout the day, and one route is serviced by many vehicles to maintain frequency.
- **Relationship**: A **Many-to-Many** mapping via a join table `route_vehicle`. This table stores the IDs of both the route and the vehicle.

### E. Vehicle & VehicleDetail (One-to-One)
- **Logic**: To separate basic vehicle info (plate number) from technical specifications (engine, color, etc.).
- **Relationship**: A **One-to-One** relationship that ensures specific technical specs remain unique to one vehicle.

## 3. Implementation of Key Functionalities

- **existsBy()**: Implemented in repositories to check for duplicates (Email, Code, Plate Number) efficiently.
- **Pagination & Sorting**: Implemented in all Controllers using Spring Data `Pageable` to optimize performance by only loading required chunks of data.
- **JPQL Query**: Advanced query in `UserRepository` to find users by filtering the joined `Location` table by code or name.
