package com.ironsource;

import com.ironsource.mediationsdk.logger.IronLog;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
/* loaded from: classes4.dex */
public abstract class g0 {

    /* renamed from: c  reason: collision with root package name */
    public static final a f24430c = new a(null);

    /* renamed from: a  reason: collision with root package name */
    private final w1 f24431a;

    /* renamed from: b  reason: collision with root package name */
    private final dw f24432b;

    /* loaded from: classes4.dex */
    public static final class a {

        /* renamed from: com.ironsource.g0$a$a  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public /* synthetic */ class C0401a {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f24433a;

            static {
                int[] iArr = new int[hw.values().length];
                try {
                    iArr[hw.BIDDER_SENSITIVE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[hw.DEFAULT.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f24433a = iArr;
            }
        }

        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.j jVar) {
            this();
        }

        public final g0 a(w1 adUnitData, dw waterfallInstances) {
            hw hwVar;
            kotlin.jvm.internal.r.g(adUnitData, "adUnitData");
            kotlin.jvm.internal.r.g(waterfallInstances, "waterfallInstances");
            if (adUnitData.d()) {
                hwVar = hw.BIDDER_SENSITIVE;
            } else {
                hwVar = hw.DEFAULT;
            }
            int i10 = C0401a.f24433a[hwVar.ordinal()];
            if (i10 != 1) {
                if (i10 == 2) {
                    if (adUnitData.q()) {
                        return new ot(adUnitData, waterfallInstances);
                    }
                    return new ha(adUnitData, waterfallInstances);
                }
                throw new NoWhenBranchMatchedException();
            }
            return new u7(adUnitData, waterfallInstances);
        }
    }

    /* loaded from: classes4.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        private final List<a0> f24434a = new ArrayList();

        /* renamed from: b  reason: collision with root package name */
        private final List<a0> f24435b = new ArrayList();

        /* renamed from: c  reason: collision with root package name */
        private final List<a0> f24436c = new ArrayList();

        /* renamed from: d  reason: collision with root package name */
        private boolean f24437d;

        public final List<a0> a() {
            return this.f24434a;
        }

        public final List<a0> b() {
            return this.f24435b;
        }

        public final List<a0> c() {
            return this.f24436c;
        }

        public final boolean d() {
            return this.f24437d;
        }

        public final boolean e() {
            if (g() == 0) {
                return true;
            }
            return false;
        }

        public final boolean f() {
            if (this.f24434a.isEmpty() && this.f24436c.isEmpty()) {
                return true;
            }
            return false;
        }

        public final int g() {
            return this.f24434a.size() + this.f24435b.size() + this.f24436c.size();
        }

        public final void a(boolean z10) {
            this.f24437d = z10;
        }
    }

    /* loaded from: classes4.dex */
    public static final class c {

        /* renamed from: a  reason: collision with root package name */
        private final a0 f24438a;

        /* renamed from: b  reason: collision with root package name */
        private final List<a0> f24439b;

        /* JADX WARN: Multi-variable type inference failed */
        public c(a0 a0Var, List<? extends a0> orderedInstances) {
            kotlin.jvm.internal.r.g(orderedInstances, "orderedInstances");
            this.f24438a = a0Var;
            this.f24439b = orderedInstances;
        }

        public final a0 a() {
            return this.f24438a;
        }

        public final List<a0> b() {
            return this.f24439b;
        }

        public final a0 c() {
            return this.f24438a;
        }

        public final List<a0> d() {
            return this.f24439b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            if (kotlin.jvm.internal.r.b(this.f24438a, cVar.f24438a) && kotlin.jvm.internal.r.b(this.f24439b, cVar.f24439b)) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            int hashCode;
            a0 a0Var = this.f24438a;
            if (a0Var == null) {
                hashCode = 0;
            } else {
                hashCode = a0Var.hashCode();
            }
            return (hashCode * 31) + this.f24439b.hashCode();
        }

        public String toString() {
            return "ShowSelection(instanceToShow=" + this.f24438a + ", orderedInstances=" + this.f24439b + ')';
        }

        public final c a(a0 a0Var, List<? extends a0> orderedInstances) {
            kotlin.jvm.internal.r.g(orderedInstances, "orderedInstances");
            return new c(a0Var, orderedInstances);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ c a(c cVar, a0 a0Var, List list, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                a0Var = cVar.f24438a;
            }
            if ((i10 & 2) != 0) {
                list = cVar.f24439b;
            }
            return cVar.a(a0Var, list);
        }
    }

