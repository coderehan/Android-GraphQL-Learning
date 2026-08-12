# 🚀 GraphQL + Apollo in Android

> A simple guide to understanding how GraphQL works with Apollo Kotlin in an Android app — and how it compares to the REST architecture you already know.

---

## 🧠 The Big Picture

If you already know how to build Android apps with REST APIs, GraphQL will feel very familiar.

> **GraphQL changes how we define and fetch data. The rest of our Android architecture stays almost the same.**

---

## 🔵 REST vs 🟣 GraphQL

<table>
<tr>
<td valign="top" width="50%">

### 🔵 REST

```
REST API
   │
   ▼
Retrofit
   │
   ▼
DTO Model
   │
   ▼
Mapper
   │
   ▼
Domain Model
   │
   ▼
Repository
   │
   ▼
ViewModel
   │
   ▼
Compose UI
```

With REST, **we create the DTOs ourselves**:

```kotlin
data class CountryDto(
    val code: String,
    val name: String
)
```

</td>
<td valign="top" width="50%">

### 🟣 GraphQL + Apollo

```
GraphQL Server
   │
   ▼
schema.sdl + .graphql query
   │
   ▼
Apollo
   │
   ▼
Generated Kotlin Models
   │
   ▼
Mapper
   │
   ▼
Domain Model
   │
   ▼
Repository
   │
   ▼
ViewModel
   │
   ▼
Compose UI
```

With GraphQL, **Apollo generates the response models for us** — no manual DTOs.

</td>
</tr>
</table>

---

## 📄 What is `schema.sdl`?

`schema.sdl` describes **what the GraphQL server supports**.

```graphql
type Query {
    continents: [Continent!]!
}

type Continent {
    code: ID!
    name: String!
}
```

This tells Apollo:

```
The server has
      │
      ▼
   Query
      │
      ▼
 continents
      │
      ▼
returns a list of Continent
      │
      ▼
Continent has → code, name
```

📌 We normally get this file from the server via **GraphQL introspection**.

---

## 📄 What is a `.graphql` file?

A `.graphql` file contains **our own query definition** — what data *we* want.

```graphql
query ContinentFetching {
    continents {
        code
        name
    }
}
```

> Think of it as: *"This is the data I want from the server."*

⚠️ It is **not** a Kotlin data class.

---

## ⚙️ What Does Apollo Actually Do?

```
   schema.sdl              continents.graphql
"what server offers"      "what app wants"
        │                         │
        └────────────┬────────────┘
                      ▼
                   Apollo
                      ▼
        Generated Kotlin classes
```

| File | Answers |
|---|---|
| `schema.sdl` | *What can the server provide?* |
| `.graphql` | *What does our app want?* |
| Apollo (codegen) | Generates **type-safe Kotlin classes** for the query + response |

---

## 🏗️ Clean Architecture Placement

Apollo-specific code stays **inside the data layer only** — domain and presentation never know it exists.

```
┌─────────────────────── DATA LAYER ───────────────────────┐
│                                                            │
│   Apollo GraphQL  →  Generated Apollo Models  →  Mapper   │
│                                                            │
└──────────────────────────────┬─────────────────────────────┘
                                ▼
┌────────────────────── DOMAIN LAYER ───────────────────────┐
│                                                            │
│         Domain Models  →  Repository  →  UseCase           │
│                                                            │
└──────────────────────────────┬─────────────────────────────┘
                                ▼
┌───────────────────── PRESENTATION LAYER ──────────────────┐
│                                                            │
│              ViewModel  →  Compose UI                      │
│                                                            │
└────────────────────────────────────────────────────────────┘
```

---

## 🔄 Why Do We Need a Mapper?

Apollo generates its **own** models — we don't want that type spreading through the whole app.

```
Apollo Model  →  Mapper  →  Domain Model
```

```kotlin
data class Continent(
    val code: String,
    val name: String
)
```

✅ With this in place, the domain layer doesn't care whether data came from:

`GraphQL`  •  `REST`  •  `Room`  •  `Firebase`  •  `Mock data`

It only knows about `Continent`.

---

## 🧩 Small Learning App — Simplified Flow

For a tiny 1–2 screen app, it's fine to skip the mapper and use Apollo's generated model directly in the ViewModel:

```
GraphQL → Apollo → Repository → ViewModel → Compose UI
```

> ✅ Perfectly reasonable when the goal is: **"Learn GraphQL + Apollo without extra boilerplate."**

---

## 🏢 Production App — Full Flow

A real production app wants stronger separation:

```
GraphQL Server → Apollo Client → Apollo Models → Mapper
     → Domain Models → Repository → UseCase → ViewModel → Compose UI
```

> 📌 **Principle:** Apollo belongs to the data layer. Domain and presentation should never know Apollo exists.

---

## 🔥 What Actually Changes: REST → GraphQL?

Most Android concepts **stay exactly the same**.

| Android Concept | REST | GraphQL |
|---|:---:|:---:|
| Compose | ✅ | ✅ |
| ViewModel | ✅ | ✅ |
| Repository | ✅ | ✅ |
| UseCase | ✅ | ✅ |
| Hilt | ✅ | ✅ |
| Coroutines | ✅ | ✅ |
| StateFlow | ✅ | ✅ |
| Clean Architecture | ✅ | ✅ |
| Mapper | ✅ | ✅ |
| Domain Models | ✅ | ✅ |
| **Networking library** | Retrofit | Apollo |
| **API definition** | REST endpoint | `.graphql` operation |
| **Response models** | Manual DTOs | Apollo-generated models |
| **Schema** | API docs (Swagger etc.) | `schema.sdl` |

---

## 🧠 The 4 Things to Remember

**1️⃣ `schema.sdl`**
→ *What can the server provide?*

**2️⃣ `.graphql`**
→ *What data does my app want?*
```graphql
query ContinentFetching {
    continents { code name }
}
```

**3️⃣ Apollo Generated Models**
```
schema.sdl + .graphql → Apollo → Generated Kotlin classes
```
We never hand-write these response DTOs ourselves.

**4️⃣ Mapper**
```
Apollo Model → Mapper → Domain Model
```
Keeps Apollo confined to the data layer.

---

## 🎯 Final Mental Model

```
                    GRAPHQL SERVER
                          │
                          │ Introspection
                          ▼
                     schema.sdl
                          │
              ┌───────────┴───────────┐
              ▼                       ▼
      What server supports     What app wants
                              (.graphql)
              └───────────┬───────────┘
                          ▼
                       APOLLO
                          ▼
              Generated Kotlin Models
                          ▼
                       Mapper
                          ▼
                    Domain Model
                          ▼
                     Repository
                          ▼
                     ViewModel
                          ▼
                    Compose UI
```

---

### ⭐ One-Line Summary

> **`.graphql`** defines the query → **`schema.sdl`** defines what the server supports → **Apollo** generates Kotlin models → **Mapper** converts them to domain models → the rest of the Android architecture works almost the same as REST.
> 
