# Selenium POM Automation Framework

A production-grade **Page Object Model (POM)** test automation framework built with **Java, Selenium WebDriver, TestNG, and Extent Reports** — covering Login, Dashboard, Search, and Report modules.

---

## 🛠 Tech Stack

| Tool | Purpose |
|------|---------|
| Java 11 | Primary programming language |
| Selenium WebDriver 4.x | Browser automation |
| TestNG | Test execution & annotations |
| Maven | Build & dependency management |
| Extent Reports | Rich HTML test reporting |
| Apache POI | Data-driven testing via Excel |
| WebDriverManager | Auto browser driver management |
| Git | Version control |

---

## 📁 Project Structure

```
selenium-pom-framework/
│
├── src/
│   ├── main/java/
│   │   ├── config/
│   │   │   └── ConfigReader.java          # Reads config.properties
│   │   ├── pages/
│   │   │   ├── BasePage.java              # Common Selenium actions (parent)
│   │   │   ├── LoginPage.java             # Login module page object
│   │   │   ├── HomePage.java              # Home/navigation page object
│   │   │   ├── DashboardPage.java         # Dashboard module page object
│   │   │   ├── SearchPage.java            # Search module page object
│   │   │   └── ReportPage.java            # Report module page object
│   │   └── utils/
│   │       ├── DriverManager.java         # WebDriver init/teardown (ThreadLocal)
│   │       ├── ExtentReportManager.java   # Extent Reports setup
│   │       ├── ExcelUtils.java            # Apache POI Excel reader
│   │       └── TestListener.java          # TestNG ITestListener
│   │
│   └── test/
│       ├── java/tests/
│       │   ├── BaseTest.java              # @BeforeSuite/@AfterSuite setup
│       │   ├── LoginTest.java             # 7 login test cases (incl. data-driven)
│       │   ├── DashboardTest.java         # 6 dashboard test cases
│       │   ├── SearchTest.java            # 4 search test cases
│       │   └── ReportTest.java            # 4 report generation test cases
│       └── resources/
│           ├── testng.xml                 # TestNG suite configuration
│           ├── config.properties          # App URL, browser, credentials
│           └── testdata/
│               └── LoginData.xlsx         # Excel data for data-driven tests
│
├── reports/                               # Extent HTML reports (auto-generated)
├── screenshots/                           # Failure screenshots (auto-captured)
├── pom.xml                                # Maven dependencies
└── README.md
```

---

## ⚙️ Setup & How to Run

### Prerequisites
- Java JDK 11+
- Maven 3.6+
- Chrome / Firefox / Edge browser installed

### 1. Clone the repository
```bash
git clone https://github.com/your-username/selenium-pom-framework.git
cd selenium-pom-framework
```

### 2. Configure the application
Edit `src/test/resources/config.properties`:
```properties
base.url=https://your-app-url.com
username=your_username
password=your_password
browser=chrome       # chrome | firefox | edge
headless=false
```

### 3. Run all tests
```bash
mvn clean test
```

### 4. Run a specific test class
```bash
mvn clean test -Dtest=LoginTest
```

### 5. Run in headless mode
```properties
# In config.properties
headless=true
```

---

## 📊 Test Coverage

| Module | Test Cases | Types Covered |
|--------|-----------|---------------|
| Login | 7 | Valid login, invalid login, empty fields, data-driven, logout |
| Dashboard | 6 | Page load, KPI widgets, chart, count widgets, refresh |
| Search | 4 | Valid search, no results, clear, result count |
| Reports | 4 | Page load, generate, success message, download |

---

## 📈 Extent Report Sample

After running `mvn clean test`, an HTML report is auto-generated in the `reports/` folder:

- ✅ Pass/Fail/Skip summary dashboard
- 📸 Automatic screenshots on test failure
- 🔍 Step-by-step logs per test
- 🌙 Dark theme for easy readability

---

## ✨ Key Framework Features

- **Page Object Model (POM)** — clean separation of test logic and page interactions
- **BasePage** — centralised reusable Selenium actions (click, type, wait, JS scroll)
- **ThreadLocal WebDriver** — safe for parallel test execution
- **Data-Driven Testing** — Excel-based test data via Apache POI + TestNG DataProvider
- **Auto Screenshot on Failure** — attached directly to Extent Report
- **WebDriverManager** — no manual browser driver downloads needed
- **Cross-browser support** — Chrome, Firefox, Edge via single config change

---

## 👤 Author

**Raushan Kumar Gupta**  
Software Test Automation Engineer  
[LinkedIn](https://www.linkedin.com/in/raushan-kumar-gupta-29b84a206/) | [GitHub](https://github.com/your-username)
