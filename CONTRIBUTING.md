# Contributing

Use Java 17+ and the checked-in Maven wrapper.

```bash
php scripts/generate_operation_catalog.php
php scripts/generate_services.php
php scripts/generate_api_reference.php
./mvnw spotless:apply
./mvnw verify
php scripts/check_docs.php
php scripts/check_secrets.php
```

The three generators reproduce operation, service, and bilingual reference sources from the checked-in contract. Run the formatter immediately afterward.

Changes must preserve exact 112/112 user-operation coverage, avoid administrative endpoints, add failing tests before behavioral fixes, keep examples free of production mutation, and update both English and Russian documentation when the public surface changes.
