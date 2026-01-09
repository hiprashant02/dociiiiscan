package com.inmobi.media;
/* loaded from: classes4.dex */
public abstract class C6 {
    public static final B6 a(String logLevel) {
        boolean x10;
        boolean x11;
        boolean x12;
        boolean x13;
        kotlin.jvm.internal.r.g(logLevel, "logLevel");
        x10 = kotlin.text.u.x(logLevel, "DEBUG", true);
        if (!x10) {
            x11 = kotlin.text.u.x(logLevel, "ERROR", true);
            if (!x11) {
                x12 = kotlin.text.u.x(logLevel, "INFO", true);
                if (!x12) {
                    x13 = kotlin.text.u.x(logLevel, "STATE", true);
                    if (x13) {
                        return B6.f21330d;
                    }
                    return B6.f21329c;
                }
                return B6.f21327a;
            }
            return B6.f21329c;
        }
        return B6.f21328b;
    }
}