    /* loaded from: classes4.dex */
    public static final class d<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            int a10;
            a10 = ak.b.a(Integer.valueOf(((a0) t10).h().l()), Integer.valueOf(((a0) t11).h().l()));
            return a10;
        }
    }

    public g0(w1 adUnitData, dw waterfallInstances) {
        kotlin.jvm.internal.r.g(adUnitData, "adUnitData");
        kotlin.jvm.internal.r.g(waterfallInstances, "waterfallInstances");
        this.f24431a = adUnitData;
        this.f24432b = waterfallInstances;
    }

    private final List<a0> b() {
        List<a0> c02;
        c02 = yj.z.c0(this.f24432b.b(), new d());
        return c02;
    }

    public abstract void a(a0 a0Var, b bVar);

    public final boolean a() {
        int i10;
        List<a0> b10 = this.f24432b.b();
        if ((b10 instanceof Collection) && b10.isEmpty()) {
            i10 = 0;
        } else {
            i10 = 0;
            for (a0 a0Var : b10) {
                if (a0Var.v() && (i10 = i10 + 1) < 0) {
                    yj.r.r();
                }
            }
        }
        return i10 >= this.f24431a.k();
    }

    public final c c() {
        Object obj;
        List<a0> b10 = b();
        Iterator<T> it2 = b10.iterator();
        while (true) {
            if (it2.hasNext()) {
                obj = it2.next();
                if (((a0) obj).v()) {
                    break;
                }
            } else {
                obj = null;
                break;
            }
        }
        return new c((a0) obj, b10);
    }

    public final b d() {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(this.f24431a.b().a().name() + " waterfall size: " + this.f24432b.b().size());
        b bVar = new b();
        Iterator<a0> it2 = this.f24432b.b().iterator();
        while (it2.hasNext() && !b(it2.next(), bVar)) {
        }
        return bVar;
    }

    private final boolean b(a0 a0Var, b bVar) {
        IronLog ironLog;
        StringBuilder sb2;
        String str;
        List<a0> c10;
        if (!a0Var.u()) {
            if (a0Var.v()) {
                IronLog ironLog2 = IronLog.INTERNAL;
                ironLog2.verbose(a0Var.d().name() + " - Instance " + a0Var.p() + " is already loaded");
                c10 = bVar.b();
            } else if (a0Var.w()) {
                IronLog ironLog3 = IronLog.INTERNAL;
                ironLog3.verbose(a0Var.d().name() + " - Instance " + a0Var.p() + " still loading");
                c10 = bVar.c();
            } else if (!a(a0Var, this.f24432b)) {
                a(a0Var, bVar);
                return a(bVar);
            } else {
                ironLog = IronLog.INTERNAL;
                sb2 = new StringBuilder();
                sb2.append(a0Var.d().name());
                sb2.append(" - Instance ");
                sb2.append(a0Var.p());
                str = " is not better than already loaded instances";
            }
            c10.add(a0Var);
            return a(bVar);
        }
        ironLog = IronLog.INTERNAL;
        sb2 = new StringBuilder();
        sb2.append(a0Var.d().name());
        sb2.append(" - Instance ");
        sb2.append(a0Var.p());
        str = " is failed to load";
        sb2.append(str);
        ironLog.verbose(sb2.toString());
        return a(bVar);
    }

    public final boolean a(a0 instance) {
        Object obj;
        kotlin.jvm.internal.r.g(instance, "instance");
        Iterator<T> it2 = b().iterator();
        while (true) {
            if (!it2.hasNext()) {
                obj = null;
                break;
            }
            obj = it2.next();
            if (!((a0) obj).u()) {
                break;
            }
        }
        return kotlin.jvm.internal.r.b(obj, instance);
    }

    protected boolean a(a0 instance, dw waterfallInstances) {
        kotlin.jvm.internal.r.g(instance, "instance");
        kotlin.jvm.internal.r.g(waterfallInstances, "waterfallInstances");
        return false;
    }

    public boolean a(b loadSelection) {
        kotlin.jvm.internal.r.g(loadSelection, "loadSelection");
        return loadSelection.g() >= this.f24431a.k();
    }
}
