CREATE INDEX "idx_credentials_credential_groups_id_name" ON "credentials" ("group_id", "name");

CREATE INDEX "idx_credential_emails_app_user_id" ON "credential_emails" ("app_user_id");

CREATE INDEX "idx_credential_sso_platforms_app_user_id" ON "credential_sso_platforms" ("app_user_id");

CREATE INDEX "idx_credential_groups_app_user_id" ON "credential_groups" ("app_user_id");
