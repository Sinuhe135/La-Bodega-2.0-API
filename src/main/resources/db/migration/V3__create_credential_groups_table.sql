CREATE TABLE "credential_groups" (
  "id" uuid PRIMARY KEY DEFAULT (uuidv7()),
  "name" varchar(50) NOT NULL,
  "app_user_id" uuid NOT NULL,
  "creation_date" timestamptz NOT NULL DEFAULT (now()),
  "last_modified_date" timestamptz NOT NULL DEFAULT (now()),
  "deleted_at" timestamptz
);

ALTER TABLE "credential_groups" ADD FOREIGN KEY ("app_user_id") REFERENCES "app_users" ("id") DEFERRABLE INITIALLY IMMEDIATE;
