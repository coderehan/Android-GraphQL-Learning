# GraphQL Initial Setup with Apollo Kotlin — Android

This document covers the **initial GraphQL + Apollo Kotlin setup** in an Android project.

The goal is to understand how GraphQL is configured, how the GraphQL schema is downloaded using introspection, how `.graphql` queries are created, and how the first query is executed successfully.

---

## 1. Switch Android Studio to Project View

First, switch Android Studio from:

```text
Android
```

to:

```text
Project
```

This allows us to see the actual project directory structure.

---

## 2. Create the GraphQL Directory

Navigate to:

```text
app
└── src
    └── main
```

Create a directory named:

```text
graphql
```

The resulting path is:

```text
app/src/main/graphql/
```

Apollo uses this directory for GraphQL-related files such as:

* `schema.sdl`
* `.graphql` operation files

---

## 3. Configure Apollo in App-Level Gradle

Add the Apollo configuration inside `build.gradle.kts` at the app level:

```kotlin
apollo {
    service("first_time") {
        packageName.set("com.rehan.androidgraphqllearning.graphql")

        introspection {
            endpointUrl = "https://countries.trevorblades.com/"
            schemaFile.set(
                file("src/main/graphql/com/rehan/androidgraphqllearning/schema.sdl")
            )
        }
    }
}
```

### What does this configuration mean?

### `service("first_time")`

Defines an Apollo GraphQL service.

The service name is:

```text
first_time
```

This name is also reflected in Apollo's Gradle tasks, such as:

```text
downloadFirst_timeApolloSchemaFromIntrospection
```

---

### `packageName`

```kotlin
packageName.set("com.rehan.androidgraphqllearning.graphql")
```

Defines the Kotlin package where Apollo-generated classes will belong.

---

### `endpointUrl`

```kotlin
endpointUrl = "https://countries.trevorblades.com/"
```

This is the GraphQL server endpoint.

Our sample app uses the Countries GraphQL API.

---

### `schemaFile`

```kotlin
schemaFile.set(
    file("src/main/graphql/com/rehan/androidgraphqllearning/schema.sdl")
)
```

Defines where Apollo should store the downloaded GraphQL schema.

---

## 4. Create `schema.sdl`

Create:

```text
schema.sdl
```

inside the configured GraphQL directory.

For this project, the resulting structure is:

```text
app/
└── src/
    └── main/
        └── graphql/
            └── com/
                └── rehan/
                    └── androidgraphqllearning/
                        └── schema.sdl
```

Initially, `schema.sdl` can be empty.

We will let Apollo populate it using GraphQL introspection.

---

# 5. Download the GraphQL Schema

Open the Gradle panel in Android Studio.

Navigate to:

```text
Gradle
└── app
    └── Tasks
        └── apollo
            └── downloadFirst_timeApolloSchemaFromIntrospection
```

Double-click:

```text
downloadFirst_timeApolloSchemaFromIntrospection
```

Apollo contacts:

```text
https://countries.trevorblades.com/
```

and performs **GraphQL introspection**.

---

## 6. What is GraphQL Introspection?

GraphQL introspection allows a client to ask the GraphQL server about its own schema.

In simple terms, Apollo asks the server:

> "Tell me what types, queries, fields, arguments, and other capabilities your GraphQL API supports."

The server provides that information.

Apollo then saves the schema locally as:

```text
schema.sdl
```

---

# 7. Understanding `schema.sdl`

The downloaded `schema.sdl` contains the structure of the GraphQL API.

For example:

```graphql
type Query {
    continents(filter: ContinentFilterInput = {}): [Continent!]!
}
```

This tells us that the root `Query` type provides a field called:

```text
continents
```

The schema also defines the `Continent` type:

```graphql
type Continent {
    code: ID!
    countries: [Country!]!
    name: String!
}
```

Therefore, a `Continent` has:

```text
code
countries
name
```

---

## 8. GraphQL Scalar Types

The schema also contains built-in scalar types such as:

```graphql
scalar String
scalar Int
scalar Float
scalar Boolean
scalar ID
```

These represent basic GraphQL values.

