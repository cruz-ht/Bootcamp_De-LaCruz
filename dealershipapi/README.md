# 🚗 Car Dealership API

A RESTful API for a car dealership, built with **Spring Boot** and **MySQL**. It lets users search, add, update and remove vehicles from the dealership's inventory through API endpoints.

---

## 🛠️ Built With

- Java 17
- Spring Boot (Spring Web, Spring Data JPA, Validation)
- MySQL
- Lombok
- Tested with Insomnia

---

## ▶️ How to Run

1. **Create the database:** run `database/car_dealership.sql` in MySQL Workbench. It creates the `car_dealership` database with 12 sample vehicles.
2. **Set your environment variables** in IntelliJ (Run → Edit Configurations → Environment variables):
   ```
   DB_URL=jdbc:mysql://localhost:3306/car_dealership;DB_USERNAME=root;DB_PASSWORD=yourPassword
   ```
3. **Run** `DealershipapiApplication`. The API starts at `http://localhost:8080`.

---

## 📡 Endpoints

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/vehicles` | Get all vehicles (or search with filters) |
| GET | `/api/vehicles/{id}` | Get one vehicle by ID |
| POST | `/api/vehicles` | Add a new vehicle |
| PUT | `/api/vehicles/{id}` | Update a vehicle |
| DELETE | `/api/vehicles/{id}` | Delete a vehicle |

### 🔍 Search Filters

All filters are optional and can be combined using query parameters:

`minPrice` · `maxPrice` · `make` · `model` · `minYear` · `maxYear` · `color` · `minMiles` · `maxMiles` · `type`



### Example POST body

```json
{
  "vin": 11390,
  "year": 2024,
  "make": "Mini",
  "model": "Cooper",
  "vehicleType": "convertible",
  "color": "Pink",
  "odometer": 1250,
  "price": 32995.00
}
```

---

## 📸 Screenshots

### All vehicles in the database
![All vehicles](screenshot/allVehicles.png)

### Adding a vehicle successfully
![Adding a vehicle](screenshot/addVehicle.png)

---

## 💡 Interesting Code: One Search Method for All Filters

```java
for (Vehicle vehicle : vehicleRepository.findAll()) {
    if (minPrice != null && vehicle.getPrice().compareTo(minPrice) < 0) continue;
    if (maxPrice != null && vehicle.getPrice().compareTo(maxPrice) > 0) continue;
    if (make != null && !vehicle.getMake().equalsIgnoreCase(make)) continue;
    // ...the same pattern for model, year, color, mileage and type
    results.add(vehicle);
}
```

**Why it's interesting:** instead of writing ten separate search endpoints, a single GET method handles all ten filters, in any combination. Every filter is optional: if a filter isn't in the URL, it comes in as `null`, and the `!= null` check skips it. A vehicle is only added to the results if it passes every filter the user actually asked for. That means `/api/vehicles` returns everything, while `/api/vehicles?make=Ford&maxPrice=30000` narrows it down, all with the same code.

---

## 🗂️ Project Structure

| Package | Purpose |
|---|---|
| `entities` | `Vehicle`, which maps to the `vehicles` table, with validation rules |
| `repositories` | `VehicleRepository`, which handles database access through Spring Data JPA |
| `services` | `VehiclesService`, which holds the business logic and search filters |
| `controllers` | `VehiclesController`, which defines the API endpoints |