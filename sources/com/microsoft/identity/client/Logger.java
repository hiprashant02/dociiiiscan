package com.microsoft.identity.client;

import com.microsoft.identity.common.internal.logging.Logger;
/* loaded from: classes4.dex */
public final class Logger {
    private static final Logger sINSTANCE = new Logger();
    private ILoggerCallback mExternalLogger;

    /* renamed from: com.microsoft.identity.client.Logger$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    class AnonymousClass1 implements com.microsoft.identity.common.internal.logging.ILoggerCallback {
        AnonymousClass1() {
        }

        @Override // com.microsoft.identity.common.internal.logging.ILoggerCallback
        public void log(String str, Logger.LogLevel logLevel, String str2, boolean z10) {
            int i10 = AnonymousClass2.$SwitchMap$com$microsoft$identity$common$internal$logging$Logger$LogLevel[logLevel.ordinal()];
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        if (i10 == 4) {
                            Logger.this.mExternalLogger.log(str, LogLevel.INFO, str2, z10);
                            return;
                        }
                        throw new IllegalArgumentException("Unknown logLevel");
                    }
                    Logger.this.mExternalLogger.log(str, LogLevel.VERBOSE, str2, z10);
                    return;
                }
                Logger.this.mExternalLogger.log(str, LogLevel.WARNING, str2, z10);
                return;
            }
            Logger.this.mExternalLogger.log(str, LogLevel.ERROR, str2, z10);
        }
    }

    /* renamed from: com.microsoft.identity.client.Logger$2  reason: invalid class name */
    /* loaded from: classes4.dex */
    static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$com$microsoft$identity$client$Logger$LogLevel;
        static final /* synthetic */ int[] $SwitchMap$com$microsoft$identity$common$internal$logging$Logger$LogLevel;

        static {
            int[] iArr = new int[Logger.LogLevel.values().length];
            $SwitchMap$com$microsoft$identity$common$internal$logging$Logger$LogLevel = iArr;
            try {
                iArr[Logger.LogLevel.ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$microsoft$identity$common$internal$logging$Logger$LogLevel[Logger.LogLevel.WARN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$microsoft$identity$common$internal$logging$Logger$LogLevel[Logger.LogLevel.VERBOSE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$microsoft$identity$common$internal$logging$Logger$LogLevel[Logger.LogLevel.INFO.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[LogLevel.values().length];
            $SwitchMap$com$microsoft$identity$client$Logger$LogLevel = iArr2;
            try {
                iArr2[LogLevel.ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$microsoft$identity$client$Logger$LogLevel[LogLevel.WARNING.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$microsoft$identity$client$Logger$LogLevel[LogLevel.INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$microsoft$identity$client$Logger$LogLevel[LogLevel.VERBOSE.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    /* loaded from: classes4.dex */
    public enum LogLevel {
        ERROR,
        WARNING,
        INFO,
        VERBOSE
    }

    public static Logger getInstance() {
        return sINSTANCE;
    }

    public void setEnableLogcatLog(boolean z10) {
        com.microsoft.identity.common.internal.logging.Logger.setAllowLogcat(z10);
    }

    public void setEnablePII(boolean z10) {
        com.microsoft.identity.common.internal.logging.Logger.setAllowPii(z10);
    }

    public synchronized void setExternalLogger(ILoggerCallback iLoggerCallback) {
        if (iLoggerCallback == null) {
            return;
        }
        if (this.mExternalLogger == null) {
            com.microsoft.identity.common.internal.logging.Logger.getInstance().setExternalLogger(new AnonymousClass1());
            this.mExternalLogger = iLoggerCallback;
            return;
        }
        throw new IllegalStateException("External logger is already set, cannot be set again.");
    }

    public void setLogLevel(LogLevel logLevel) {
        com.microsoft.identity.common.internal.logging.Logger logger = com.microsoft.identity.common.internal.logging.Logger.getInstance();
        int i10 = AnonymousClass2.$SwitchMap$com$microsoft$identity$client$Logger$LogLevel[logLevel.ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    if (i10 == 4) {
                        logger.setLogLevel(Logger.LogLevel.VERBOSE);
                        return;
                    }
                    throw new IllegalArgumentException("Unknown logLevel");
                }
                logger.setLogLevel(Logger.LogLevel.INFO);
                return;
            }
            logger.setLogLevel(Logger.LogLevel.WARN);
            return;
        }
        logger.setLogLevel(Logger.LogLevel.ERROR);
    }
}
