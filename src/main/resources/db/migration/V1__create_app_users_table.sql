CREATE TABLE "app_users" (
  "id" uuid PRIMARY KEY,
  "last_login" timestamptz NOT NULL,
  "creation_date" timestamptz NOT NULL
);