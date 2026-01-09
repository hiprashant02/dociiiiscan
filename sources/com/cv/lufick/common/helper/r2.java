package com.cv.lufick.common.helper;

import android.text.TextUtils;
import android.util.Log;
import com.ironsource.b9;
import com.microsoft.identity.common.java.authscheme.TokenAuthenticationScheme;
/* compiled from: Logger.java */
/* loaded from: classes2.dex */
public class r2 {
    private static String a(byte[] bArr) {
        char[] cArr = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
        String str = b9.i.f23666d;
        for (int i10 : bArr) {
            if (i10 < 0) {
                i10 += 128;
            }
            str = str + "0x" + cArr[(i10 / 16) % 16] + cArr[i10 % 16] + "; ";
        }
        return str + b9.i.f23668e;
    }

    private static String b(double[] dArr) {
        String str = b9.i.f23666d;
        for (double d10 : dArr) {
            str = str + Double.valueOf(d10) + "; ";
        }
        return str + b9.i.f23668e;
    }

    private static String c(float[] fArr) {
        String str = b9.i.f23666d;
        for (float f10 : fArr) {
            str = str + f10 + "; ";
        }
        return str + b9.i.f23668e;
    }

    private static String d(int[] iArr) {
        String str = b9.i.f23666d;
        for (int i10 : iArr) {
            str = str + i10 + "; ";
        }
        return str + b9.i.f23668e;
    }

    private static String e(Byte[] bArr) {
        char[] cArr = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
        String str = b9.i.f23666d;
        for (Byte b10 : bArr) {
            if (b10 == null) {
                str = str + "null; ";
            } else {
                byte byteValue = b10.byteValue();
                int byteValue2 = b10.byteValue();
                if (byteValue < 0) {
                    byteValue2 += 127;
                }
                str = str + "0x" + cArr[(byteValue2 / 16) % 16] + cArr[byteValue2 % 16] + "; ";
            }
        }
        return str + b9.i.f23668e;
    }

    private static String f(Object[] objArr) {
        String obj;
        String str = b9.i.f23666d;
        for (Object obj2 : objArr) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(str);
            if (obj2 == null) {
                obj = "NULL";
            } else {
                obj = obj2.toString();
            }
            sb2.append(obj);
            sb2.append("; ");
            str = sb2.toString();
        }
        return str + b9.i.f23668e;
    }

    private static String g(short[] sArr) {
        String str = b9.i.f23666d;
        for (short s10 : sArr) {
            str = str + ((int) s10) + "; ";
        }
        return str + b9.i.f23668e;
    }

    public static String h() {
        return i(1);
    }

    private static String i(int i10) {
        if (w4.a1()) {
            return "";
        }
        StackTraceElement stackTraceElement = Thread.currentThread().getStackTrace()[i10 + 4];
        return stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName() + " Line:" + stackTraceElement.getLineNumber();
    }

    public static void k(String str, Object... objArr) {
        String str2;
        String str3;
        if (w4.a1()) {
            return;
        }
        int length = objArr.length;
        boolean z10 = true;
        int i10 = 0;
        String str4 = "";
        while (i10 < length) {
            Object obj = objArr[i10];
            if (obj instanceof float[]) {
                str2 = c((float[]) obj);
            } else if (obj instanceof byte[]) {
                str2 = a((byte[]) obj);
            } else if (obj instanceof Byte[]) {
                str2 = e((Byte[]) obj);
            } else if (obj instanceof short[]) {
                str2 = g((short[]) obj);
            } else if (obj instanceof int[]) {
                str2 = d((int[]) obj);
            } else if (obj instanceof double[]) {
                str2 = b((double[]) obj);
            } else if (obj instanceof Object[]) {
                str2 = f((Object[]) obj);
            } else if (obj != null) {
                str2 = obj.toString();
            } else {
                str2 = "NULL";
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append(str4);
            if (z10) {
                str3 = "";
            } else {
                str3 = TokenAuthenticationScheme.SCHEME_DELIMITER;
            }
            sb2.append(str3);
            sb2.append(str2);
            str4 = sb2.toString();
            i10++;
            z10 = false;
        }
        m(str, str4);
    }

    public static void l(String str) {
        m(null, str);
    }

    public static void m(String str, String str2) {
        if (w4.a1()) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            str = "SPE";
        }
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        Log.d(str, str2);
    }

    public static void n(String str) {
        o(null, str);
    }

    public static void o(String str, String str2) {
        if (w4.a1()) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            str = "SPE";
        }
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        Log.e(str, str2);
    }

    public static void j(String str, int i10) {
    }
}
