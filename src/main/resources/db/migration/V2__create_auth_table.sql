CREATE TABLE "auth" (
  "id" uuid PRIMARY KEY,
  "username" varchar(20) UNIQUE NOT NULL,
  "key_hash" varchar(60) NOT NULL
);

ALTER TABLE "auth" ADD FOREIGN KEY ("id") REFERENCES "app_users" ("id") DEFERRABLE INITIALLY IMMEDIATE;
