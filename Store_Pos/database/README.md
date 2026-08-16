# Database Setup

The original project distribution included an Oracle database export. Database dump files are intentionally **not included** in this GitHub repository because they can contain environment-specific or sensitive data.

Create/configure the required Oracle schema separately and set:

```text
STOREPOS_DB_URL
STOREPOS_DB_USER
STOREPOS_DB_PASSWORD
```

before running the application.
