CREATE TABLE "app_users" (
  "id" uuid PRIMARY KEY DEFAULT (uuidv7()),
  "last_login" timestamptz NOT NULL DEFAULT (now()),
  "creation_date" timestamptz NOT NULL DEFAULT (now())
);