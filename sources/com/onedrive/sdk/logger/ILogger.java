package com.onedrive.sdk.logger;
/* loaded from: classes3.dex */
public interface ILogger {
    LoggerLevel getLoggingLevel();

    void logDebug(String str);

    void logError(String str, Throwable th2);

    void setLoggingLevel(LoggerLevel loggerLevel);
}
