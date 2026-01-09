package com.zendesk.service;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.a;
import com.google.gson.stream.b;
import com.zendesk.logger.Logger;
import java.text.ParseException;
import java.text.ParsePosition;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.TimeZone;
/* loaded from: classes5.dex */
public class ZendeskDateTypeAdapter extends TypeAdapter<Date> {

    /* renamed from: a  reason: collision with root package name */
    private static final TimeZone f41245a = TimeZone.getTimeZone("UTC");

    private boolean a(String str, int i10, char c10) {
        if (i10 < str.length() && str.charAt(i10) == c10) {
            return true;
        }
        return false;
    }

    private String b(Date date) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar(f41245a, Locale.US);
        gregorianCalendar.setTime(date);
        StringBuilder sb2 = new StringBuilder(21);
        d(sb2, gregorianCalendar.get(1), 4);
        sb2.append('-');
        d(sb2, gregorianCalendar.get(2) + 1, 2);
        sb2.append('-');
        d(sb2, gregorianCalendar.get(5), 2);
        sb2.append('T');
        d(sb2, gregorianCalendar.get(11), 2);
        sb2.append(':');
        d(sb2, gregorianCalendar.get(12), 2);
        sb2.append(':');
        d(sb2, gregorianCalendar.get(13), 2);
        sb2.append('Z');
        return sb2.toString();
    }

    private static int c(String str, int i10) {
        while (i10 < str.length()) {
            char charAt = str.charAt(i10);
            if (charAt >= '0' && charAt <= '9') {
                i10++;
            } else {
                return i10;
            }
        }
        return str.length();
    }

    private void d(StringBuilder sb2, int i10, int i11) {
        String num = Integer.toString(i10);
        for (int length = i11 - num.length(); length > 0; length--) {
            sb2.append('0');
        }
        sb2.append(num);
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00d1 A[Catch: IndexOutOfBoundsException -> 0x012c, TryCatch #0 {IndexOutOfBoundsException -> 0x012c, blocks: (B:3:0x0008, B:5:0x001a, B:6:0x001c, B:8:0x0028, B:9:0x002a, B:11:0x0039, B:13:0x003f, B:17:0x0052, B:19:0x0062, B:20:0x0064, B:22:0x0070, B:23:0x0072, B:25:0x0078, B:30:0x0084, B:35:0x0093, B:37:0x009b, B:48:0x00cb, B:50:0x00d1, B:52:0x00d7, B:54:0x010a, B:55:0x0123, B:56:0x0124, B:57:0x012b, B:41:0x00b3, B:42:0x00b6), top: B:69:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0124 A[Catch: IndexOutOfBoundsException -> 0x012c, TryCatch #0 {IndexOutOfBoundsException -> 0x012c, blocks: (B:3:0x0008, B:5:0x001a, B:6:0x001c, B:8:0x0028, B:9:0x002a, B:11:0x0039, B:13:0x003f, B:17:0x0052, B:19:0x0062, B:20:0x0064, B:22:0x0070, B:23:0x0072, B:25:0x0078, B:30:0x0084, B:35:0x0093, B:37:0x009b, B:48:0x00cb, B:50:0x00d1, B:52:0x00d7, B:54:0x010a, B:55:0x0123, B:56:0x0124, B:57:0x012b, B:41:0x00b3, B:42:0x00b6), top: B:69:0x0008 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.util.Date e(java.lang.String r19, java.text.ParsePosition r20) {
        /*
            Method dump skipped, instructions count: 405
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zendesk.service.ZendeskDateTypeAdapter.e(java.lang.String, java.text.ParsePosition):java.util.Date");
    }

    private int f(String str, int i10, int i11) {
        int i12;
        int i13;
        if (i10 >= 0 && i11 <= str.length() && i10 <= i11) {
            if (i10 < i11) {
                i13 = i10 + 1;
                int digit = Character.digit(str.charAt(i10), 10);
                if (digit >= 0) {
                    i12 = -digit;
                } else {
                    throw new NumberFormatException("Invalid number: " + str.substring(i10, i11));
                }
            } else {
                i12 = 0;
                i13 = i10;
            }
            while (i13 < i11) {
                int i14 = i13 + 1;
                int digit2 = Character.digit(str.charAt(i13), 10);
                if (digit2 >= 0) {
                    i12 = (i12 * 10) - digit2;
                    i13 = i14;
                } else {
                    throw new NumberFormatException("Invalid number: " + str.substring(i10, i11));
                }
            }
            return -i12;
        }
        throw new NumberFormatException(str);
    }

    @Override // com.google.gson.TypeAdapter
    /* renamed from: g */
    public Date read(a aVar) {
        if (aVar.peek() == JsonToken.NULL) {
            aVar.nextNull();
            return null;
        }
        String nextString = aVar.nextString();
        try {
            return e(nextString, new ParsePosition(0));
        } catch (ParseException e10) {
            Logger.d("ZendeskDateTypeAdapter", String.format(Locale.US, "Failed to parse Date from: %s", nextString), e10, new Object[0]);
            return null;
        }
    }

    @Override // com.google.gson.TypeAdapter
    /* renamed from: h */
    public void write(b bVar, Date date) {
        if (date == null) {
            bVar.x();
        } else {
            bVar.I0(b(date));
        }
    }
}
