package com.inmobi.media;

import com.inmobi.media.C1109v1;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;
/* renamed from: com.inmobi.media.v1  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1109v1 {

    /* renamed from: a  reason: collision with root package name */
    public final kotlin.jvm.internal.s f23040a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f23041b;

    /* renamed from: c  reason: collision with root package name */
    public volatile Object f23042c;

    /* renamed from: d  reason: collision with root package name */
    public final AtomicBoolean f23043d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f23044e;

    public /* synthetic */ C1109v1(Integer num, jk.a aVar, boolean z10, int i10) {
        this((Object) num, aVar, (i10 & 4) != 0 ? false : z10, false);
    }

    public final void a() {
        if (this.f23043d.compareAndSet(false, true)) {
            this.f23044e = true;
            ((ScheduledThreadPoolExecutor) AbstractC0983m4.f22706b.getValue()).submit(new Runnable() { // from class: af.f7
                @Override // java.lang.Runnable
                public final void run() {
                    C1109v1.a(C1109v1.this);
                }
            });
        }
    }

    public final Object getValue(Object obj, pk.j property) {
        kotlin.jvm.internal.r.g(property, "property");
        if (this.f23041b || !this.f23044e) {
            a();
        }
        return this.f23042c;
    }

    public C1109v1(Object obj, jk.a refreshLogic, boolean z10, boolean z11) {
        kotlin.jvm.internal.r.g(refreshLogic, "refreshLogic");
        this.f23040a = (kotlin.jvm.internal.s) refreshLogic;
        this.f23041b = z10;
        this.f23042c = obj;
        this.f23043d = new AtomicBoolean(false);
        if (z11) {
            a();
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [kotlin.jvm.internal.s, jk.a] */
    public static final void a(C1109v1 this$0) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        try {
            this$0.f23042c = this$0.f23040a.invoke();
        } catch (Exception unused) {
        } catch (Throwable th2) {
            this$0.f23043d.set(false);
            throw th2;
        }
        this$0.f23043d.set(false);
    }
}
