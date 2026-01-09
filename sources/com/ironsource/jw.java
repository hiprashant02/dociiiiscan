package com.ironsource;

import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.q7;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
/* loaded from: classes4.dex */
public final class jw<Smash extends q7<?>> {

    /* renamed from: a  reason: collision with root package name */
    private final u0 f24976a;

    /* loaded from: classes4.dex */
    public static final class a<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            int a10;
            a10 = ak.b.a(Integer.valueOf(((q7) t10).i().l()), Integer.valueOf(((q7) t11).i().l()));
            return a10;
        }
    }

    public jw(u0 managerData) {
        kotlin.jvm.internal.r.g(managerData, "managerData");
        this.f24976a = managerData;
    }

    public final boolean a(q7<?> smash, List<? extends Smash> waterfall) {
        Object obj;
        kotlin.jvm.internal.r.g(smash, "smash");
        kotlin.jvm.internal.r.g(waterfall, "waterfall");
        Iterator<T> it2 = b(waterfall).iterator();
        while (true) {
            if (!it2.hasNext()) {
                obj = null;
                break;
            }
            obj = it2.next();
            if (!((q7) obj).x()) {
                break;
            }
        }
        return kotlin.jvm.internal.r.b(obj, smash);
    }

    public final List<Smash> b(List<? extends Smash> waterfall) {
        List<Smash> c02;
        kotlin.jvm.internal.r.g(waterfall, "waterfall");
        c02 = yj.z.c0(waterfall, new a());
        return c02;
    }

    public final Smash c(List<? extends Smash> waterfall) {
        Object obj;
        kotlin.jvm.internal.r.g(waterfall, "waterfall");
        Iterator<T> it2 = b(waterfall).iterator();
        while (true) {
            if (it2.hasNext()) {
                obj = it2.next();
                if (((q7) obj).B()) {
                    break;
                }
            } else {
                obj = null;
                break;
            }
        }
        return (Smash) obj;
    }

    public final kw<Smash> d(List<? extends Smash> waterfall) {
        hw hwVar;
        kotlin.jvm.internal.r.g(waterfall, "waterfall");
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(this.f24976a.b().name() + " waterfall size: " + waterfall.size());
        if (this.f24976a.c()) {
            hwVar = hw.BIDDER_SENSITIVE;
        } else {
            hwVar = hw.DEFAULT;
        }
        lw<Smash> a10 = lw.f25220g.a(hwVar, this.f24976a.i(), this.f24976a.m(), waterfall);
        for (Smash smash : waterfall) {
            a10.d(smash);
            if (a10.e()) {
                return new kw<>(a10);
            }
        }
        return new kw<>(a10);
    }

    public final boolean a(List<? extends Smash> waterfall) {
        int i10;
        kotlin.jvm.internal.r.g(waterfall, "waterfall");
        if ((waterfall instanceof Collection) && waterfall.isEmpty()) {
            i10 = 0;
        } else {
            Iterator<T> it2 = waterfall.iterator();
            i10 = 0;
            while (it2.hasNext()) {
                if (((q7) it2.next()).y() && (i10 = i10 + 1) < 0) {
                    yj.r.r();
                }
            }
        }
        return i10 >= this.f24976a.i();
    }
}
