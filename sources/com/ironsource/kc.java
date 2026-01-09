package com.ironsource;

import android.util.Log;
import android.util.Pair;
import java.security.InvalidParameterException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
/* loaded from: classes4.dex */
public class kc {

    /* renamed from: e  reason: collision with root package name */
    private static final String f25032e = "EventsTracker";

    /* renamed from: a  reason: collision with root package name */
    private df f25033a;

    /* renamed from: b  reason: collision with root package name */
    private ec f25034b;

    /* renamed from: c  reason: collision with root package name */
    private wf f25035c;

    /* renamed from: d  reason: collision with root package name */
    private ExecutorService f25036d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes4.dex */
    public class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f25037a;

        a(String str) {
            this.f25037a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                gq gqVar = new gq();
                ArrayList<Pair<String, String>> d10 = kc.this.f25034b.d();
                if ("POST".equals(kc.this.f25034b.e())) {
                    gqVar = sg.b(kc.this.f25034b.b(), this.f25037a, d10);
                } else if ("GET".equals(kc.this.f25034b.e())) {
                    gqVar = sg.a(kc.this.f25034b.b(), this.f25037a, d10);
                }
                kc kcVar = kc.this;
                kcVar.a("response status code: " + gqVar.f24602a);
            } catch (Exception e10) {
                o9.d().a(e10);
            }
        }
    }

    public kc(ec ecVar, df dfVar) {
        if (ecVar != null) {
            if (ecVar.c() != null) {
                this.f25034b = ecVar;
                this.f25033a = dfVar;
                this.f25035c = ecVar.c();
                this.f25036d = Executors.newSingleThreadExecutor();
                return;
            }
            throw new InvalidParameterException("Null formatter not supported ");
        }
        throw new InvalidParameterException("Null configuration not supported ");
    }

    private void b(String str) {
        this.f25036d.submit(new a(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str) {
        if (this.f25034b.f()) {
            Log.d(f25032e, str);
        }
    }

    public void a(String str, Map<String, Object> map) {
        a(String.format(Locale.ENGLISH, "%s %s", str, map.toString()));
        if (this.f25034b.a() && !str.isEmpty()) {
            HashMap hashMap = new HashMap();
            hashMap.put("eventname", str);
            a(hashMap, this.f25033a.a());
            a(hashMap, map);
            b(this.f25035c.a(hashMap));
        }
    }

    private void a(Map<String, Object> map, Map<String, Object> map2) {
        try {
            map.putAll(map2);
        } catch (Exception e10) {
            o9.d().a(e10);
        }
    }
}
