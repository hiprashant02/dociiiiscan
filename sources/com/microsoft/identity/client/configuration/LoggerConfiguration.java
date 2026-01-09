package com.microsoft.identity.client.configuration;

import com.microsoft.identity.client.Logger;
import md.c;
/* loaded from: classes4.dex */
public class LoggerConfiguration {
    @c(SerializedNames.LOG_LEVEL)
    private Logger.LogLevel mLogLevel;
    @c(SerializedNames.LOGCAT_ENABLED)
    private boolean mLogcatEnabled;
    @c("pii_enabled")
    private boolean mPiiEnabled;

    /* loaded from: classes4.dex */
    public static final class SerializedNames {
        public static final String LOGCAT_ENABLED = "logcat_enabled";
        public static final String LOG_LEVEL = "log_level";
        public static final String PII_ENABLED = "pii_enabled";
    }

    public Logger.LogLevel getLogLevel() {
        return this.mLogLevel;
    }

    public boolean isLogcatEnabled() {
        return this.mLogcatEnabled;
    }

    public boolean isPiiEnabled() {
        return this.mPiiEnabled;
    }
}
