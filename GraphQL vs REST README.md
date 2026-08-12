🚀 GraphQL + Apollo in Android

A simple guide to understand how GraphQL works with Apollo Kotlin in an Android application and how it compares with a traditional REST API architecture.

---

🧠 The Big Picture

If you already know how to build Android apps with REST APIs, GraphQL will feel very familiar.

The biggest difference is:

«GraphQL changes how we define and fetch data. The rest of our Android architecture can remain almost the same.»

---

🔵 REST vs 🟣 GraphQL

REST

┌──────────────┐
│   REST API   │
└──────┬───────┘
       ↓
   Retrofit
       ↓
   DTO Model
       ↓
    Mapper
       ↓
 Domain Model
       ↓
  Repository
       ↓
   ViewModel
       ↓
   Compose UI

With REST, we usually create the API response DTOs ourselves.

Example:

data class CountryDto(
    val code: String,
    val name: String
)

---

GraphQL + Apollo

┌─────────────────┐
│  GraphQL Server │
└────────┬────────┘
         ↓
    schema.sdl
         +
  .graphql query
         ↓
      Apollo
         ↓
Generated Kotlin Models
         ↓
       Mapper
         ↓
   Domain Model
         ↓
    Repository
         ↓
     ViewModel
         ↓
     Compose UI

The important difference is:

«Apollo generates the GraphQL response models for us.»

We don't normally create separate DTO classes for every GraphQL response manually.

---

📄 What is "schema.sdl"?

"schema.sdl" describes what the GraphQL server supports.

For example:

type Query {
    continents: [Continent!]!
}

type Continent {
    code: ID!
    name: String!
}

This tells Apollo:

The server has
        ↓
Query
        ↓
continents
        ↓
returns a list of Continent
        ↓
Continent has
    ├── code
    └── name

We normally obtain this schema from the server using GraphQL introspection.

---

📄 What is a ".graphql" file?

A ".graphql" file contains our GraphQL operation/query definition.

Example:

query ContinentFetching {
    continents {
        code
        name
    }
}

Think of it as:

«"This is the data I want from the GraphQL server."»

It is not a Kotlin data class.

---

⚙️ What Does Apollo Do?

Apollo takes:

schema.sdl
     +
continents.graphql
     ↓
   Apollo
     ↓
Generated Kotlin classes

So:

"schema.sdl"

tells Apollo:

«What can the server provide?»

".graphql"

tells Apollo:

«What does our application want?»

Apollo

generates:

«Kotlin classes representing the GraphQL operation and response.»

---

🏗️ Clean Architecture

If we are following Clean Architecture, we keep Apollo-specific classes inside the data layer.

                 DATA LAYER
┌───────────────────────────────────┐
│                                   │
│       Apollo GraphQL               │
│              ↓                    │
│     Generated Apollo Models       │
│              ↓                    │
│           Mapper                  │
│              ↓                    │
└──────────────┬────────────────────┘
               ↓
          DOMAIN LAYER
┌───────────────────────────────────┐
│                                   │
│         Domain Models             │
│              ↓                    │
│          Repository               │
│              ↓                    │
│           UseCase                 │
│                                   │
└──────────────┬────────────────────┘
               ↓
       PRESENTATION LAYER
┌───────────────────────────────────┐
│                                   │
│          ViewModel                │
│              ↓                    │
│         Compose UI                │
│                                   │
└───────────────────────────────────┘

---

🔄 Why Do We Need a Mapper?

Apollo generates its own models.

For example, conceptually:

Apollo Continent

We don't want Apollo-specific types spreading throughout the application.

So we convert:

Apollo Model
      ↓
    Mapper
      ↓
Domain Model

Example domain model:

data class Continent(
    val code: String,
    val name: String
)

The domain layer now doesn't care whether the data came from:

- GraphQL
- REST
- Room
- Firebase
- Mock data

It only knows about:

Continent

---

🧩 Small Learning App

For a very small application with only 1–2 screens, we can simplify the architecture.

GraphQL
   ↓
Apollo
   ↓
Repository
   ↓
ViewModel
   ↓
Compose UI

We can directly use Apollo-generated models in the ViewModel.

This is perfectly reasonable when the goal is:

«Learn GraphQL + Apollo without introducing unnecessary boilerplate.»

---

🏢 Production Application

For a larger production application, we usually want stronger separation:

GraphQL Server
      ↓
Apollo Client
      ↓
Apollo Models
      ↓
    Mapper
      ↓
Domain Models
      ↓
 Repository
      ↓
  UseCase
      ↓
 ViewModel
      ↓
 Compose UI

The main principle is:

«Apollo belongs to the data layer.»

The domain and presentation layers should ideally not know that Apollo is being used.

---

🔥 What Actually Changes When Moving From REST to GraphQL?

Most Android concepts remain the same.

Android Concept| REST| GraphQL
Compose| ✅| ✅
ViewModel| ✅| ✅
Repository| ✅| ✅
UseCase| ✅| ✅
Hilt| ✅| ✅
Coroutines| ✅| ✅
StateFlow| ✅| ✅
Clean Architecture| ✅| ✅
Mapper| ✅| ✅
Domain Models| ✅| ✅
Networking library| Retrofit| Apollo
API definition| REST endpoint| ".graphql" operation
Response models| Usually manual DTOs| Apollo generated models
Schema| Usually API documentation| "schema.sdl"

---

🧠 The 4 Things to Remember

1️⃣ "schema.sdl"

What can the server provide?

---

2️⃣ ".graphql"

What data does my application want?

Example:

query ContinentFetching {
    continents {
        code
        name
    }
}

---

3️⃣ Apollo Generated Models

schema.sdl + .graphql
          ↓
       Apollo
          ↓
Generated Kotlin classes

We don't normally create these GraphQL response DTOs ourselves.

---

4️⃣ Mapper

Apollo Model
     ↓
   Mapper
     ↓
Domain Model

This keeps Apollo-specific implementation inside the data layer.

---

🎯 Final Mental Model

If you remember only one diagram, remember this:

                 GRAPHQL SERVER
                       │
                       │ Introspection
                       ↓
                   schema.sdl
                       │
                       │
             ┌─────────┴─────────┐
             │                   │
             ↓                   ↓
        What server         What app wants
         supports              .graphql
             │                   │
             └─────────┬─────────┘
                       ↓
                    APOLLO
                       ↓
             Generated Kotlin
                  Models
                       ↓
                    Mapper
                       ↓
                Domain Model
                       ↓
                 Repository
                       ↓
                  ViewModel
                       ↓
                 Compose UI

⭐ One-Line Summary

«".graphql" defines the query → "schema.sdl" defines what the server supports → Apollo generates Kotlin models → Mapper converts them to domain models → the rest of the Android architecture works almost the same as REST.»
