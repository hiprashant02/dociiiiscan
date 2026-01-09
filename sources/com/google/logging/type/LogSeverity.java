package com.google.logging.type;

import com.google.protobuf.c0;
/* loaded from: classes2.dex */
public enum LogSeverity implements c0.c {
    DEFAULT(0),
    DEBUG(100),
    INFO(200),
    NOTICE(300),
    WARNING(400),
    ERROR(500),
    CRITICAL(600),
    ALERT(700),
    EMERGENCY(EMERGENCY_VALUE),
    UNRECOGNIZED(-1);
    
    public static final int ALERT_VALUE = 700;
    public static final int CRITICAL_VALUE = 600;
    public static final int DEBUG_VALUE = 100;
    public static final int DEFAULT_VALUE = 0;
    public static final int EMERGENCY_VALUE = 800;
    public static final int ERROR_VALUE = 500;
    public static final int INFO_VALUE = 200;
    public static final int NOTICE_VALUE = 300;
    public static final int WARNING_VALUE = 400;
    private static final c0.d<LogSeverity> internalValueMap = new a();
    private final int value;

    /* loaded from: classes2.dex */
    class a implements c0.d<LogSeverity> {
        a() {
        }

        @Override // com.google.protobuf.c0.d
        /* renamed from: a */
        public LogSeverity findValueByNumber(int i10) {
            return LogSeverity.forNumber(i10);
        }
    }

    /* loaded from: classes2.dex */
    private static final class b implements c0.e {

        /* renamed from: a  reason: collision with root package name */
        static final c0.e f20162a = new b();

        private b() {
        }

        @Override // com.google.protobuf.c0.e
        public boolean isInRange(int i10) {
            if (LogSeverity.forNumber(i10) != null) {
                return true;
            }
            return false;
        }
    }

    LogSeverity(int i10) {
        this.value = i10;
    }

    public static LogSeverity forNumber(int i10) {
        if (i10 != 0) {
            if (i10 != 100) {
                if (i10 != 200) {
                    if (i10 != 300) {
                        if (i10 != 400) {
                            if (i10 != 500) {
                                if (i10 != 600) {
                                    if (i10 != 700) {
                                        if (i10 != 800) {
                                            return null;
                                        }
                                        return EMERGENCY;
                                    }
                                    return ALERT;
                                }
                                return CRITICAL;
                            }
                            return ERROR;
                        }
                        return WARNING;
                    }
                    return NOTICE;
                }
                return INFO;
            }
            return DEBUG;
        }
        return DEFAULT;
    }

    public static c0.d<LogSeverity> internalGetValueMap() {
        return internalValueMap;
    }

    public static c0.e internalGetVerifier() {
        return b.f20162a;
    }

    @Override // com.google.protobuf.c0.c
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    @Deprecated
    public static LogSeverity valueOf(int i10) {
        return forNumber(i10);
    }
}
