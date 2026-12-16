CREATE TABLE "credential_emails" (
  "id" uuid PRIMARY KEY DEFAULT (uuidv7()),
  "email" varchar(500),
  "app_user_id" uuid NOT NULL,
  "creation_date" timestamptz NOT NULL DEFAULT (now()),
  "last_modified_date" timestamptz NOT NULL DEFAULT (now()),
  "deleted_at" timestamptz
);

COMMENT ON COLUMN "credential_emails"."email" IS '100 chars';

ALTER TABLE "credential_emails" ADD FOREIGN KEY ("app_user_id") REFERENCES "app_users" ("id") DEFERRABLE INITIALLY IMMEDIATE;
