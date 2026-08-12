GraphQL vs REST — Android Architecture and Apollo Flow

Core Understanding

When using GraphQL with Apollo in Android, the overall Android architecture remains very similar to what we already use with REST APIs.

The main difference is how the API request and network models are defined.

---

1. REST API Flow

With a typical REST API, we might have:

REST API
   ↓
Retrofit
   ↓
DTO data classes
   ↓
Mapper
   ↓
Domain models
   ↓
Repository
   ↓
ViewModel
   ↓
Compose UI

For example, we may manually create:

data class CountryDto(
    val code: String,
    val name: String
)

Then map it to our domain model:

data class Country(
    val code: String,
    val name: String
)

---

2. GraphQL + Apollo Flow

With GraphQL, we don't normally create the response DTO classes manually.

Instead, we define the GraphQL operation in a ".graphql" file.

For example:

query ContinentFetching {
    continents {
        code
        name
    }
}

This file is a GraphQL query definition.

It tells Apollo:

«"Execute the "ContinentFetching" query and give me the "code" and "name" of each continent."»

---

3. Apollo Generates Kotlin Classes

Apollo uses:

schema.sdl
     +
continents.graphql
     ↓
Apollo Code Generation
     ↓
Generated Kotlin classes

Therefore, we don't manually create the GraphQL response DTO classes.

Apollo generates the classes based on:

1. The GraphQL schema
2. The GraphQL operation/query

Conceptually:

schema.sdl
    │
    │ defines what the server supports
    │
    ↓
continents.graphql
    │
    │ defines what our app wants
    │
    ↓
Apollo Code Generation
    │
    ↓
Apollo-generated Kotlin models

---

4. What Is the ".graphql" File?

A ".graphql" file is not a Kotlin data class.

It is a GraphQL operation definition.

Example:

query ContinentFetching {
    continents {
        code
        name
    }
}

It defines:

- The operation type: "query"
- The operation name: "ContinentFetching"
- The GraphQL field: "continents"
- The fields we want: "code", "name"

---

5. What Does Apollo Generate?

Apollo reads the schema and GraphQL operation and generates Kotlin classes that represent the operation and its response.

Conceptually:

continents.graphql
       ↓
Apollo
       ↓
ContinentFetchingQuery
       ↓
Generated response/data models

We use these generated classes in the data layer.

---

6. Mapper in Clean Architecture

If we are following Clean Architecture, we don't want Apollo-generated classes to travel into the domain and presentation layers.

Instead:

Apollo-generated model
        ↓
      Mapper
        ↓
Domain model

For example:

data class Continent(
    val code: String,
    val name: String
)

The mapper converts the Apollo-generated model into our own domain model.

Conceptually:

Apollo Continent
      ↓
    Mapper
      ↓
Domain Continent

The ".graphql" file itself is not mapped to the domain model.

The Apollo-generated response model is mapped to the domain model.

---

7. Small Learning App

For a small learning application with only one or two screens, we can keep the architecture simpler.

For example:

GraphQL
   ↓
Apollo
   ↓
Repository
   ↓
ViewModel
   ↓
Compose UI

The ViewModel can work directly with Apollo-generated models.

This is reasonable when the main goal is to learn GraphQL and Apollo rather than demonstrate a complete production architecture.

---

8. Production / Clean Architecture

For a larger production application, we can separate the layers:

                    GraphQL Server
                          ↓
                   Apollo Client
                          ↓
                 Apollo-generated
                      models
                          ↓
                       Mapper
                          ↓
                   Domain models
                          ↓
                    Repository
                          ↓
                     Use Case
                          ↓
                     ViewModel
                          ↓
                    Compose UI

The important boundary is:

«Apollo-specific classes should remain in the data layer.»

The domain and presentation layers should work with application/domain models instead.

---

9. GraphQL-Specific Setup

The GraphQL/Apollo-specific part is mainly:

GraphQL Server
      ↓
Introspection
      ↓
schema.sdl
      ↓
.graphql query files
      ↓
Apollo Code Generation
      ↓
Apollo Client

For example:

schema.sdl
      +
continents.graphql
      ↓
Apollo
      ↓
Generated Kotlin classes

---

10. What Remains the Same as REST?

After the Apollo-specific setup, most of our Android architecture remains familiar.

We can still use:

- Repository
- Use Cases
- ViewModel
- Coroutines
- Flow
- StateFlow
- Hilt
- Clean Architecture
- UI state
- Loading / Success / Error states
- Unit testing
- Jetpack Compose
- Navigation
- Caching

The main difference is the networking layer.

---

11. REST vs GraphQL — Simple Comparison

REST

REST API
   ↓
Retrofit
   ↓
Manually created DTO
   ↓
Mapper
   ↓
Domain model
   ↓
Repository
   ↓
ViewModel
   ↓
UI

GraphQL

GraphQL Schema
      +
.graphql Query
      ↓
Apollo Code Generation
      ↓
Apollo-generated model
      ↓
Mapper
      ↓
Domain model
      ↓
Repository
      ↓
ViewModel
      ↓
UI

---

12. Most Important Mental Model

Remember these four things:

schema.sdl
    ↓
Describes what the GraphQL server supports

.graphql
    ↓
Defines what our application wants

Apollo-generated classes
    ↓
Represent the GraphQL operation and response

Mapper
    ↓
Converts Apollo/data models into domain models

---

Final Mental Model

The easiest way to remember GraphQL with Apollo is:

              GRAPHQL
                 │
        ┌────────┴────────┐
        ↓                 ↓
   schema.sdl        .graphql
        │                 │
        │                 │
        └────────┬────────┘
                 ↓
             Apollo
                 ↓
       Generated Kotlin Models
                 ↓
              Mapper
                 ↓
          Domain Models
                 ↓
            Repository
                 ↓
             ViewModel
                 ↓
           Compose UI

In one sentence:

«The ".graphql" file is a query definition, Apollo generates the Kotlin models from the schema + query, and the rest of the Android architecture can work almost the same way as with REST.»
