# ✈️ Selenium Automation Framework – PHPTravels Website

This repository contains an end-to-end **Selenium automation framework** built for testing the [PHPTravels demo site](https://phptravels.com/demo/). The automation covers major user flows such as:

- Hotel search & booking
- Flight booking
- Login & registration
- Contact form
- Payment page validations

The framework is designed using **Java + TestNG** with a modular and maintainable **Page Object Model (POM)** architecture. It supports both **local execution** and scalable integration with **CI tools** like Jenkins or GitHub Actions.

---

## 🚀 Key Features

- ✅ Automated key scenarios on PHPTravels
- 🧱 Page Object Model for reusability and clarity
- 🔄 Data-driven testing using Excel/CSV (Apache POI)
- 🔍 Validates forms, filters, dropdowns, dynamic tables
- 🌐 Supports Chrome & Firefox via WebDriverManager
- 📷 Screenshot capture on failure
- 🧪 TestNG for structured test suites & reports
- 💡 Easy to extend with additional test cases

---

## 🧪 Test Coverage Highlights

| Module          | Actions Automated                                     |
|------------------|--------------------------------------------------------|
| Home Page        | Navigation, title & UI checks                         |
| Login            | Valid/invalid credentials, error validation           |
| Hotel Search     | Destination search, date picker, filters              |
| Flight Booking   | Source/destination selection, flight result checks    |
| Registration     | New user creation, form validation                    |
| Contact Form     | Message submission, validation errors                 |
| Booking Flow     | Selection → Checkout → Payment → Confirmation         |

---

## 🛠 Tech Stack

- **Language**: Java  
- **Automation**: Selenium WebDriver  
- **Test Framework**: TestNG  
- **Design Pattern**: Page Object Model  
- **Data Handling**: Apache POI (Excel), JSON (if used)  
- **Reporting**: TestNG default reports (can integrate Extent or Allure)  
- **Build Tool**: Maven  
- **Browser Support**: Chrome, Firefox  
- **Dependency Management**: WebDriverManager  

---

## 🗂 Folder Structure

```
PHPtravelsAutomation/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   ├── pages/             # Page classes
│   │   │   ├── utils/             # Utility classes (waits, screenshots, data)
│   │   │   └── base/              # Base classes (BaseTest, WebDriver setup)
│   ├── test/
│   │   └── java/
│   │       └── tests/            # Test classes per module
├── resources/
│   ├── config.properties         # Environment configs
│   └── testdata/                 # Excel/CSV files
├── pom.xml
└── README.md
```

---

## ▶️ How to Run

### 1. Clone the Repo

```bash
git clone https://github.com/your-username/phptravels-selenium-framework.git
cd phptravels-selenium-framework
```

### 2. Update Config

Edit `resources/config.properties` to set:

```properties
browser=chrome
baseUrl=https://phptravels.net/
```

### 3. Run Tests via Maven

```bash
mvn test
```

---

## 🖼 Sample Screenshot on Failure

Captured automatically under `/screenshots` directory.

---

## 📌 Future Enhancements

- ✅ Add Extent or Allure Reports
- 🧪 Integrate parallel execution with TestNG
- ☁️ Add CI support via Jenkins or GitHub Actions
- 🌐 Cross-browser support via Selenium Grid or BrowserStack
- 🔐 Secure credential handling via encrypted configs

---

## 👤 Author

**Pankaj Shukla**  
[🔗 [LinkedIn](https://linkedin.com/in/your-profile) • [GitHub](https://github.com/your-username)
](https://www.linkedin.com/in/pankaj-shukla-903b751b2/)

---

## 📄 License

This project is licensed under the [MIT License](LICENSE)
