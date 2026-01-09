package hl;

import com.microsoft.identity.common.java.telemetry.TelemetryEventStrings;
/* compiled from: StringOps.kt */
/* loaded from: classes5.dex */
public final class t0 {

    /* renamed from: a  reason: collision with root package name */
    private static final String[] f44637a;

    /* renamed from: b  reason: collision with root package name */
    private static final byte[] f44638b;

    static {
        String[] strArr = new String[93];
        for (int i10 = 0; i10 < 32; i10++) {
            strArr[i10] = "\\u" + e(i10 >> 12) + e(i10 >> 8) + e(i10 >> 4) + e(i10);
        }
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
        f44637a = strArr;
        byte[] bArr = new byte[93];
        for (int i11 = 0; i11 < 32; i11++) {
            bArr[i11] = 1;
        }
        bArr[34] = 34;
        bArr[92] = 92;
        bArr[9] = 116;
        bArr[8] = 98;
        bArr[10] = 110;
        bArr[13] = 114;
        bArr[12] = 102;
        f44638b = bArr;
    }

    public static final byte[] a() {
        return f44638b;
    }

    public static final String[] b() {
        return f44637a;
    }

    public static final void c(StringBuilder sb2, String value) {
        kotlin.jvm.internal.r.g(sb2, "<this>");
        kotlin.jvm.internal.r.g(value, "value");
        sb2.append('\"');
        int length = value.length();
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            char charAt = value.charAt(i11);
            String[] strArr = f44637a;
            if (charAt < strArr.length && strArr[charAt] != null) {
                sb2.append((CharSequence) value, i10, i11);
                sb2.append(strArr[charAt]);
                i10 = i11 + 1;
            }
        }
        if (i10 != 0) {
            sb2.append((CharSequence) value, i10, value.length());
        } else {
            sb2.append(value);
        }
        sb2.append('\"');
    }

    public static final Boolean d(String str) {
        boolean x10;
        boolean x11;
        kotlin.jvm.internal.r.g(str, "<this>");
        x10 = kotlin.text.u.x(str, "true", true);
        if (!x10) {
            x11 = kotlin.text.u.x(str, TelemetryEventStrings.Value.FALSE, true);
            if (x11) {
                return Boolean.FALSE;
            }
            return null;
        }
        return Boolean.TRUE;
    }

    private static final char e(int i10) {
        int i11;
        int i12 = i10 & 15;
        if (i12 < 10) {
            i11 = i12 + 48;
        } else {
            i11 = (i12 - 10) + 97;
        }
        return (char) i11;
    }
}
