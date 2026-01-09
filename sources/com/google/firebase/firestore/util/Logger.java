package com.google.firebase.firestore.util;

import android.util.Log;
/* loaded from: classes2.dex */
public class Logger {

    /* renamed from: a  reason: collision with root package name */
    private static Level f19314a = Level.WARN;

    /* loaded from: classes2.dex */
    public enum Level {
        DEBUG,
        WARN,
        NONE
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f19315a;

        static {
            int[] iArr = new int[Level.values().length];
            f19315a = iArr;
            try {
                iArr[Level.DEBUG.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f19315a[Level.WARN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f19315a[Level.NONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public static void a(String str, String str2, Object... objArr) {
        b(Level.DEBUG, str, str2, objArr);
    }

    private static void b(Level level, String str, String str2, Object... objArr) {
        if (level.ordinal() >= f19314a.ordinal()) {
            String str3 = String.format("(%s) [%s]: ", "24.3.1", str) + String.format(str2, objArr);
            int i10 = a.f19315a[level.ordinal()];
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 == 3) {
                        throw new IllegalStateException("Trying to log something on level NONE");
                    }
                    return;
                }
                Log.w("Firestore", str3);
                return;
            }
            Log.i("Firestore", str3);
        }
    }

    public static boolean c() {
        if (f19314a.ordinal() >= Level.DEBUG.ordinal()) {
            return true;
        }
        return false;
    }

    public static void d(String str, String str2, Object... objArr) {
        b(Level.WARN, str, str2, objArr);
    }
}
