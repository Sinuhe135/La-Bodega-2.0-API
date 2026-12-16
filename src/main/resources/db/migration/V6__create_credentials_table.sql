CREATE TABLE "credentials" (
  "id" uuid PRIMARY KEY DEFAULT (uuidv7()),
  "name" varchar(50) NOT NULL,
  "username" varchar(500),
  "email_id" uuid,
  "password" varchar(500),
  "sso_platform_id" uuid,
  "creation_date" timestamptz NOT NULL DEFAULT (now()),
  "last_modified_date" timestamptz NOT NULL DEFAULT (now()),
  "group_id" uuid NOT NULL,
  "deleted_at" timestamptz
);

COMMENT ON COLUMN "credentials"."username" IS '100 chars';

COMMENT ON COLUMN "credentials"."password" IS '200 chars';

ALTER TABLE "credentials" ADD FOREIGN KEY ("email_id") REFERENCES "credential_emails" ("id") DEFERRABLE INITIALLY IMMEDIATE;

ALTER TABLE "credentials" ADD FOREIGN KEY ("sso_platform_id") REFERENCES "credential_sso_platforms" ("id") DEFERRABLE INITIALLY IMMEDIATE;

ALTER TABLE "credentials" ADD FOREIGN KEY ("group_id") REFERENCES "credential_groups" ("id") DEFERRABLE INITIALLY IMMEDIATE;
