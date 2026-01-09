package com.inmobi.media;

import android.content.Context;
import android.location.Location;
import com.inmobi.media.AbstractC0839ca;
import com.ironsource.b9;
import com.microsoft.identity.common.java.eststelemetry.SchemaConstants;
import java.util.concurrent.ConcurrentHashMap;
/* renamed from: com.inmobi.media.ca  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC0839ca {

    /* renamed from: a  reason: collision with root package name */
    public static int f22337a = Integer.MIN_VALUE;

    /* renamed from: b  reason: collision with root package name */
    public static Boolean f22338b = null;

    /* renamed from: c  reason: collision with root package name */
    public static String f22339c = null;

    /* renamed from: d  reason: collision with root package name */
    public static String f22340d = null;

    /* renamed from: e  reason: collision with root package name */
    public static String f22341e = null;

    /* renamed from: f  reason: collision with root package name */
    public static String f22342f = null;

    /* renamed from: g  reason: collision with root package name */
    public static String f22343g = null;

    /* renamed from: h  reason: collision with root package name */
    public static String f22344h = null;

    /* renamed from: i  reason: collision with root package name */
    public static int f22345i = Integer.MIN_VALUE;

    /* renamed from: j  reason: collision with root package name */
    public static String f22346j;

    /* renamed from: k  reason: collision with root package name */
    public static String f22347k;

    /* renamed from: l  reason: collision with root package name */
    public static String f22348l;

    /* renamed from: m  reason: collision with root package name */
    public static String f22349m;

    /* renamed from: n  reason: collision with root package name */
    public static Location f22350n;

    public static void a(final boolean z10) {
        f22338b = Boolean.valueOf(z10);
        final Context d10 = Kb.d();
        if (d10 != null) {
            Kb.a(new Runnable() { // from class: af.b5
                @Override // java.lang.Runnable
                public final void run() {
                    AbstractC0839ca.a(d10, z10);
                }
            });
        }
    }

    public static Location b() {
        Location location = f22350n;
        if (location != null) {
            return location;
        }
        Context d10 = Kb.d();
        Location location2 = null;
        if (d10 == null) {
            return null;
        }
        ConcurrentHashMap concurrentHashMap = C0865e6.f22431b;
        C0865e6 a10 = AbstractC0850d6.a(d10, "user_info_store");
        kotlin.jvm.internal.r.g("user_location", b9.h.W);
        String string = a10.f22432a.getString("user_location", null);
        if (string == null) {
            return null;
        }
        Location location3 = new Location("");
        try {
            String[] strArr = (String[]) new kotlin.text.h(SchemaConstants.SEPARATOR_COMMA).d(string, 0).toArray(new String[0]);
            location3.setLatitude(Double.parseDouble(strArr[0]));
            location3.setLongitude(Double.parseDouble(strArr[1]));
            location3.setAccuracy(Float.parseFloat(strArr[2]));
            location3.setTime(Long.parseLong(strArr[3]));
            location2 = location3;
        } catch (ArrayIndexOutOfBoundsException | NumberFormatException unused) {
        }
        f22350n = location2;
        return location2;
    }

    public static boolean c() {
        Boolean bool = f22338b;
        if (bool != null) {
            return bool.booleanValue();
        }
        Context d10 = Kb.d();
        if (d10 != null) {
            ConcurrentHashMap concurrentHashMap = C0865e6.f22431b;
            C0865e6 a10 = AbstractC0850d6.a(d10, "user_info_store");
            kotlin.jvm.internal.r.g("user_age_restricted", b9.h.W);
            f22338b = Boolean.valueOf(a10.f22432a.getBoolean("user_age_restricted", false));
        }
        Boolean bool2 = f22338b;
        if (bool2 == null) {
            return false;
        }
        return bool2.booleanValue();
    }

    public static final void a(Context it2, boolean z10) {
        kotlin.jvm.internal.r.g(it2, "$it");
        ConcurrentHashMap concurrentHashMap = C0865e6.f22431b;
        C0865e6.a(AbstractC0850d6.a(it2, "user_info_store"), "user_age_restricted", z10, false, 4, (Object) null);
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x029e  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x02ba  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x02e3  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0301  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x030c  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x032a  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0335  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0353  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x035e  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x037c  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0387  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x03a5  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x03b1  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x03b4  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x013e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.HashMap a() {
        /*
            Method dump skipped, instructions count: 957
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.AbstractC0839ca.a():java.util.HashMap");
    }
}
