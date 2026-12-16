CREATE TABLE "credential_sso_platforms" (
  "id" uuid PRIMARY KEY DEFAULT (uuidv7()),
  "sso_platform" varchar(500),
  "app_user_id" uuid NOT NULL,
  "creation_date" timestamptz NOT NULL DEFAULT (now()),
  "last_modified_date" timestamptz NOT NULL DEFAULT (now()),
  "deleted_at" timestamptz
);

COMMENT ON COLUMN "credential_sso_platforms"."sso_platform" IS '50 chars';

ALTER TABLE "credential_sso_platforms" ADD FOREIGN KEY ("app_user_id") REFERENCES "app_users" ("id") DEFERRABLE INITIALLY IMMEDIATE;
