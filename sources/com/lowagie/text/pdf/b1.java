package com.lowagie.text.pdf;

import com.microsoft.identity.common.java.cache.CacheKeyValueDelegate;
import java.util.Calendar;
import java.util.GregorianCalendar;
/* compiled from: PdfDate.java */
/* loaded from: classes4.dex */
public class b1 extends i3 {

    /* renamed from: j  reason: collision with root package name */
    private static final int[] f29343j = {1, 4, 0, 2, 2, -1, 5, 2, 0, 11, 2, 0, 12, 2, 0, 13, 2, 0};

    public b1(Calendar calendar) {
        StringBuilder sb2 = new StringBuilder("D:");
        sb2.append(A(calendar.get(1), 4));
        sb2.append(A(calendar.get(2) + 1, 2));
        sb2.append(A(calendar.get(5), 2));
        sb2.append(A(calendar.get(11), 2));
        sb2.append(A(calendar.get(12), 2));
        sb2.append(A(calendar.get(13), 2));
        int i10 = (calendar.get(15) + calendar.get(16)) / 3600000;
        if (i10 == 0) {
            sb2.append('Z');
        } else if (i10 < 0) {
            sb2.append('-');
            i10 = -i10;
        } else {
            sb2.append('+');
        }
        if (i10 != 0) {
            sb2.append(A(i10, 2));
            sb2.append('\'');
            sb2.append(A(Math.abs((calendar.get(15) + calendar.get(16)) / 60000) - (i10 * 60), 2));
            sb2.append('\'');
        }
        this.f29679d = sb2.toString();
    }

    private String A(int i10, int i11) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(i10);
        while (sb2.length() < i11) {
            sb2.insert(0, "0");
        }
        sb2.setLength(i11);
        return sb2.toString();
    }

    public static String z(String str) {
        String str2;
        if (str.startsWith("D:")) {
            str = str.substring(2);
        }
        StringBuilder sb2 = new StringBuilder();
        if (str.length() < 4) {
            return "0000";
        }
        sb2.append((CharSequence) str, 0, 4);
        String substring = str.substring(4);
        if (substring.length() < 2) {
            return sb2.toString();
        }
        sb2.append('-');
        sb2.append((CharSequence) substring, 0, 2);
        String substring2 = substring.substring(2);
        if (substring2.length() < 2) {
            return sb2.toString();
        }
        sb2.append('-');
        sb2.append((CharSequence) substring2, 0, 2);
        String substring3 = substring2.substring(2);
        if (substring3.length() < 2) {
            return sb2.toString();
        }
        sb2.append('T');
        sb2.append((CharSequence) substring3, 0, 2);
        String substring4 = substring3.substring(2);
        if (substring4.length() < 2) {
            sb2.append(":00Z");
            return sb2.toString();
        }
        sb2.append(':');
        sb2.append((CharSequence) substring4, 0, 2);
        String substring5 = substring4.substring(2);
        if (substring5.length() < 2) {
            sb2.append('Z');
            return sb2.toString();
        }
        sb2.append(':');
        sb2.append((CharSequence) substring5, 0, 2);
        String substring6 = substring5.substring(2);
        if (substring6.startsWith(CacheKeyValueDelegate.CACHE_VALUE_SEPARATOR) || substring6.startsWith("+")) {
            String substring7 = substring6.substring(0, 1);
            String substring8 = substring6.substring(1);
            if (substring8.length() >= 2) {
                String substring9 = substring8.substring(0, 2);
                if (substring8.length() > 2) {
                    String substring10 = substring8.substring(3);
                    if (substring10.length() >= 2) {
                        str2 = substring10.substring(0, 2);
                        sb2.append(substring7);
                        sb2.append(substring9);
                        sb2.append(':');
                        sb2.append(str2);
                        return sb2.toString();
                    }
                }
                str2 = "00";
                sb2.append(substring7);
                sb2.append(substring9);
                sb2.append(':');
                sb2.append(str2);
                return sb2.toString();
            }
        }
        sb2.append('Z');
        return sb2.toString();
    }

    public String y() {
        return z(this.f29679d);
    }

    public b1() {
        this(new GregorianCalendar());
    }
}
