# 🏪 Store POS

A desktop **Point of Sale (POS) application** built with **Java and JavaFX** for retail and wholesale store operations.

The application provides a graphical interface for managing products, purchases, sales, returns, inventory-related workflows, and printable invoices.

> This repository is organized as a clean, source-first version of the Store POS project. Generated IDE/build files and database exports are intentionally excluded from version control.

## ✨ Features

- 📦 Product and item management
- 🛒 Purchase management
- 🧾 Sales management
- ↩️ Purchase return management
- ↩️ Sales return management
- 📊 Inventory-oriented workflows
- 🖥️ JavaFX desktop user interface
- 🖨️ JasperReports-based invoice generation
- 🔎 Item search/autocomplete support
- 🗄️ Oracle Database integration
- 🎨 FXML and CSS based UI styling

## 🛠️ Tech Stack

| Technology | Purpose |
|---|---|
| Java 11 | Application development |
| JavaFX 11 | Desktop UI |
| ControlsFX | UI controls and autocomplete |
| Oracle Database | Application data storage |
| JDBC | Database connectivity |
| JasperReports | Invoice/report generation |
| Maven | Dependency and build management |
| FXML + CSS | UI layout and styling |

## 📁 Project Structure

```text
Store_POS/
├── src/
│   ├── asset/
│   │   └── icon.png
│   ├── controller/
│   │   ├── AddPurchaseController.java
│   │   ├── AddSalesController.java
│   │   ├── EditPurchaseController.java
│   │   ├── EditSalesController.java
│   │   └── ...
│   ├── database/
│   │   └── DbConnection.java
│   ├── helper/
│   │   └── AlertHelper.java
│   ├── main/
│   │   └── MainPanel.java
│   ├── model/
│   │   ├── Item.java
│   │   ├── PurchaseModel.java
│   │   ├── PurchaseReturnModel.java
│   │   ├── SalesModel.java
│   │   └── SalesReturnModel.java
│   ├── print/
│   │   ├── Invoice.jrxml
│   │   └── Large_invoice.jrxml
│   └── view/
│       ├── *.fxml
│       └── *.css
├── .gitignore
├── pom.xml
└── README.md
```

## 🚀 Getting Started

### Prerequisites

Install:

- JDK 11 or a compatible JDK
- Maven 3.8+
- Oracle Database
- An IDE such as IntelliJ IDEA, Eclipse, or VS Code with Java support

### Clone the repository

```bash
git clone https://github.com/Hritikmune02/Store_Pos.git
cd Store_Pos
```

### Configure the database

The application uses Oracle Database through JDBC.

Set these environment variables before running the application:

```text
STOREPOS_DB_URL=jdbc:oracle:thin:@localhost:1521:orcl
STOREPOS_DB_USER=<your_database_username>
STOREPOS_DB_PASSWORD=<your_database_password>
```

**Never commit real database credentials to GitHub.**

### Build

```bash
mvn clean package
```

### Run

```bash
mvn javafx:run
```

The application entry point is:

```text
main.MainPanel
```

## 🔄 Application Flow

```text
User
  │
  ▼
JavaFX Interface
  │
  ├── Products / Items
  ├── Purchases
  ├── Sales
  ├── Returns
  └── Reports / Invoices
  │
  ▼
Controllers
  │
  ▼
Models + JDBC
  │
  ▼
Oracle Database
```

## 🧾 Reporting

The application includes JasperReports templates for invoice generation:

- `Invoice.jrxml`
- `Large_invoice.jrxml`

Reports are populated using application data and can be viewed/printed through JasperReports.

## 🔐 Security

Database credentials are intentionally **not stored in the source code**.

The connection class reads:

- `STOREPOS_DB_URL`
- `STOREPOS_DB_USER`
- `STOREPOS_DB_PASSWORD`

from environment variables.

For production deployments, credentials should be managed through a secure secrets-management solution rather than plain environment configuration.

## 📌 Development Notes

This project was originally structured around an older Java/NetBeans workflow. The repository has been cleaned for GitHub use by:

- removing generated build output
- removing IDE-specific private metadata
- removing database dump/log files
- adding Maven dependency management
- adding a project-level `.gitignore`
- moving database credentials out of source code
- keeping source code and application resources under `src/`

## 🔮 Future Improvements

- [ ] Add automated unit and integration tests
- [ ] Add role-based authentication
- [ ] Add dashboard analytics
- [ ] Add barcode scanning workflow
- [ ] Add configurable tax and discount rules
- [ ] Add PostgreSQL/MySQL support
- [ ] Improve database migration/setup scripts
- [ ] Add CI/CD with GitHub Actions
- [ ] Add structured application logging
- [ ] Add Docker-based development environment

## 👨‍💻 Repository

GitHub: https://github.com/Hritikmune02/Store_Pos

## 📄 License

This repository retains the license file included with the source distribution. Review `LICENSE` before redistributing or publishing derivative work.