| GraphQL   | Rough Kotlin equivalent |
| --------- | ----------------------- |
| `String`  | `String`                |
| `Int`     | `Int`                   |
| `Float`   | `Float` / `Double`      |
| `Boolean` | `Boolean`               |
| `ID`      | `String`                |

---

## 9. Understanding `!`

GraphQL uses `!` to indicate that a value cannot be `null`.

For example:

```graphql
code: ID!
```

means:

```text
code cannot be null
```

Whereas:

```graphql
capital: String
```

means:

```text
capital can be null
```

---

## 10. Understanding Lists and `!`

Consider:

```graphql
languages: [Language!]!
```

There are two `!` symbols here.

```text
[Language!]!
         ↑
         └── list itself cannot be null

[Language!]!
         ↑
         └── individual Language items cannot be null
```

So:

```graphql
[Language!]!
```

means:

> The list cannot be null, and every item inside the list cannot be null.

---

# 11. Create the First GraphQL Operation

Inside:

```text
app/src/main/graphql/
```

create:

```text
continents.graphql
```

The structure can look like:

```text
app/
└── src/
    └── main/
        └── graphql/
            ├── continents.graphql
            │
            └── com/
                └── rehan/
                    └── androidgraphqllearning/
                        └── schema.sdl
```

---

# 12. Write the First GraphQL Query

Inside `continents.graphql`:

```graphql
query ContinentFetching {
    continents {
        code
        name
    }
}
```

---

## 13. Understanding the Query

### `query`

```graphql
query
```

represents a GraphQL **read operation**.

GraphQL operations include:

```text
Query
Mutation
Subscription
```

For now, we are learning `Query`.

---

### `ContinentFetching`

```graphql
query ContinentFetching
```

`ContinentFetching` is the **operation name**.

Operation names are useful for:

* Debugging
* Logging
* Monitoring
* Identifying operations

The operation name is not the API endpoint.

---

### `continents`

```graphql
continents
```

This is a field available under the root `Query` type.

The schema tells us:

```graphql
type Query {
    continents(filter: ContinentFilterInput = {}): [Continent!]!
}
```

---

# 14. Why Do We Need `{ code name }`?

This is invalid:

```graphql
query ContinentFetching {
    continents
}
```

because `continents` returns:

```graphql
[Continent!]!
```

That means it returns a list of `Continent` objects.

GraphQL requires us to specify which fields we want from those objects.

Therefore:

```graphql
query ContinentFetching {
    continents {
        code
        name
    }
}
```

is valid.

The fields:

```text
code
name
```

are called the **selection set**.

---

# 15. GraphQL Selection Set

A selection set tells the server:

> "These are the fields I want."

For example:

```graphql
continents {
    code
    name
}
```

means:

```text
For every continent:
    give me code
    give me name
```

We could also request:

```graphql
continents {
    code
    name
    countries
}
```

if we wanted the `countries` field.

---

# 16. Execute the Query

The GraphQL server returns:

```json
{
  "data": {
    "continents": [
      {
        "code": "AF",
        "name": "Africa"
      },
      {
        "code": "AN",
        "name": "Antarctica"
      },
      {
        "code": "AS",
        "name": "Asia"
      },
      {
        "code": "EU",
        "name": "Europe"
      },
      {
        "code": "NA",
        "name": "North America"
      },
      {
        "code": "OC",
        "name": "Oceania"
      },
      {
        "code": "SA",
        "name": "South America"
      }
    ]
  }
}
```

Notice that the response contains:

```text
code
name
```

because those are the fields we requested.

It does not automatically return every field available on `Continent`.

---

# 17. Core GraphQL Concept

One of the most important ideas in GraphQL is:

> **The client defines the shape of the response.**

We requested:

```graphql
continents {
    code
    name
}
```

Therefore, the server gives us:

```json
{
  "code": "AF",
  "name": "Africa"
}
```

We did not request:

```text
countries
```

so it isn't included in the response.

---

# 18. REST vs GraphQL — Basic Difference

With a typical REST API, we might have:

```text
GET /continents
```

The server defines the response structure.

With GraphQL, the client describes the data it wants:

```graphql
continents {
    code
    name
}
```

Therefore:

```text
REST
Client → endpoint → server decides response

GraphQL
Client → query describing required fields → server returns requested shape
```

