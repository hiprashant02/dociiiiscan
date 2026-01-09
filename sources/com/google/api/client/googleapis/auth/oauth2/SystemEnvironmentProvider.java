package com.google.api.client.googleapis.auth.oauth2;
/* loaded from: classes3.dex */
class SystemEnvironmentProvider {
    static final SystemEnvironmentProvider INSTANCE = new SystemEnvironmentProvider();

    /* JADX INFO: Access modifiers changed from: package-private */
    public String getEnv(String str) {
        return System.getenv(str);
    }
}
