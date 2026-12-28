# EasyShop E-Commerce API

A Spring Boot REST API for **EasyShop**, an online store. The API lets shoppers browse and filter products by category, and lets logged-in users view and update their own profiles. Admins can add, update and delete categories and products.

This was built as Capstone 3 for my bootcamp. I was given a starter project and my job was to build the missing features and find and fix the bugs in the existing code.

---

## Tech Stack

- **Java 17**
- **Spring Boot**: Spring Web, Spring Data JPA, Spring Security with JWT
- **MySQL**: the store's database
- **Maven**: build and dependencies
- **JUnit 5** with an **H2** in-memory database for unit tests
- **Insomnia**: API testing
- **IntelliJ IDEA**

---

## What I Built

### Phase 1: Categories

I built `CategoryService` and `CategoriesController` so the store can manage product categories.

| Method | Endpoint | Who can use it | What it does |
|---|---|---|---|
| GET | `/categories` | Anyone | Get all categories |
| GET | `/categories/{id}` | Anyone | Get one category (404 if it doesn't exist) |
| GET | `/categories/{id}/products` | Anyone | Get all products in a category |
| POST | `/categories` | Admin | Add a category (returns 201 Created) |
| PUT | `/categories/{id}` | Admin | Update a category |
| DELETE | `/categories/{id}` | Admin | Delete a category (returns 204 No Content) |

Users who are not logged in get **401 Unauthorized**, and logged-in users who are not admins get **403 Forbidden** on the admin endpoints.

### Phase 2: Bug Fixes

I found two bugs in `ProductService`. For each one, I wrote a unit test that **failed** to prove the bug existed, fixed the code, and then ran the test again to prove the fix worked.

#### Bug 1: Search only returned featured products

Searching products with no filters should return every product, but it was only returning products marked as "featured." The `search` method had an extra filter that kept only featured products, and nothing in the request could turn it off.

```java
.filter(Product::isFeatured)   // removed this line
```

**Before the fix:** the test expected all 12 products but only got 5.

![Bug 1 failing test](screenshots/bug1-search-test.png)

#### Bug 2: Updating a product's stock didn't save

Updating a product returned 200 OK, but the new stock amount never changed. The `update` method copied every field onto the existing product except `stock`.

```java
existing.setStock(product.getStock());   // added this line
```

**Before the fix:** the test expected the stock to be 100 but it was still 50.

![Bug 2 failing test](screenshots/bug2-stock-test.png)

After both fixes, both unit tests pass.

### Phase 4: User Profile (Bonus)

I built a `ProfileController` and added `getByUserId` and `update` methods to `ProfileService`. Logged-in users can view and update their own profile.

| Method | Endpoint | Who can use it | What it does |
|---|---|---|---|
| GET | `/profile` | Logged-in users | Get your own profile |
| PUT | `/profile` | Logged-in users | Update your own profile |

There is no id in the URL. The API figures out who is asking from their login token, so a user can only ever see and change **their own** profile.

---

## Interesting Code

This is the GET endpoint from `ProfileController`. Spring Security gives the method a `Principal`, which represents whoever is logged in. From there, the method goes from username → user → user id → profile:

```java
@GetMapping
@PreAuthorize("isAuthenticated()")
public Profile getProfile(Principal principal) {
    var userName = principal.getName();
    var userDb = userService.getByUserName(userName);
    var userId = userDb.getId();

    var usersProfile = profileService.getByUserId(userId);
    if (usersProfile == null) {
        throw new ResponseStatusException(HttpStatus.NOT_FOUND);
    }
    return usersProfile;
}
```

I like this because the user's id comes from their token, not from anything they type. Even if someone sent a different user id in the request body, the update method never copies it, so they can't edit another person's profile.

---

## Testing

**Unit tests (JUnit 5):** `ProductServiceTest` runs against a temporary H2 database loaded from `test-insert-data.sql`, so it never touches the real data.
- `search_withNoFilters_shouldReturnAllProducts`
- `update_withNewStock_shouldSaveStock`

**Insomnia:** I ran the provided Insomnia collection against the running API.
- Phase 1: all 16 requests passed
- Phase 2: 26 / 26 checks passed
- Phase 4: 20 / 20 checks passed

---

## How to Run It

1. Run `create_database_easyshop.sql` in MySQL Workbench to create the `easyshop` database.
2. Open the project in IntelliJ.
3. In the run configuration, set these environment variables for your own MySQL setup:
    - `DB_NAME` (defaults to `easyshop`)
    - `DB_USERNAME` 
    - `DB_PASSWORD`
4. Run `ECommerceApplication`. The API starts at `http://localhost:8080`.

---

## Author

**Cruz, Jessica**, bootcamp student