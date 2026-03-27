# 🚀 Mobile Automation Framework (Appium)

## 🌟 Overview

A robust, scalable, and production-ready Mobile Automation Testing Framework built using modern automation best practices.

This framework demonstrates how to design maintainable, reusable, and stable mobile UI tests using a layered architecture similar to real-world enterprise frameworks.

It supports both Native and Hybrid (WebView) testing with a strong focus on stability, reusability, and clean code design.

---

## 🛠️ Tech Stack

* ☕ Java
* 📱 Appium
* 🤖 UiAutomator2
* 🌐 Selenium WebDriver
* 🧪 TestNG
* 📦 Maven
* 📊 Allure Reports

---

## 🧱 Architecture Design

The framework follows a clean layered design to ensure scalability and maintainability.

### 🔹 Test Base

Handles test lifecycle and driver initialization.

Responsibilities:
- Driver setup (Android Emulator / Real Device)
- Capabilities configuration
- Test initialization & teardown
- Page object initialization

---

### 🔹 Framework Layer (Utils)

Contains reusable low-level actions.

Responsibilities:
- Touch actions (Swipe / Drag & Drop / Draw)
- Scroll handling
- Wait strategies
- Common reusable utilities

---

### 🔹 Page Layer (POM)

Implements Page Object Model.

Each page contains:
- Locators
- Actions
- Validations

Pages included:
- Login Page
- Products Page
- Cart Page
- Checkout Pages
- Drawing Page
- WebView Pages

---

### 🔹 Test Layer

Contains TestNG test classes.

Responsibilities:
- Writing test scenarios
- Assertions
- Using page methods only (no direct Appium calls)

---

## 📁 Project Structure

```text
src
├── main
│   ├── java
│   │   ├── nativePages
│   │   │   ├── basePage.java
│   │   │   ├── cartPage.java
│   │   │   ├── checkoutInformationPage.java
│   │   │   ├── checkoutOverViewPage.java
│   │   │   ├── drawingPage.java
│   │   │   ├── loginPage.java
│   │   │   ├── productsPage.java
│   │   │   └── webviewPage.java
│   │   │
│   │   ├── utils
│   │   │   ├── common
│   │   │   │   └── commonActions.java
│   │   │   ├── mobile
│   │   │   │   └── mobileActions.java
│   │   │   └── web
│   │   │       └── webActions.java
│   │   │
│   │   └── webViewPages
│   │       ├── basePage.java
│   │       ├── cartPage.java
│   │       ├── checkoutInformationPage.java
│   │       ├── checkoutOverViewPage.java
│   │       ├── loginPage.java
│   │       └── productsPage.java
│   │
│   └── resources
│
├── test
│   └── java
│       ├── base
│       │   ├── BaseTest.java
│       │   └── WebViewBaseTest.java
│       │
│       └── tests
│           ├── nativeTests
│           │   ├── AuthenticationTests.java
│           │   ├── CartTests.java
│           │   ├── CheckoutTests.java
│           │   ├── DrawingTests.java
│           │   └── ProductFeaturesTests.java
│           │
│           └── webTests
│               ├── AuthenticationTests.java
│               ├── CartTests.java
│               ├── CheckoutTests.java
│               └── ProductFeaturesTests.java
│
├── .gitignore
├── pom.xml
├── README.md
└── testng.xml
```

---

## ✨ Key Features

✔ Clean layered architecture  
✔ Page Object Model (POM)  
✔ Native + Hybrid testing  
✔ Reusable touch actions (Swipe / Drag / Draw)  
✔ Scroll handling  
✔ Stable locator strategy  
✔ TestNG execution  
✔ Allure reporting

---

## ▶️ How to Run

Run tests using TestNG:

testng.xml

---

## 📊 Allure Reporting

After running tests, generate the report using:

allure serve allure-results

---

## 🎯 Design Decisions

- Separation between Native and WebView pages
- Utility layer for reusable actions
- Clean Page Object Model implementation
- Tests focus on behavior, not implementation
- Reusable gestures for mobile interactions

---

## ⭐ Final Note

This project represents a real-world mobile automation framework design with a strong focus on scalability, maintainability, and clean architecture principles