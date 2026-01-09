package com.inmobi.media;

import com.inmobi.media.E5;
import com.ironsource.b9;
import com.ironsource.da;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ScheduledExecutorService;
import org.json.JSONArray;
import org.json.JSONObject;
import xj.p;
/* loaded from: classes4.dex */
public final class E5 {

    /* renamed from: a  reason: collision with root package name */
    public final long f21438a;

    public E5(long j10) {
        this.f21438a = j10;
    }

    public final void a(final String message, final String exitData, final int i10, final long j10) {
        kotlin.jvm.internal.r.g(message, "message");
        kotlin.jvm.internal.r.g(exitData, "exitData");
        ScheduledExecutorService scheduledExecutorService = M6.f21708a;
        Runnable runnable = new Runnable() { // from class: af.v
            @Override // java.lang.Runnable
            public final void run() {
                E5.a(E5.this, j10, message, i10, exitData);
            }
        };
        kotlin.jvm.internal.r.g(runnable, "runnable");
        M6.f21708a.submit(runnable);
    }

    public static final void a(E5 e52, long j10, String message, int i10, String exitData) {
        List<Object> H;
        List<Object> H2;
        Object b10;
        E5 this$0 = e52;
        long j11 = j10;
        kotlin.jvm.internal.r.g(this$0, "this$0");
        kotlin.jvm.internal.r.g(message, "$message");
        kotlin.jvm.internal.r.g(exitData, "$exitData");
        ArrayList arrayList = new ArrayList();
        CopyOnWriteArrayList copyOnWriteArrayList = AbstractC0939j5.f22608a;
        ArrayList arrayList2 = new ArrayList();
        C5 c52 = new C5();
        ArrayList arrayList3 = new ArrayList();
        A6 d10 = Db.d();
        ArrayList a10 = R1.a(d10, "hasLoggerFinished=0", null, null, null, null, Integer.valueOf(R1.a((R1) d10)), 30);
        B5 action = new B5(c52, arrayList3);
        kotlin.jvm.internal.r.g(a10, "<this>");
        kotlin.jvm.internal.r.g(action, "action");
        H = yj.z.H(a10);
        for (Object obj : H) {
            action.invoke(obj);
        }
        C0909h5 action2 = new C0909h5(arrayList2);
        kotlin.jvm.internal.r.g(arrayList3, "<this>");
        kotlin.jvm.internal.r.g(action2, "action");
        H2 = yj.z.H(arrayList3);
        for (Object obj2 : H2) {
            action2.invoke(obj2);
        }
        arrayList.addAll(arrayList2);
        Iterator it2 = arrayList.iterator();
        kotlin.jvm.internal.r.f(it2, "iterator(...)");
        while (it2.hasNext()) {
            Object next = it2.next();
            kotlin.jvm.internal.r.f(next, "next(...)");
            H5 h52 = (H5) next;
            e52.getClass();
            long j12 = h52.f21535a.f21383c.f23157b;
            if (j11 >= j12 && j11 - j12 <= this$0.f21438a) {
                String message2 = "Message - " + message + ", Reason - " + i10 + ", Timestamp - " + j11 + ", Data - " + exitData;
                kotlin.jvm.internal.r.g("IncompleteLogFinalizer", "tag");
                kotlin.jvm.internal.r.g(message2, "message");
                try {
                    JSONArray jSONArray = h52.f21535a.f21382b;
                    B6 logLevel = B6.f21329c;
                    SimpleDateFormat simpleDateFormat = E6.f21439a;
                    kotlin.jvm.internal.r.g(logLevel, "logLevel");
                    kotlin.jvm.internal.r.g("IncompleteLogFinalizer", "tag");
                    kotlin.jvm.internal.r.g(message2, "message");
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("scope", "ERROR");
                    jSONObject.put(da.a.f23979d, E6.f21439a.format(new Date()));
                    jSONObject.put("tag", "IncompleteLogFinalizer");
                    jSONObject.put("data", message2);
                    jSONArray.put(jSONObject);
                } catch (Exception unused) {
                }
                String value = String.valueOf(i10);
                kotlin.jvm.internal.r.g("IncompleteLogFinalizer", "tag");
                kotlin.jvm.internal.r.g("exitReason", b9.h.W);
                kotlin.jvm.internal.r.g(value, "value");
                try {
                    h52.f21535a.f21381a.put("exitReason", value);
                } catch (Exception unused2) {
                }
                kotlin.jvm.internal.r.g("IncompleteLogFinalizer", "tag");
                try {
                    p.a aVar = xj.p.f54856b;
                    JSONObject jSONObject2 = h52.f21535a.f21381a;
                    kotlin.jvm.internal.r.g(jSONObject2, "<this>");
                    if (!kotlin.jvm.internal.r.b(jSONObject2.toString(), "{}") && !AbstractC1152y2.a(h52.f21535a.f21382b)) {
                        ScheduledExecutorService scheduledExecutorService = M6.f21708a;
                        L6.a(new G5(h52));
                    }
                    b10 = xj.p.b(xj.e0.f54843a);
                } catch (Throwable th2) {
                    p.a aVar2 = xj.p.f54856b;
                    b10 = xj.p.b(xj.q.a(th2));
                }
                Throwable e10 = xj.p.e(b10);
                if (e10 != null) {
                    try {
                        C0846d2 event = new C0846d2(e10);
                        C1127w5 c1127w5 = C1127w5.f23075a;
                        kotlin.jvm.internal.r.g(event, "event");
                        C1127w5.f23078d.a(event);
                        ScheduledExecutorService scheduledExecutorService2 = M6.f21708a;
                        Object b11 = xj.p.b(xj.p.a(L6.a(new F5(h52))));
                        Throwable e11 = xj.p.e(b11);
                        if (e11 != null) {
                            C0846d2 event2 = new C0846d2(e11);
                            C1127w5 c1127w52 = C1127w5.f23075a;
                            kotlin.jvm.internal.r.g(event2, "event");
                            C1127w5.f23078d.a(event2);
                            b11 = xj.p.b(xj.e0.f54843a);
                        }
                        xj.p.b(xj.p.a(b11));
                    } catch (Throwable th3) {
                        p.a aVar3 = xj.p.f54856b;
                        xj.p.b(xj.q.a(th3));
                    }
                }
            }
            this$0 = e52;
            j11 = j10;
        }
    }
}
