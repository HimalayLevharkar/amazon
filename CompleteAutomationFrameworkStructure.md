Eclipse Workspace/
│
└── automation-beast-framework/          ← Maven Project (Root)
    │
    ├── pom.xml                          ← Maven dependencies file
    ├── README.md                        ← Project documentation
    ├── Jenkinsfile                      ← CI/CD pipeline script
    ├── docker-compose.yml               ← Docker setup
    ├── .gitignore                       ← Git ignore rules
    │
    ├── config/                          ← [Folder] Environment configs
    │   ├── global.properties            ← Common settings (browser, url, timeout)
    │   ├── qa.properties                ← QA env specific settings
    │   ├── staging.properties           ← Staging env specific settings
    │   └── prod.properties              ← Production env specific settings
    │
    ├── testng-suites/                   ← [Folder] TestNG XML suite files
    │   ├── smoke.xml                    ← Smoke test suite
    │   ├── regression.xml               ← Full regression suite
    │   ├── sanity.xml                   ← Sanity test suite
    │   └── parallel.xml                 ← Parallel execution suite
    │
    ├── runner/                          ← [Folder] Test runner
    │   └── TestRunner.java              ← Main class to trigger tests
    │
    ├── src/
    │   │
    │   ├── main/
    │   │   └── java/
    │   │       └── com/
    │   │           └── framework/       ← [Base Package]
    │   │               │
    │   │               ├── base/        ← BaseTest, BasePage classes
    │   │               ├── driver/      ← DriverManager (ThreadLocal WebDriver)
    │   │               ├── config/      ← ConfigReader (reads .properties files)
    │   │               ├── enums/       ← Enums (BrowserType, EnvironmentType)
    │   │               ├── constants/   ← AppConstants (URLs, timeouts, paths)
    │   │               ├── exceptions/  ← Custom exceptions
    │   │               ├── factory/     ← DriverFactory, PageFactory helpers
    │   │               ├── pages/       ← Page Object classes (HomePage, SearchPage)
    │   │               ├── keywords/    ← Reusable keyword methods
    │   │               ├── utils/       ← Helper utils (WaitUtil, ScreenshotUtil)
    │   │               │
    │   │               ├── data/        ← [Folder] Test data handlers
    │   │               │   ├── excel/   ← Excel reader (Apache POI)
    │   │               │   ├── json/    ← JSON reader (Jackson)
    │   │               │   ├── database/← DB connection & queries
    │   │               │   └── faker/   ← Fake/random data generator
    │   │               │
    │   │               ├── api/         ← REST API helper classes
    │   │               ├── reports/     ← ExtentReport manager
    │   │               ├── logging/     ← Log4j2 logger setup
    │   │               ├── listeners/   ← TestNG Listeners (ITestListener)
    │   │               ├── annotations/ ← Custom Java annotations
    │   │               ├── assertions/  ← Custom assertion wrappers
    │   │               ├── analysis/    ← Test failure analysis helpers
    │   │               ├── security/    ← Security test utilities
    │   │               ├── performance/ ← Performance test helpers
    │   │               ├── accessibility/← Accessibility test helpers
    │   │               └── visual/      ← Visual testing (screenshot compare)
    │   │
    │   └── test/
    │       ├── java/
    │       │   └── com/
    │       │       └── tests/           ← [Test Package]
    │       │           ├── base/        ← BaseTest (@Before/@After methods)
    │       │           ├── ui/          ← UI test classes (SearchTest, CartTest)
    │       │           ├── api/         ← API test classes
    │       │           ├── keyword/     ← Keyword-driven test classes
    │       │           └── dataproviders/ ← TestNG DataProvider classes
    │       │
    │       └── resources/               ← [Test Resources]
    │           ├── testdata/            ← Excel, JSON test data files
    │           ├── schemas/             ← JSON/XML schema validation files
    │           ├── logs/                ← Log output files
    │           └── config/              ← Test-specific config files
    │
    ├── reports/                         ← [Folder] Generated reports
    │   ├── extent-report/               ← HTML ExtentReport output
    │   └── screenshots/                 ← Failure screenshots
    │
    ├── docker/                          ← [Folder] Docker config
    │   └── Dockerfile                   ← Docker image instructions
    │
    ├── grid/                            ← [Folder] Selenium Grid config
    │   └── selenium-grid.yaml           ← Grid nodes setup
    │
    └── scripts/                         ← [Folder] Shell scripts
        ├── run-tests.sh                 ← Linux/Mac test runner script
        └── run-tests.bat                ← Windows test runner script