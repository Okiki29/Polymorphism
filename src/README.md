# OOP Polymorphism Lab

## Project information

This project was made for the Object-Oriented Programming lab about polymorphism in Java. It has a product catalogue with books, software, and electronics.

## How to run

Open the project in IntelliJ IDEA as a Maven project. Run the `Main` class.

## Reflection questions

### 1. What is the difference between the reference type and the object type in `Product p = new Book(...)`?

`Product` is the reference type. It controls which methods I can call using the variable `p`. `Book` is the object type because that is the actual object created with `new`. The object type decides which overridden method runs.

### 2. Why does `p.getAuthor()` fail to compile when `p` refers to a Book?

It fails because `getAuthor()` is only declared in the `Book` class. The variable `p` has type `Product`, and `Product` does not have a `getAuthor()` method. Java checks the reference type when deciding which methods can be called.

### 3. Why does `product.calculatePrice()` return different results for different products in the same loop?

The different product classes override `calculatePrice()`. Java checks the actual object type at runtime and runs that class's version of the method. A book gets a 10% discount, software gets a 20% discount, electronics gets a 5% discount, and a regular product has no discount.

### 4. What is the purpose of `@Override`?

`@Override` shows that I intend to replace a method from the parent class. It also helps catch mistakes. If I spell the method name or parameters incorrectly, the compiler reports that it is not actually overriding a method.

### 5. Why did `ProductService` not need to change when Electronics was introduced?

`ProductService` stores and processes objects using the `Product` type. `Electronics` extends `Product`, so it can be added to the service. When the service calls `calculatePrice()` or prints the product, Java uses the methods from the actual object.

## Debugger observation

The variable `item` is declared as `Product`. When it refers to a `Book`, its runtime object type is `Book`. After it is assigned a `Software`, the reference type is still `Product`, but the runtime object type changes to `Software`. The correct `toString()` method runs for each object.

## Price prediction and output

The additional Wireless Mouse costs 50.00 before discount. Electronics get a 5% discount:

`50.00 * 0.95 = 47.50`

The expected total with all five products is 257.00.

```text
Java Programming | Base price: 45.0 | Author: John Smith
Final price: 40.50
Video Editor | Base price: 80.0 | Licence: Annual
Final price: 64.00
Notebook | Base price: 10.0
Final price: 10.00
Headphones | Base price: 100.0 | Warranty: 24 months
Final price: 95.00
Wireless Mouse | Base price: 50.0 | Warranty: 12 months
Final price: 47.50
Total: 257.00