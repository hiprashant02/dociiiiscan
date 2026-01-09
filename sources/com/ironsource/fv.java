package com.ironsource;

import com.ironsource.ut;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
/* loaded from: classes4.dex */
public final class fv implements ip {

    /* renamed from: a */
    private final o1 f24420a;

    /* renamed from: b */
    private final Runnable f24421b;

    /* renamed from: c */
    private final long f24422c;

    /* renamed from: d */
    private final List<hp> f24423d;

    /* renamed from: e */
    private final ut f24424e;

    /* JADX WARN: Multi-variable type inference failed */
    public fv(o1 adTools, Runnable task, long j10, List<? extends hp> pauseTriggers) {
        kotlin.jvm.internal.r.g(adTools, "adTools");
        kotlin.jvm.internal.r.g(task, "task");
        kotlin.jvm.internal.r.g(pauseTriggers, "pauseTriggers");
        this.f24420a = adTools;
        this.f24421b = task;
        this.f24422c = j10;
        this.f24423d = pauseTriggers;
        this.f24424e = new ut(adTools.a(), new fy(this), j10);
        for (hp hpVar : pauseTriggers) {
            hpVar.a(this);
            if (hpVar.d()) {
                a(hpVar.b());
            }
        }
        if (a()) {
            ut.a b10 = this.f24424e.b();
            List<hp> list = this.f24423d;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((hp) obj).d()) {
                    arrayList.add(obj);
                }
            }
            Iterator it2 = arrayList.iterator();
            if (!it2.hasNext()) {
                throw new NoSuchElementException();
            }
            Object next = it2.next();
            if (!it2.hasNext()) {
                a(((hp) next).b(), b10);
            }
            long c10 = ((hp) next).c();
            do {
                Object next2 = it2.next();
                long c11 = ((hp) next2).c();
                if (c10 > c11) {
                    next = next2;
                    c10 = c11;
                }
            } while (it2.hasNext());
            a(((hp) next).b(), b10);
        }
    }

    public static final void a(fv this$0) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        for (hp hpVar : this$0.f24423d) {
            hpVar.a((ip) null);
        }
        this$0.f24424e.b();
    }

    private final void b() {
        c();
        this.f24421b.run();
    }

    public /* synthetic */ fv(o1 o1Var, Runnable runnable, long j10, List list, int i10, kotlin.jvm.internal.j jVar) {
        this(o1Var, runnable, j10, (i10 & 8) != 0 ? new ArrayList() : list);
    }

    public static final void a(fv this$0, hp pauseableTrigger) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        kotlin.jvm.internal.r.g(pauseableTrigger, "$pauseableTrigger");
        this$0.a(pauseableTrigger.b());
        if (!this$0.a() || this$0.f24424e.e()) {
            return;
        }
        this$0.a(pauseableTrigger.b(), this$0.f24424e.b());
    }

    public static final void b(fv this$0) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        this$0.b();
    }

    public final void c() {
        this.f24420a.d(new ey(this));
    }

    public static final void b(fv this$0, hp pauseableTrigger) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        kotlin.jvm.internal.r.g(pauseableTrigger, "$pauseableTrigger");
        this$0.b(pauseableTrigger.b());
        if (this$0.a() || !this$0.f24424e.e()) {
            return;
        }
        this$0.b(pauseableTrigger.b(), this$0.f24424e.a());
    }

    @Override // com.ironsource.ip
    public void a(hp pauseableTrigger) {
        kotlin.jvm.internal.r.g(pauseableTrigger, "pauseableTrigger");
        this.f24420a.d(new dy(this, pauseableTrigger));
    }

    private final void a(String str) {
        this.f24420a.e().h().d(str);
    }

    @Override // com.ironsource.ip
    public void b(hp pauseableTrigger) {
        kotlin.jvm.internal.r.g(pauseableTrigger, "pauseableTrigger");
        this.f24420a.d(new cy(this, pauseableTrigger));
    }

    private final void a(String str, ut.a aVar) {
        this.f24420a.e().h().a(str, this.f24422c, aVar.c(), aVar.d());
    }

    private final void b(String str) {
        this.f24420a.e().h().e(str);
    }

    private final boolean a() {
        List<hp> list = this.f24423d;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            for (hp hpVar : list) {
                if (hpVar.d()) {
                    return true;
                }
            }
        }
        return false;
    }

    private final void b(String str, ut.a aVar) {
        this.f24420a.e().h().b(str, this.f24422c, aVar.c(), aVar.d());
    }
}
