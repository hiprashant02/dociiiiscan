package com.inmobi.media;

import android.util.Log;
/* loaded from: classes4.dex */
public abstract class I6 {

    /* renamed from: a  reason: collision with root package name */
    public static byte f21568a;

    /* renamed from: b  reason: collision with root package name */
    public static boolean f21569b;

    public static final void a(byte b10, String tag, String str) {
        kotlin.jvm.internal.r.g(tag, "tag");
        if (f21569b) {
            System.out.println((Object) str);
        }
        if (b10 == 1) {
            byte b11 = f21568a;
            if (2 == b11 || 1 == b11 || 3 == b11) {
                kotlin.jvm.internal.r.d(str);
                Log.e("[InMobi]", str);
            }
        } else if (b10 == 2) {
            byte b12 = f21568a;
            if (2 == b12 || 3 == b12) {
                kotlin.jvm.internal.r.d(str);
                Log.d("[InMobi]", str);
            }
        } else if (b10 == 3) {
            kotlin.jvm.internal.r.d(str);
            if (str.length() > 4000) {
                b(tag, str);
            } else {
                Log.d(tag, str);
            }
        }
    }

    public static void b(String str, String str2) {
        if (str2.length() > 4000) {
            String substring = str2.substring(0, 4000);
            kotlin.jvm.internal.r.f(substring, "this as java.lang.String…ing(startIndex, endIndex)");
            Log.d(str, substring);
            String substring2 = str2.substring(4000);
            kotlin.jvm.internal.r.f(substring2, "this as java.lang.String).substring(startIndex)");
            b(str, substring2);
            return;
        }
        Log.d(str, str2);
    }

    public static final void a(String tag, String str) {
        kotlin.jvm.internal.r.g(tag, "tag");
        a((byte) 3, tag, str);
    }

    public static final void a(String str, String str2, Throwable th2) {
        a((byte) 3, str, str2, th2);
    }

    public static final void a(byte b10, String str, String str2, Throwable th2) {
        if (f21569b) {
            System.out.println((Object) str2);
        }
        if (b10 == 1) {
            byte b11 = f21568a;
            if (2 == b11 || 1 == b11 || 3 == b11) {
                Log.e("[InMobi]", str2, th2);
            }
        } else if (b10 != 2) {
            if (b10 == 3) {
                Log.d(str, str2, th2);
            }
        } else {
            byte b12 = f21568a;
            if (2 == b12 || 3 == b12) {
                Log.d("[InMobi]", str2, th2);
            }
        }
    }

    public static final void a(byte b10) {
        f21568a = b10;
    }

    public static final void a(boolean z10) {
        f21569b = z10;
    }
}
