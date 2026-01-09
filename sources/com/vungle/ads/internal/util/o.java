package com.vungle.ads.internal.util;

import android.util.Log;
import java.util.regex.Pattern;
/* compiled from: Logger.kt */
/* loaded from: classes5.dex */
public final class o {
    public static final a Companion = new a(null);
    private static boolean enabled;

    public static final int d(String str, String str2) {
        return Companion.d(str, str2);
    }

    public static final int e(String str, String str2) {
        return Companion.e(str, str2);
    }

    public static final int i(String str, String str2) {
        return Companion.i(str, str2);
    }

    public static final int w(String str, String str2) {
        return Companion.w(str, str2);
    }

    /* compiled from: Logger.kt */
    /* loaded from: classes5.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.j jVar) {
            this();
        }

        public final int d(String tag, String message) {
            kotlin.jvm.internal.r.g(tag, "tag");
            kotlin.jvm.internal.r.g(message, "message");
            if (!o.enabled) {
                return -1;
            }
            return Log.d(tag, eraseSensitiveData(message));
        }

        public final int e(String tag, String message) {
            kotlin.jvm.internal.r.g(tag, "tag");
            kotlin.jvm.internal.r.g(message, "message");
            if (o.enabled) {
                return Log.e(tag, eraseSensitiveData(message));
            }
            return -1;
        }

        public final void enable(boolean z10) {
            o.enabled = z10;
        }

        public final String eraseSensitiveData(String str) {
            kotlin.jvm.internal.r.g(str, "<this>");
            Pattern compile = Pattern.compile("[\\d]{1,3}\\.[\\d]{1,3}\\.[\\d]{1,3}\\.[\\d]{1,3}");
            kotlin.jvm.internal.r.f(compile, "compile(\"[\\\\d]{1,3}\\\\.[\\…[\\\\d]{1,3}\\\\.[\\\\d]{1,3}\")");
            return new kotlin.text.h(compile).c(str, "xxx.xxx.xxx.xxx");
        }

        public final int i(String tag, String message) {
            kotlin.jvm.internal.r.g(tag, "tag");
            kotlin.jvm.internal.r.g(message, "message");
            if (o.enabled) {
                return Log.i(tag, eraseSensitiveData(message));
            }
            return -1;
        }

        public final int w(String tag, String message) {
            kotlin.jvm.internal.r.g(tag, "tag");
            kotlin.jvm.internal.r.g(message, "message");
            if (o.enabled) {
                return Log.w(tag, eraseSensitiveData(message));
            }
            return -1;
        }

        public final int e(String tag, String message, Throwable throwable) {
            kotlin.jvm.internal.r.g(tag, "tag");
            kotlin.jvm.internal.r.g(message, "message");
            kotlin.jvm.internal.r.g(throwable, "throwable");
            if (o.enabled) {
                return Log.e(tag, eraseSensitiveData(message) + "; error: " + throwable.getLocalizedMessage());
            }
            return -1;
        }

        public final int i(String tag, String message, Throwable throwable) {
            kotlin.jvm.internal.r.g(tag, "tag");
            kotlin.jvm.internal.r.g(message, "message");
            kotlin.jvm.internal.r.g(throwable, "throwable");
            if (o.enabled) {
                return Log.i(tag, eraseSensitiveData(message) + "; error: " + throwable.getLocalizedMessage());
            }
            return -1;
        }

        public final int w(String tag, String message, Throwable throwable) {
            kotlin.jvm.internal.r.g(tag, "tag");
            kotlin.jvm.internal.r.g(message, "message");
            kotlin.jvm.internal.r.g(throwable, "throwable");
            if (o.enabled) {
                return Log.w(tag, eraseSensitiveData(message) + "; error: " + throwable.getLocalizedMessage());
            }
            return -1;
        }
    }

    public static final int e(String str, String str2, Throwable th2) {
        return Companion.e(str, str2, th2);
    }

    public static final int i(String str, String str2, Throwable th2) {
        return Companion.i(str, str2, th2);
    }

    public static final int w(String str, String str2, Throwable th2) {
        return Companion.w(str, str2, th2);
    }
}
