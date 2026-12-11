# Bakery Pre-Order Management System

Individual mini-project, PCC-CS593 Object Oriented Programming and Java Lab.
Student: Banashree Roy, Roll No. 12130824030

A Java Swing application where customers pre-order cakes, pastries and bread for a future
pickup date, and bakery staff confirm orders, prepare them and track sales.

## Requirements
- JDK 8 or newer (check with `java -version`)

## Run the ready-made jar
- Windows: double-click `run.bat`, or in a terminal inside this folder: `java -jar BakeryPreOrder.jar`

## Build from source
```
mkdir out
javac -d out src\bakery\model\*.java src\bakery\storage\*.java src\bakery\service\*.java src\bakery\ui\*.java
java -cp out bakery.ui.BakeryApp
```
In VS Code: open this folder and run `src/bakery/ui/BakeryApp.java`.

## Using the app
Start the program and log in first.
- **New Customer** tab: register with name, 10-digit mobile number (starts with 6-9) and a password
  of at least 4 characters. **Customer Login** tab: log in with the mobile number and password.
- **Menu & Order**: pick a pickup date, select an item, set the quantity, Add to cart,
  optionally type a cake message, then Place pre-order. A bill appears.
- **My Orders**: your orders, view the bill or cancel an order.
- **Staff Login** tab: username `admin`, password `bake123`. Staff can confirm an order (50% advance),
  mark it READY then COLLECTED, see the bake list for a date, add or edit menu items and see the sales summary.
- **Log out** (top right) returns to the login page.

## Business rules
- Cakes need 2 days notice, other items 1 day.
- Each item has a daily limit; orders above it are refused.
- Cancel only before the pickup day. The advance is refunded only if cancelled 2 or more days early.
- GST is 5%.

## Data storage
Data is saved automatically in `bakery.dat` (Java serialization), created next to the jar on first run.
Delete the file to reset all data (customer accounts too).

## Packages
- `bakery.model` : Product (abstract), Cake, Pastry, Bread, BoxedItem, Customer (password stored as SHA-256 hash), Order, OrderItem, OrderStatus, Payable, BakeryException
- `bakery.storage` : Storage (interface), FileStorage, DataStore
- `bakery.service` : BakeryService (all rules)
- `bakery.ui` : BakeryApp, LoginFrame, MainFrame, CustomerPanel, MyOrdersPanel, StaffPanel, Theme, Icons, Refreshable, UiUtil
