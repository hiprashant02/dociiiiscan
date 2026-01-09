package ng;

import com.microsoft.graph.logger.LoggerLevel;
/* compiled from: ILogger.java */
/* loaded from: classes4.dex */
public interface b {
    LoggerLevel getLoggingLevel();

    void logDebug(String str);

    void logError(String str, Throwable th2);
}
