package com.microsoft.identity.common.logging;

import android.os.Build;
import android.util.Log;
import com.microsoft.identity.common.java.logging.Logger;
/* loaded from: classes4.dex */
public class Logger {
    private static final String ANDROID_EXTERNAL_LOGGER_IDENTIFIER = "ANDROID_EXTERNAL_LOGGER";
    private static final String ANDROID_LOGCAT_LOGGER_IDENTIFIER = "ANDROID_LOGCAT_LOGGER";
    private static final Logger INSTANCE = new Logger();
    private static boolean sAllowLogcat = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.microsoft.identity.common.logging.Logger$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass1 implements com.microsoft.identity.common.java.logging.ILoggerCallback {
        AnonymousClass1() {
        }

        @Override // com.microsoft.identity.common.java.logging.ILoggerCallback
        public void log(String str, Logger.LogLevel logLevel, String str2, boolean z10) {
            if (Logger.sAllowLogcat) {
                int i10 = AnonymousClass3.$SwitchMap$com$microsoft$identity$common$java$logging$Logger$LogLevel[logLevel.ordinal()];
                if (i10 != 1) {
                    if (i10 != 2) {
                        if (i10 != 3) {
                            if (i10 == 4) {
                                Log.v(str, str2);
                                return;
                            }
                            return;
                        }
                        Log.e(str, str2);
                        return;
                    }
                    Log.w(str, str2);
                    return;
                }
                Log.i(str, str2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.microsoft.identity.common.logging.Logger$2  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass2 implements com.microsoft.identity.common.java.logging.ILoggerCallback {
        final /* synthetic */ ILoggerCallback val$externalLogger;

        AnonymousClass2(ILoggerCallback iLoggerCallback) {
            this.val$externalLogger = iLoggerCallback;
        }

        @Override // com.microsoft.identity.common.java.logging.ILoggerCallback
        public void log(String str, Logger.LogLevel logLevel, String str2, boolean z10) {
            this.val$externalLogger.log(str, LogLevel.convertFromJavaLogLevel(logLevel), str2, z10);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.microsoft.identity.common.logging.Logger$3  reason: invalid class name */
    /* loaded from: classes4.dex */
    public static /* synthetic */ class AnonymousClass3 {
        static final /* synthetic */ int[] $SwitchMap$com$microsoft$identity$common$java$logging$Logger$LogLevel;
        static final /* synthetic */ int[] $SwitchMap$com$microsoft$identity$common$logging$Logger$LogLevel;

        static {
            int[] iArr = new int[Logger.LogLevel.values().length];
            $SwitchMap$com$microsoft$identity$common$java$logging$Logger$LogLevel = iArr;
            try {
                iArr[Logger.LogLevel.INFO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$microsoft$identity$common$java$logging$Logger$LogLevel[Logger.LogLevel.WARN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$microsoft$identity$common$java$logging$Logger$LogLevel[Logger.LogLevel.ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$microsoft$identity$common$java$logging$Logger$LogLevel[Logger.LogLevel.VERBOSE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[LogLevel.values().length];
            $SwitchMap$com$microsoft$identity$common$logging$Logger$LogLevel = iArr2;
            try {
                iArr2[LogLevel.INFO.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$microsoft$identity$common$logging$Logger$LogLevel[LogLevel.WARN.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$microsoft$identity$common$logging$Logger$LogLevel[LogLevel.ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* loaded from: classes4.dex */
    public enum LogLevel {
        ERROR,
        WARN,
        INFO,
        VERBOSE;

        /* JADX INFO: Access modifiers changed from: private */
        public static LogLevel convertFromJavaLogLevel(Logger.LogLevel logLevel) {
            int i10 = AnonymousClass3.$SwitchMap$com$microsoft$identity$common$java$logging$Logger$LogLevel[logLevel.ordinal()];
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        return VERBOSE;
                    }
                    return ERROR;
                }
                return WARN;
            }
            return INFO;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Logger.LogLevel convertToJavaLogLevel() {
            int i10 = AnonymousClass3.$SwitchMap$com$microsoft$identity$common$logging$Logger$LogLevel[ordinal()];
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        return Logger.LogLevel.VERBOSE;
                    }
                    return Logger.LogLevel.ERROR;
                }
                return Logger.LogLevel.WARN;
            }
            return Logger.LogLevel.INFO;
        }
    }

    static {
        setAndroidLogger();
    }

    public static void error(String str, String str2, Throwable th2) {
        com.microsoft.identity.common.java.logging.Logger.error(str, str2, th2);
    }

    public static void errorPII(String str, String str2, Throwable th2) {
        com.microsoft.identity.common.java.logging.Logger.errorPII(str, str2, th2);
    }

    public static boolean getAllowLogcat() {
        return sAllowLogcat;
    }

    public static boolean getAllowPii() {
        return com.microsoft.identity.common.java.logging.Logger.isAllowPii();
    }

    public static String getDiagnosticContextMetadata() {
        return com.microsoft.identity.common.java.logging.Logger.getDiagnosticContextMetadata();
    }

    public static Logger getInstance() {
        return INSTANCE;
    }

    public static void info(String str, String str2) {
        com.microsoft.identity.common.java.logging.Logger.info(str, str2);
    }

    public static void infoPII(String str, String str2) {
        com.microsoft.identity.common.java.logging.Logger.infoPII(str, str2);
    }

    public static void setAllowLogcat(boolean z10) {
        sAllowLogcat = z10;
    }

    public static void setAllowPii(boolean z10) {
        com.microsoft.identity.common.java.logging.Logger.setAllowPii(z10);
    }

    public static void setAndroidLogger() {
        com.microsoft.identity.common.java.logging.Logger.setLogger(ANDROID_LOGCAT_LOGGER_IDENTIFIER, new AnonymousClass1());
        com.microsoft.identity.common.java.logging.Logger.setPlatformString("Android " + Build.VERSION.SDK_INT);
    }

    public static void verbose(String str, String str2) {
        com.microsoft.identity.common.java.logging.Logger.verbose(str, str2);
    }

    public static void verbosePII(String str, String str2) {
        com.microsoft.identity.common.java.logging.Logger.verbosePII(str, str2);
    }

    public static void warn(String str, String str2) {
        com.microsoft.identity.common.java.logging.Logger.warn(str, str2);
    }

    public static void warnPII(String str, String str2) {
        com.microsoft.identity.common.java.logging.Logger.warnPII(str, str2);
    }

    public void setExternalLogger(ILoggerCallback iLoggerCallback) {
        com.microsoft.identity.common.java.logging.Logger.setLogger(ANDROID_EXTERNAL_LOGGER_IDENTIFIER, new AnonymousClass2(iLoggerCallback));
    }

    public void setLogLevel(LogLevel logLevel) {
        com.microsoft.identity.common.java.logging.Logger.setLogLevel(logLevel.convertToJavaLogLevel());
    }

    public static void error(String str, String str2, String str3, Throwable th2) {
        com.microsoft.identity.common.java.logging.Logger.error(str, str2, str3, th2);
    }

    public static void errorPII(String str, String str2, String str3, Throwable th2) {
        com.microsoft.identity.common.java.logging.Logger.errorPII(str, str2, str3, th2);
    }

    public static void info(String str, String str2, String str3) {
        com.microsoft.identity.common.java.logging.Logger.info(str, str2, str3);
    }

    public static void infoPII(String str, String str2, String str3) {
        com.microsoft.identity.common.java.logging.Logger.infoPII(str, str2, str3);
    }

    public static void verbose(String str, String str2, String str3) {
        com.microsoft.identity.common.java.logging.Logger.verbose(str, str2, str3);
    }

    public static void verbosePII(String str, String str2, String str3) {
        com.microsoft.identity.common.java.logging.Logger.verbosePII(str, str2, str3);
    }

    public static void warn(String str, String str2, String str3) {
        com.microsoft.identity.common.java.logging.Logger.warn(str, str2, str3);
    }

    public static void warnPII(String str, String str2, String str3) {
        com.microsoft.identity.common.java.logging.Logger.warnPII(str, str2, str3);
    }
}