---

# 19. Complete Apollo GraphQL Flow

The initial setup can be understood as:

```text
                    GraphQL Server
                          │
                          │ Introspection
                          ↓
                     schema.sdl
                          │
                          │ describes
                          │ API capabilities
                          ↓
                 continents.graphql
                          │
                          │ GraphQL operation
                          ↓
                    Apollo Codegen
                          │
                          ↓
               Generated Kotlin Types
                          │
                          ↓
                    ApolloClient
                          │
                          ↓
                   GraphQL Server
                          │
                          ↓
                      Response
```

---

# 20. Initial Setup Checklist

At this stage, we have completed:

* [x] Switch Android Studio to Project view
* [x] Create `src/main/graphql`
* [x] Configure Apollo Gradle plugin
* [x] Configure Apollo GraphQL service
* [x] Configure GraphQL endpoint
* [x] Create `schema.sdl`
* [x] Download schema using introspection
* [x] Understand what `schema.sdl` represents
* [x] Understand GraphQL scalar types
* [x] Understand nullable vs non-null fields
* [x] Understand GraphQL lists
* [x] Create `continents.graphql`
* [x] Write the first GraphQL query
* [x] Understand operation names
* [x] Understand selection sets
* [x] Execute the first GraphQL query
* [x] Receive a successful GraphQL response

---

# Phase 1 Complete

The **initial GraphQL/Apollo setup** is now complete.

The next phase is to connect this GraphQL operation to the Android application:

```text
GraphQL Query
     ↓
ApolloClient
     ↓
Repository
     ↓
ViewModel
     ↓
StateFlow
     ↓
Jetpack Compose UI
```

The important goal is not just to make the API call work, but to understand **what Apollo generates, how `ApolloClient` works, how the generated query classes are used, and how GraphQL fits into Android Clean Architecture.**

# GraphQL vs REST

A quick comparison of GraphQL (Apollo) against the REST approach (Retrofit) most Android devs are used to.

## Core Differences

| Aspect | REST (Retrofit) | GraphQL (Apollo) |
|---|---|---|
| **What you ask for** | Server decides the response shape — you get everything the endpoint returns | You decide the exact fields you want in the query itself |
| **Over-fetching** | Common — e.g. `/countries` might return 20 fields when you need 3 | Doesn't happen — query only lists the fields you need |
| **Under-fetching** | Common — often need 2-3 calls (e.g. continent, then countries) to assemble one screen | One query can fetch nested/related data in a single round trip |
| **Number of endpoints** | Many endpoints — one per resource (`/continents`, `/countries`, `/country/{id}`) | One endpoint — everything goes through it, the query decides what happens |
| **Versioning** | Often needs `/v1/`, `/v2/` as responses evolve | Usually no versioning — add new fields/types without breaking old queries |
| **Request definition** | URL + query params + method (GET/POST/etc.) | A `.graphql` query file — strongly typed, schema-validated |
| **Response typing (Android)** | You write your own data classes, hope they match the JSON | Apollo **generates** Kotlin classes directly from your query + schema — compile-time safety |
| **Schema/contract** | Usually documented separately (Swagger/OpenAPI), can drift from reality | Schema is enforced by the server itself — you literally can't query a field that doesn't exist |
| **Caching** | HTTP caching (easy, works with URLs out of the box) | Needs its own cache strategy (Apollo has normalized caching, but it's more setup) |
| **Errors** | HTTP status codes (404, 500, etc.) | Almost always `200 OK`, with an `errors` array inside the JSON body |
| **Learning curve** | Simple, widely understood, minimal tooling | Extra concepts: schema, resolvers, query language, codegen step |
| **Best fit** | Simple CRUD apps, small teams, when endpoints map cleanly to resources | Apps with complex/nested data, multiple client screens needing different slices of the same data, mobile (bandwidth matters) |

## Interview Line

> REST gives you a fixed response per endpoint, so you often over-fetch or need multiple calls to build one screen. GraphQL flips that — the client defines the shape of the response in the query itself, so you get exactly the fields you need in one round trip, and with Apollo, that query even generates type-safe Kotlin models at compile time.
