# Viva-Voce Theory Questions & Answers

This guide provides answers to the theoretical questions required for the Practical Assessment.

## 1. How does the One-to-Base relationship mapping work in Spring Boot?
The connection is established using `@OneToOne`. One entity (e.g., `UserProfile`) is the "owner" and contains the `@JoinColumn` (foreign key). The other entity (`User`) uses the `mappedBy` attribute to indicate the relationship is bidirectional.

## 2. Explain the logic of a Many-to-Many relationship.
A Many-to-Many relationship (e.g., `Route` ↔ `Vehicle`) cannot be stored in a single table without duplication. It requires a **Join Table** (`route_vehicle`) that contains foreign keys for both entities. In Spring Data JPA, this is mapped using the `@ManyToMany` and `@JoinTable` annotations.

## 3. How does `existsBy()` method function in Spring Data JPA?
`existsBy()` is a query derivation method. Spring Data JPA parses the method name and generates a `SELECT COUNT(*)` query with a `WHERE` clause. It returns `true` if the count is greater than zero, providing an efficient way to check for existing data without loading the entire entity.

## 4. Why use Pagination and Sorting?
- **Pagination**: Improves performance by fetching only a small "page" of records (e.g., 10 at a time). This reduces memory usage on the server and speeds up the response for the client.
- **Sorting**: Allows the database to order results (e.g., by Name or Date) before sending them to the application, ensuring the user sees information in a logical order.

## 5. Explain the logic of retrieving users from a province using JPQL.
JPQL (Java Persistence Query Language) works on entities rather than tables. To find users by province, we use a `JOIN` between the `User` and `Location` entities. The query filters by `location.code` OR `location.name`, allowing the database to do the heavy lifting in a single query instead of manual filtering in Java.

## 6. How are foreign keys handled in a One-to-Many relationship?
In a One-to-Many relationship (e.g., `Location` → `Route`), the "Many" side (`Route`) contains the **Foreign Key** column (`location_id`). This allows multiple Route records to reference the same primary key in the Location table.

## 7. What is the benefit of the `parent_id` self-join in the Location table?
It enables **infinite hierarchy**. A single table can store Provinces, Districts, Sectors, and Cells. Each child record simply points to its parent's ID, allowing the application to traverse the administrative levels of Rwanda easily.
