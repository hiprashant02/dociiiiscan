package com.inmobi.media;

import android.content.Context;
import com.inmobi.media.G6;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
/* loaded from: classes4.dex */
public final class G6 {

    /* renamed from: a  reason: collision with root package name */
    public final String f21513a;

    /* renamed from: b  reason: collision with root package name */
    public final long f21514b;

    /* renamed from: c  reason: collision with root package name */
    public final long f21515c;

    /* renamed from: d  reason: collision with root package name */
    public final int f21516d;

    /* renamed from: e  reason: collision with root package name */
    public final int f21517e;

    /* renamed from: f  reason: collision with root package name */
    public final WeakReference f21518f;

    /* renamed from: g  reason: collision with root package name */
    public final AtomicBoolean f21519g;

    public G6(Context context, String url, long j10, long j11, int i10, int i11) {
        kotlin.jvm.internal.r.g(context, "context");
        kotlin.jvm.internal.r.g(url, "url");
        this.f21513a = url;
        this.f21514b = j10;
        this.f21515c = j11;
        this.f21516d = i10;
        this.f21517e = i11;
        this.f21518f = new WeakReference(context);
        this.f21519g = new AtomicBoolean(false);
        a();
    }

    public final void a() {
        final Context context = (Context) this.f21518f.get();
        if (context != null) {
            ScheduledExecutorService scheduledExecutorService = M6.f21708a;
            Runnable runnable = new Runnable() { // from class: af.g0
                @Override // java.lang.Runnable
                public final void run() {
                    G6.a(G6.this, context);
                }
            };
            kotlin.jvm.internal.r.g(runnable, "runnable");
            M6.f21708a.submit(runnable);
        }
    }

    public static final void a(G6 this$0, Context context) {
        List<Object> H;
        kotlin.jvm.internal.r.g(this$0, "this$0");
        kotlin.jvm.internal.r.g(context, "$context");
        if (this$0.f21519g.get()) {
            return;
        }
        kotlin.jvm.internal.r.g(context, "context");
        if (!this$0.f21519g.get()) {
            int a10 = R1.a((R1) Db.d());
            A6 d10 = Db.d();
            d10.getClass();
            ArrayList a11 = R1.a(d10, "hasLoggerFinished=1", null, null, null, null, Integer.valueOf(a10), 30);
            F6 action = new F6(this$0, context);
            kotlin.jvm.internal.r.g(a11, "<this>");
            kotlin.jvm.internal.r.g(action, "action");
            H = yj.z.H(a11);
            for (Object obj : H) {
                action.invoke(obj);
            }
        }
        ScheduledExecutorService scheduledExecutorService = M6.f21708a;
        L6.a(Db.d(), Calendar.getInstance().getTimeInMillis() - this$0.f21515c, this$0.f21517e);
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x00c0, code lost:
        r13 = yj.n.L(r13);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(final android.content.Context r13, final java.lang.String r14, com.inmobi.media.C1170z6 r15) {
        /*
            Method dump skipped, instructions count: 276
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.G6.a(android.content.Context, java.lang.String, com.inmobi.media.z6):void");
    }

    public static final void a(G6 this$0, Context context, String url, C1170z6 updatedData) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        kotlin.jvm.internal.r.g(context, "$context");
        kotlin.jvm.internal.r.g(url, "$url");
        kotlin.jvm.internal.r.g(updatedData, "$updatedData");
        this$0.a(context, url, updatedData);
    }
}
