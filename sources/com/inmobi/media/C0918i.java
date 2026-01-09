package com.inmobi.media;

import com.microsoft.identity.common.java.eststelemetry.SchemaConstants;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
/* renamed from: com.inmobi.media.i  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0918i {

    /* renamed from: b  reason: collision with root package name */
    public int f22544b;

    /* renamed from: c  reason: collision with root package name */
    public String f22545c;

    /* renamed from: d  reason: collision with root package name */
    public String f22546d;

    /* renamed from: g  reason: collision with root package name */
    public long f22549g;

    /* renamed from: h  reason: collision with root package name */
    public long f22550h;

    /* renamed from: a  reason: collision with root package name */
    public final int f22543a = new Random().nextInt() & Integer.MAX_VALUE;

    /* renamed from: e  reason: collision with root package name */
    public final long f22547e = System.currentTimeMillis();

    /* renamed from: f  reason: collision with root package name */
    public final long f22548f = System.currentTimeMillis();

    public final C0918i a(String url, String locationOnDisk, C0988m9 response, int i10, long j10) {
        List list;
        boolean z10;
        boolean z11;
        long j11;
        long j12;
        long j13;
        long j14;
        List C0;
        String[] strArr;
        int i11;
        int i12;
        long j15;
        boolean K;
        boolean K2;
        kotlin.jvm.internal.r.g(url, "url");
        kotlin.jvm.internal.r.g(locationOnDisk, "locationOnDisk");
        kotlin.jvm.internal.r.g(response, "response");
        Map map = response.f22722e;
        long currentTimeMillis = System.currentTimeMillis();
        List list2 = map != null ? (List) map.get("Date") : null;
        int i13 = 0;
        long a10 = (list2 == null || list2.isEmpty()) ? 0L : a((String) list2.get(0));
        List list3 = map != null ? (List) map.get("Cache-Control") : null;
        if (list3 == null || list3.isEmpty()) {
            list = null;
            z10 = false;
            z11 = false;
            j11 = 0;
            j12 = 0;
        } else {
            C0 = kotlin.text.x.C0((String) list3.get(0), new String[]{SchemaConstants.SEPARATOR_COMMA}, false, 0, 6, null);
            String[] strArr2 = (String[]) C0.toArray(new String[0]);
            int length = strArr2.length;
            int i14 = 0;
            z11 = false;
            long j16 = 0;
            j11 = 0;
            while (true) {
                int i15 = 1;
                if (i14 >= length) {
                    break;
                }
                String str = strArr2[i14];
                int i16 = i13;
                int length2 = str.length() - 1;
                while (true) {
                    if (i13 > length2) {
                        strArr = strArr2;
                        i11 = i15;
                        break;
                    }
                    strArr = strArr2;
                    boolean z12 = kotlin.jvm.internal.r.i(str.charAt(i16 == 0 ? i13 : length2), 32) <= 0;
                    if (i16 == 0) {
                        if (z12) {
                            i13++;
                        } else {
                            strArr2 = strArr;
                            i15 = 1;
                            i16 = 1;
                        }
                    } else if (!z12) {
                        i11 = 1;
                        break;
                    } else {
                        length2--;
                    }
                    strArr2 = strArr;
                    i15 = 1;
                }
                String a11 = AbstractC0926i7.a(length2, i11, str, i13);
                if (!kotlin.jvm.internal.r.b("no-cache", a11) && !kotlin.jvm.internal.r.b("no-store", a11)) {
                    K = kotlin.text.u.K(a11, "max-age=", false, 2, null);
                    if (!K) {
                        i12 = length;
                        j15 = j16;
                        K2 = kotlin.text.u.K(a11, "stale-while-revalidate=", false, 2, null);
                        if (K2) {
                            try {
                                String substring = a11.substring(23);
                                kotlin.jvm.internal.r.f(substring, "this as java.lang.String).substring(startIndex)");
                                j11 = Long.parseLong(substring);
                            } catch (Exception unused) {
                                kotlin.jvm.internal.r.f("j", "access$getTAG$cp(...)");
                            }
                        } else if (kotlin.jvm.internal.r.b("must-revalidate", a11) || kotlin.jvm.internal.r.b("proxy-revalidate", a11)) {
                            z11 = true;
                        }
                        i14++;
                        strArr2 = strArr;
                        length = i12;
                        j16 = j15;
                        i13 = 0;
                    } else {
                        try {
                            String substring2 = a11.substring(8);
                            kotlin.jvm.internal.r.f(substring2, "this as java.lang.String).substring(startIndex)");
                            j16 = Long.parseLong(substring2);
                        } catch (Exception unused2) {
                            kotlin.jvm.internal.r.f("j", "access$getTAG$cp(...)");
                        }
                    }
                }
                i12 = length;
                j15 = j16;
                i14++;
                strArr2 = strArr;
                length = i12;
                j16 = j15;
                i13 = 0;
            }
            j12 = j16;
            list = null;
            z10 = true;
        }
        List list4 = map != null ? (List) map.get("Expires") : list;
        long a12 = (list4 == null || list4.isEmpty()) ? 0L : a((String) list4.get(0));
        if (z10) {
            long j17 = 1000;
            j14 = (j12 * j17) + currentTimeMillis;
            if (!z11) {
                j13 = j14;
                j14 = (j11 * j17) + j14;
            }
            j13 = j14;
        } else if (1 > a10 || a10 > a12) {
            j13 = 0;
            j14 = 0;
        } else {
            j14 = (a12 - a10) + currentTimeMillis;
            j13 = j14;
        }
        this.f22545c = url;
        this.f22546d = locationOnDisk;
        this.f22544b = i10;
        long j18 = (1000 * j10) + currentTimeMillis;
        this.f22549g = j18;
        this.f22550h = j13;
        this.f22549g = Math.min(j18, j14);
        return this;
    }

    public static long a(String str) {
        try {
            Date parse = new SimpleDateFormat("EEE,dd MMM yyyy HH:mm:ss z", Locale.ENGLISH).parse(str);
            if (parse != null) {
                return parse.getTime();
            }
            return 0L;
        } catch (ParseException e10) {
            C1127w5 c1127w5 = C1127w5.f23075a;
            C0846d2 event = new C0846d2(e10);
            kotlin.jvm.internal.r.g(event, "event");
            C1127w5.f23078d.a(event);
            return 0L;
        }
    }
}
