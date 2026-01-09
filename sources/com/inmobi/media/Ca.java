package com.inmobi.media;

import android.content.Context;
import com.box.androidsdk.content.models.BoxEvent;
import com.inmobi.media.Ca;
import com.ironsource.da;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.NoWhenBranchMatchedException;
import org.json.JSONArray;
import org.json.JSONObject;
import xj.p;
/* loaded from: classes4.dex */
public final class Ca {

    /* renamed from: a  reason: collision with root package name */
    public final Context f21360a;

    /* renamed from: b  reason: collision with root package name */
    public final long f21361b;

    /* renamed from: c  reason: collision with root package name */
    public final int f21362c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f21363d;

    /* renamed from: e  reason: collision with root package name */
    public final D6 f21364e;

    /* renamed from: f  reason: collision with root package name */
    public final Fb f21365f;

    /* renamed from: g  reason: collision with root package name */
    public final List f21366g;

    /* renamed from: h  reason: collision with root package name */
    public final ConcurrentHashMap f21367h;

    /* renamed from: i  reason: collision with root package name */
    public final AtomicBoolean f21368i;

    /* renamed from: j  reason: collision with root package name */
    public String f21369j;

    /* renamed from: k  reason: collision with root package name */
    public final AtomicInteger f21370k;

    public Ca(Context context, double d10, B6 logLevel, long j10, int i10, boolean z10) {
        kotlin.jvm.internal.r.g(context, "context");
        kotlin.jvm.internal.r.g(logLevel, "logLevel");
        this.f21360a = context;
        this.f21361b = j10;
        this.f21362c = i10;
        this.f21363d = z10;
        this.f21364e = new D6(logLevel);
        this.f21365f = new Fb(d10);
        this.f21366g = Collections.synchronizedList(new ArrayList());
        this.f21367h = new ConcurrentHashMap();
        this.f21368i = new AtomicBoolean(false);
        this.f21369j = "";
        this.f21370k = new AtomicInteger(0);
    }

    public final void a(final B6 logLevel, String tag, String message) {
        kotlin.jvm.internal.r.g(logLevel, "logLevel");
        kotlin.jvm.internal.r.g(tag, "tag");
        kotlin.jvm.internal.r.g(message, "message");
        if (this.f21368i.get()) {
            return;
        }
        SimpleDateFormat simpleDateFormat = E6.f21439a;
        kotlin.jvm.internal.r.g(logLevel, "logLevel");
        kotlin.jvm.internal.r.g(tag, "tag");
        kotlin.jvm.internal.r.g(message, "message");
        final JSONObject jSONObject = new JSONObject();
        jSONObject.put("scope", logLevel.name());
        jSONObject.put(da.a.f23979d, E6.f21439a.format(new Date()));
        jSONObject.put("tag", tag);
        jSONObject.put("data", message);
        ScheduledExecutorService scheduledExecutorService = M6.f21708a;
        Runnable runnable = new Runnable() { // from class: af.i
            @Override // java.lang.Runnable
            public final void run() {
                Ca.a(Ca.this, logLevel, jSONObject);
            }
        };
        kotlin.jvm.internal.r.g(runnable, "runnable");
        M6.f21708a.submit(runnable);
    }

    public final void b() {
        Objects.toString(this.f21368i);
        if ((this.f21363d || this.f21365f.a()) && !this.f21368i.getAndSet(true)) {
            ScheduledExecutorService scheduledExecutorService = M6.f21708a;
            Runnable runnable = new Runnable() { // from class: af.j
                @Override // java.lang.Runnable
                public final void run() {
                    Ca.b(Ca.this);
                }
            };
            kotlin.jvm.internal.r.g(runnable, "runnable");
            M6.f21708a.submit(runnable);
        }
    }

    public final String c() {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        synchronized (this.f21367h) {
            for (Map.Entry entry : this.f21367h.entrySet()) {
                jSONObject2.put((String) entry.getKey(), entry.getValue());
            }
            xj.e0 e0Var = xj.e0.f54843a;
        }
        jSONObject.put("vitals", jSONObject2);
        jSONObject.put("log", d());
        String jSONObject3 = jSONObject.toString();
        kotlin.jvm.internal.r.f(jSONObject3, "toString(...)");
        return jSONObject3;
    }

    public final JSONArray d() {
        JSONArray jSONArray = new JSONArray();
        List logData = this.f21366g;
        kotlin.jvm.internal.r.f(logData, "logData");
        synchronized (logData) {
            List<JSONObject> logData2 = this.f21366g;
            kotlin.jvm.internal.r.f(logData2, "logData");
            for (JSONObject jSONObject : logData2) {
                jSONArray.put(jSONObject);
            }
            xj.e0 e0Var = xj.e0.f54843a;
        }
        return jSONArray;
    }

    public static final void b(Ca this$0) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        Objects.toString(this$0.f21368i);
        ScheduledExecutorService scheduledExecutorService = M6.f21708a;
        if (xj.p.e(L6.a(new Ba(this$0, true))) != null) {
            try {
                xj.p.b(xj.e0.f54843a);
            } catch (Throwable th2) {
                p.a aVar = xj.p.f54856b;
                xj.p.b(xj.q.a(th2));
            }
        }
    }

    public static final void a(Ca this$0, B6 eventLogLevel, JSONObject data) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        kotlin.jvm.internal.r.g(eventLogLevel, "$logLevel");
        kotlin.jvm.internal.r.g(data, "$data");
        try {
            D6 d62 = this$0.f21364e;
            d62.getClass();
            kotlin.jvm.internal.r.g(eventLogLevel, "eventLogLevel");
            int ordinal = d62.f21384a.ordinal();
            boolean z10 = true;
            if (ordinal != 0) {
                if (ordinal != 1) {
                    if (ordinal != 2) {
                        if (ordinal != 3) {
                            throw new NoWhenBranchMatchedException();
                        }
                        if (eventLogLevel == B6.f21330d) {
                        }
                        z10 = false;
                    } else if (eventLogLevel != B6.f21329c) {
                        if (eventLogLevel == B6.f21330d) {
                        }
                        z10 = false;
                    }
                } else if (eventLogLevel != B6.f21328b) {
                    if (eventLogLevel != B6.f21329c) {
                        if (eventLogLevel == B6.f21330d) {
                        }
                        z10 = false;
                    }
                }
            }
            if (z10) {
                this$0.f21366g.add(data);
            }
        } catch (Exception e10) {
            this$0.getClass();
            C1127w5 c1127w5 = C1127w5.f23075a;
            C1127w5.f23078d.a(AbstractC0834c5.a(e10, BoxEvent.TYPE));
        }
    }

    public final void a() {
        Objects.toString(this.f21368i);
        if ((this.f21363d || this.f21365f.a()) && !this.f21368i.get()) {
            ScheduledExecutorService scheduledExecutorService = M6.f21708a;
            Runnable runnable = new Runnable() { // from class: af.k
                @Override // java.lang.Runnable
                public final void run() {
                    Ca.a(Ca.this);
                }
            };
            kotlin.jvm.internal.r.g(runnable, "runnable");
            M6.f21708a.submit(runnable);
        }
    }

    public static final void a(Ca this$0) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        this$0.f21370k.getAndIncrement();
        Objects.toString(this$0.f21368i);
        ScheduledExecutorService scheduledExecutorService = M6.f21708a;
        if (xj.p.e(L6.a(new Ba(this$0, false))) != null) {
            try {
                xj.p.b(xj.e0.f54843a);
            } catch (Throwable th2) {
                p.a aVar = xj.p.f54856b;
                xj.p.b(xj.q.a(th2));
            }
        }
    }
}
