package com.apm.insight.runtime;

import com.inmobi.commons.core.configs.CrashConfig;
import java.io.File;
import java.io.IOException;
import java.util.Arrays;
/* compiled from: AppAliveTrack.java */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    private static long f9208a = -30000;

    /* renamed from: b  reason: collision with root package name */
    private static File f9209b;

    public static void a(long j10) {
        if (j10 - f9208a < CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL) {
            return;
        }
        f9208a = j10;
        try {
            if (f9209b == null) {
                long currentTimeMillis = System.currentTimeMillis();
                String j11 = com.apm.insight.l.j.j(com.apm.insight.e.g());
                f9209b = new File(j11, "apminsight/TrackInfo/" + ((currentTimeMillis - (currentTimeMillis % com.vungle.ads.internal.signals.b.TWENTY_FOUR_HOURS_MILLIS)) / com.vungle.ads.internal.signals.b.TWENTY_FOUR_HOURS_MILLIS) + "/" + com.apm.insight.e.f());
            }
            com.apm.insight.l.f.a(f9209b, String.valueOf(System.currentTimeMillis()), false);
        } catch (IOException unused) {
        }
    }

    public static String a(long j10, String str) {
        try {
            String j11 = com.apm.insight.l.j.j(com.apm.insight.e.g());
            return com.apm.insight.l.f.a(new File(j11, "apminsight/TrackInfo/" + ((j10 - (j10 % com.vungle.ads.internal.signals.b.TWENTY_FOUR_HOURS_MILLIS)) / com.vungle.ads.internal.signals.b.TWENTY_FOUR_HOURS_MILLIS) + "/" + str), "\n");
        } catch (Throwable th2) {
            return th2.getMessage();
        }
    }

    public static void a() {
        File file = new File(com.apm.insight.l.j.j(com.apm.insight.e.g()), "apminsight/TrackInfo/");
        String[] list = file.list();
        if (list != null && list.length > 5) {
            Arrays.sort(list);
            for (int i10 = 0; i10 < list.length - 5; i10++) {
                com.apm.insight.l.f.a(new File(file, list[i10]));
            }
        }
    }
}
