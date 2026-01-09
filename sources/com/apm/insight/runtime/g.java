package com.apm.insight.runtime;

import android.content.Context;
import com.apm.insight.l.c;
import com.microsoft.identity.common.java.authscheme.TokenAuthenticationScheme;
import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
/* compiled from: CrashTimes.java */
/* loaded from: classes.dex */
public final class g {

    /* renamed from: a  reason: collision with root package name */
    private Context f9224a;

    /* renamed from: b  reason: collision with root package name */
    private HashMap<String, Long> f9225b;

    /* renamed from: c  reason: collision with root package name */
    private int f9226c;

    /* renamed from: d  reason: collision with root package name */
    private int f9227d;

    public g(Context context) {
        this.f9225b = null;
        this.f9226c = 50;
        this.f9227d = 100;
        this.f9224a = context;
        this.f9225b = b();
        this.f9226c = a.a(this.f9226c, "custom_event_settings", "npth_simple_setting", "crash_limit_issue");
        this.f9227d = a.a(this.f9227d, "custom_event_settings", "npth_simple_setting", "crash_limit_all");
    }

    private HashMap<String, Long> b() {
        JSONArray a10;
        File h10 = com.apm.insight.l.j.h(this.f9224a);
        HashMap<String, Long> hashMap = new HashMap<>();
        hashMap.put("time", Long.valueOf(System.currentTimeMillis()));
        try {
            a10 = com.apm.insight.l.f.a(h10.getAbsolutePath());
        } catch (IOException unused) {
        } catch (Throwable th2) {
            com.apm.insight.c.a();
            k.a(th2, "NPTH_CATCH");
        }
        if (com.apm.insight.a.a(a10)) {
            return hashMap;
        }
        Long decode = Long.decode(a10.optString(0, null));
        if (System.currentTimeMillis() - decode.longValue() > com.vungle.ads.internal.signals.b.TWENTY_FOUR_HOURS_MILLIS) {
            File g10 = com.apm.insight.l.j.g(this.f9224a);
            h10.renameTo(new File(g10, String.valueOf(System.currentTimeMillis())));
            String[] list = g10.list();
            if (list != null && list.length > 5) {
                Arrays.sort(list);
                new File(g10, list[0]).delete();
            }
            return hashMap;
        }
        hashMap.put("time", decode);
        for (int i10 = 1; i10 < a10.length(); i10++) {
            String[] split = a10.optString(i10, "").split(TokenAuthenticationScheme.SCHEME_DELIMITER);
            if (split.length == 2) {
                hashMap.put(split[0], Long.decode(split[1]));
            }
        }
        return hashMap;
    }

    public final void a() {
        HashMap<String, Long> hashMap = this.f9225b;
        Long remove = hashMap.remove("time");
        if (remove == null) {
            com.apm.insight.c.a();
            k.a(new RuntimeException("err times, no time"), "NPTH_CATCH");
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(remove);
        sb2.append('\n');
        for (Map.Entry<String, Long> entry : hashMap.entrySet()) {
            sb2.append(entry.getKey());
            sb2.append(' ');
            sb2.append(entry.getValue());
            sb2.append('\n');
        }
        try {
            com.apm.insight.l.f.a(com.apm.insight.l.j.h(this.f9224a), sb2.toString(), false);
        } catch (IOException unused) {
        }
    }

    public final boolean a(String str) {
        if (str == null) {
            str = "default";
        }
        return c.AnonymousClass1.a(this.f9225b, str, 1L).longValue() < ((long) this.f9226c) && c.AnonymousClass1.a(this.f9225b, "all", 1L).longValue() < ((long) this.f9227d);
    }
}
