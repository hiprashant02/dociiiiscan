package com.microsoft.identity.common.java.logging;

import com.ironsource.b9;
import com.microsoft.identity.common.java.authscheme.TokenAuthenticationScheme;
import com.microsoft.identity.common.java.util.StringUtil;
import com.microsoft.identity.common.java.util.ThrowableUtil;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import lombok.NonNull;
/* loaded from: classes4.dex */
public class Logger {
    private static final String DATE_FORMAT = "yyyy-MM-dd HH:mm:ss";
    private static final String UNSET = "UNSET";
    private static final SimpleDateFormat sDateTimeFormatter;
    private static final Object $LOCK = new Object[0];
    private static final ExecutorService sLogExecutor = Executors.newSingleThreadExecutor();
    private static LogLevel sLogLevel = LogLevel.VERBOSE;
    private static boolean sAllowPii = false;
    private static String sPlatformString = "";
    private static final ReentrantReadWriteLock sLoggersLock = new ReentrantReadWriteLock();
    private static final Map<String, ILoggerCallback> sLoggers = new HashMap();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.microsoft.identity.common.java.logging.Logger$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass1 implements Runnable {
        final /* synthetic */ boolean val$containsPII;
        final /* synthetic */ String val$diagnosticMetadata;
        final /* synthetic */ LogLevel val$logLevel;
        final /* synthetic */ String val$message;
        final /* synthetic */ Date val$now;
        final /* synthetic */ String val$tag;
        final /* synthetic */ Throwable val$throwable;

        AnonymousClass1(Date date, String str, String str2, Throwable th2, String str3, LogLevel logLevel, boolean z10) {
            this.val$now = date;
            this.val$diagnosticMetadata = str;
            this.val$message = str2;
            this.val$throwable = th2;
            this.val$tag = str3;
            this.val$logLevel = logLevel;
            this.val$containsPII = z10;
        }

        @Override // java.lang.Runnable
        public void run() {
            String formatMessage = Logger.formatMessage(this.val$diagnosticMetadata, Logger.sPlatformString, this.val$message, Logger.sDateTimeFormatter.format(this.val$now), this.val$throwable);
            Logger.sLoggersLock.readLock().lock();
            try {
                for (String str : Logger.sLoggers.keySet()) {
                    try {
                        ILoggerCallback iLoggerCallback = (ILoggerCallback) Logger.sLoggers.get(str);
                        if (iLoggerCallback != null) {
                            iLoggerCallback.log(this.val$tag, this.val$logLevel, formatMessage, this.val$containsPII);
                        }
                    } catch (Exception unused) {
                    }
                }
            } finally {
                Logger.sLoggersLock.readLock().unlock();
            }
        }
    }

    /* loaded from: classes4.dex */
    public enum LogLevel {
        ERROR,
        WARN,
        INFO,
        VERBOSE,
        UNDEFINED
    }

    static {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(DATE_FORMAT, Locale.getDefault());
        sDateTimeFormatter = simpleDateFormat;
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
    }

    public static void error(String str, String str2, Throwable th2) {
        log(str, LogLevel.ERROR, null, str2, th2, false);
    }

