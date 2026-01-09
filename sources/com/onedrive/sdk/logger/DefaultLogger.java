package com.onedrive.sdk.logger;

import android.util.Log;
import com.ironsource.b9;
/* loaded from: classes3.dex */
public class DefaultLogger implements ILogger {
    private LoggerLevel mLevel = LoggerLevel.Error;

    /* renamed from: com.onedrive.sdk.logger.DefaultLogger$1  reason: invalid class name */
    /* loaded from: classes3.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$onedrive$sdk$logger$LoggerLevel;

        static {
            int[] iArr = new int[LoggerLevel.values().length];
            $SwitchMap$com$onedrive$sdk$logger$LoggerLevel = iArr;
            try {
                iArr[LoggerLevel.Debug.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$onedrive$sdk$logger$LoggerLevel[LoggerLevel.Error.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    private String getTag() {
        try {
            StringBuilder sb2 = new StringBuilder();
            String className = Thread.currentThread().getStackTrace()[4].getClassName();
            sb2.append(className.substring(className.lastIndexOf(".") + 1));
            sb2.append(b9.i.f23666d);
            sb2.append(Thread.currentThread().getStackTrace()[4].getMethodName());
            sb2.append("] - ");
            sb2.append(Thread.currentThread().getStackTrace()[4].getLineNumber());
            return sb2.toString();
        } catch (Exception e10) {
            Log.e("DefaultLogger", e10.getMessage());
            return null;
        }
    }

    @Override // com.onedrive.sdk.logger.ILogger
    public LoggerLevel getLoggingLevel() {
        return this.mLevel;
    }

    @Override // com.onedrive.sdk.logger.ILogger
    public void logDebug(String str) {
        if (AnonymousClass1.$SwitchMap$com$onedrive$sdk$logger$LoggerLevel[this.mLevel.ordinal()] == 1) {
            Log.d(getTag(), str);
        }
    }

    @Override // com.onedrive.sdk.logger.ILogger
    public void logError(String str, Throwable th2) {
        int i10 = AnonymousClass1.$SwitchMap$com$onedrive$sdk$logger$LoggerLevel[this.mLevel.ordinal()];
        Log.e(getTag(), str, th2);
    }

    @Override // com.onedrive.sdk.logger.ILogger
    public void setLoggingLevel(LoggerLevel loggerLevel) {
        String tag = getTag();
        Log.i(tag, "Setting logging level to " + loggerLevel);
        this.mLevel = loggerLevel;
    }
}
