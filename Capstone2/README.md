# ୨୧ SugarPlum Ice Cream Parlour

*A little scoop of sweetness.*

SugarPlum is a Java console point-of-sale app for a custom ice cream shop. Customers build their own scoop step by step, add a drink or a side, review their order, and get a receipt saved to the shop's system.

---

## ✨ Features

- **Build your own scoop** in 8 steps: flavor, size, waffle bowl, mix-ins, bakery toppings, toppings, sweet drizzles and accompaniments
- **Extras on any topping**, with prices shown only for premium ones
- **Water and Mini Soft Pretzel Bites** as add-ons
- **"Go back" on every step**, so no one gets stuck in a menu
- **Typo-proof input**: invalid choices just ask again
- **Remove a single item** at checkout instead of canceling everything
- **December Combo**: scoop + water + pretzel bites = **$1.00 off**
- **Saved receipts**, one file per order, named by date and time
- **Themed screens** with soft pink and gold colors, plus a little scooping animation at checkout

---

## 🍨 Menu

| Item | Small | Medium | Large |
|---|---|---|---|
| Ice cream | $3.50 | $5.50 | $7.50 |
| Mix-ins | $0.75 | $1.00 | $1.25 |
| ↳ extra | $0.35 | $0.50 | $0.65 |
| Bakery toppings | $1.00 | $1.25 | $1.50 |
| ↳ extra | $0.50 | $0.65 | $0.75 |
| Water | $2.00 | $2.50 | $3.00 |

- **Chocolate-dipped waffle bowl:** $1.00
- **Mini Soft Pretzel Bites:** $2.50
- **Regular toppings, sauces and accompaniments:** included

**Flavors:** Vanilla Bean · Chocolate Fudge · Strawberry Swirl · Cinnamon Roll Swirl

---

## ▶️ How to Run

1. Open the project in IntelliJ IDEA (Java 17+).
2. Run `Main.java`.
3. Choose **1 ୨୧ New Order** and start building!

Receipts are saved to the `receipts/` folder, for example `receipts/20261204-143015.txt`. The folder is created automatically.

---

## 🧁 How It's Built

![Class diagram](C2 UML Final Iteration(phase 1).svg)

| Class | Job |
|---|---|
| `Main` | Starts the app |
| `UserInterface` | All screens: home, order, add items, checkout |
| `Order` | The customer's tray: holds items, totals, combo discount and receipt text |
| `OrderItem` *(interface)* | The promise every item keeps: a price and a description |
| `IceCream`, `Drink`, `Side` | The items a customer can order |
| `IceCreamBuilder` | Collects scoop choices one step at a time, then builds the `IceCream` |
| `Topping` | One chosen topping, and whether it's an extra |
| `ToppingOptions` *(enum)* | Topping categories with their prices, like a price board |
| `Size` *(enum)* | Small, Medium, Large |
| `ReceiptManager` | Saves each order as its own receipt file |

### OOP highlights

- **Interface:** `OrderItem` lets one order hold ice creams, drinks and sides in a single list, and total them without knowing which is which.
- **Encapsulation:** each class owns its own data. The tray is private to `Order` and only changes through `addItem` and `removeItem`.
- **Enums with data:** each topping category stores its own prices, so adding a new category is one line.
- **Builder:** `IceCreamBuilder` keeps the step-by-step logic out of the screens and the `IceCream` class.

---

## 🌱 Easy to Grow

- **New topping:** add its name to that step's list.
- **New topping category:** add one line to `ToppingOptions`.
- **New item** (like a milkshake): create one class that implements `OrderItem`. Orders, checkout and receipts work with it automatically.