    public static void errorPII(String str, String str2, Throwable th2) {
        log(str, LogLevel.ERROR, null, str2, th2, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String formatMessage(String str, String str2, String str3, @NonNull String str4, Throwable th2) {
        String str5;
        if (str4 != null) {
            if (StringUtil.isNullOrEmpty(str3)) {
                str3 = "N/A";
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append(b9.i.f23666d);
            sb2.append(str4);
            boolean isNullOrEmpty = StringUtil.isNullOrEmpty(str);
            String str6 = TokenAuthenticationScheme.SCHEME_DELIMITER;
            if (!isNullOrEmpty) {
                str6 = " - " + str + TokenAuthenticationScheme.SCHEME_DELIMITER;
            }
            sb2.append(str6);
            sb2.append("- ");
            sb2.append(str2);
            sb2.append("] ");
            sb2.append(str3);
            if (th2 == null) {
                str5 = "";
            } else {
                str5 = '\n' + ThrowableUtil.getStackTraceAsString(th2);
            }
            sb2.append(str5);
            return sb2.toString();
        }
        throw new NullPointerException("dateTimeStamp is marked non-null but is null");
    }

    public static synchronized String getDiagnosticContextMetadata() {
        String diagnosticContextMetadata;
        synchronized (Logger.class) {
            diagnosticContextMetadata = getDiagnosticContextMetadata(null);
        }
        return diagnosticContextMetadata;
    }

    public static LogLevel getLogLevel() {
        return sLogLevel;
    }

    public static void info(String str, String str2) {
        log(str, LogLevel.INFO, null, str2, null, false);
    }

    public static void infoPII(String str, String str2) {
        log(str, LogLevel.INFO, null, str2, null, true);
    }

    public static boolean isAllowPii() {
        return sAllowPii;
    }

    private static void log(String str, @NonNull LogLevel logLevel, String str2, String str3, Throwable th2, boolean z10) {
        if (logLevel != null) {
            if (logLevel.compareTo(sLogLevel) <= 0) {
                if (sAllowPii || !z10) {
                    sLogExecutor.execute(new AnonymousClass1(new Date(), getDiagnosticContextMetadata(str2), str3, th2, str, logLevel, z10));
                    return;
                }
                return;
            }
            return;
        }
        throw new NullPointerException("logLevel is marked non-null but is null");
    }

    static synchronized void resetLogger() {
        synchronized (Logger.class) {
            ReentrantReadWriteLock reentrantReadWriteLock = sLoggersLock;
            reentrantReadWriteLock.writeLock().lock();
            sLoggers.clear();
            sAllowPii = false;
            sPlatformString = "";
            sLogLevel = LogLevel.VERBOSE;
            reentrantReadWriteLock.writeLock().unlock();
        }
    }

    public static void setAllowPii(boolean z10) {
        sAllowPii = z10;
    }

    public static void setLogLevel(LogLevel logLevel) {
        sLogLevel = logLevel;
    }

    public static boolean setLogger(@NonNull String str, ILoggerCallback iLoggerCallback) {
        if (str != null) {
            ReentrantReadWriteLock reentrantReadWriteLock = sLoggersLock;
            reentrantReadWriteLock.writeLock().lock();
            try {
                if (iLoggerCallback == null) {
                    sLoggers.remove(str);
                } else {
                    Map<String, ILoggerCallback> map = sLoggers;
                    if (map.containsValue(iLoggerCallback)) {
                        reentrantReadWriteLock.writeLock().unlock();
                        return false;
                    }
                    map.put(str, iLoggerCallback);
                }
                reentrantReadWriteLock.writeLock().unlock();
                return true;
            } catch (Throwable th2) {
                sLoggersLock.writeLock().unlock();
                throw th2;
            }
        }
        throw new NullPointerException("identifier is marked non-null but is null");
    }

    public static void setPlatformString(String str) {
        synchronized ($LOCK) {
            sPlatformString = str;
        }
    }

    public static void verbose(String str, String str2) {
        log(str, LogLevel.VERBOSE, null, str2, null, false);
    }

    public static void verbosePII(String str, String str2) {
        log(str, LogLevel.VERBOSE, null, str2, null, true);
    }

    public static void warn(String str, String str2) {
        log(str, LogLevel.WARN, null, str2, null, false);
    }

    public static void warnPII(String str, String str2) {
        log(str, LogLevel.WARN, null, str2, null, true);
    }

    public static void error(String str, String str2, String str3, Throwable th2) {
        log(str, LogLevel.ERROR, str2, str3, th2, false);
    }

    public static void errorPII(String str, String str2, String str3, Throwable th2) {
        log(str, LogLevel.ERROR, str2, str3, th2, true);
    }

    private static String getDiagnosticContextMetadata(String str) {
        IRequestContext requestContext = DiagnosticContext.INSTANCE.getRequestContext();
        String str2 = requestContext.get("thread_name");
        if (StringUtil.isNullOrEmpty(str2)) {
            str2 = "UNSET";
        }
        if (StringUtil.isNullOrEmpty(str)) {
            str = requestContext.get("correlation_id");
            if (StringUtil.isNullOrEmpty(str)) {
                str = "UNSET";
            }
        }
        return String.format("%s: %s, %s: %s", "thread_name", str2, "correlation_id", str);
    }

    public static void info(String str, String str2, String str3) {
        log(str, LogLevel.INFO, str2, str3, null, false);
    }

    public static void infoPII(String str, String str2, String str3) {
        log(str, LogLevel.INFO, str2, str3, null, true);
    }

    public static void verbose(String str, String str2, String str3) {
        log(str, LogLevel.VERBOSE, str2, str3, null, false);
    }

    public static void verbosePII(String str, String str2, String str3) {
        log(str, LogLevel.VERBOSE, str2, str3, null, true);
    }

    public static void warn(String str, String str2, String str3) {
        log(str, LogLevel.WARN, str2, str3, null, false);
    }

    public static void warnPII(String str, String str2, String str3) {
        log(str, LogLevel.WARN, str2, str3, null, true);
    }
}
