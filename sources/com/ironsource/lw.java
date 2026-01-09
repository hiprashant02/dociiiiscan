package com.ironsource;

import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.q7;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
/* loaded from: classes4.dex */
public abstract class lw<Smash extends q7<?>> {

    /* renamed from: g  reason: collision with root package name */
    public static final a f25220g = new a(null);

    /* renamed from: a  reason: collision with root package name */
    private final int f25221a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f25222b;

    /* renamed from: c  reason: collision with root package name */
    private final List<Smash> f25223c;

    /* renamed from: d  reason: collision with root package name */
    private final List<Smash> f25224d;

    /* renamed from: e  reason: collision with root package name */
    private final List<Smash> f25225e;

    /* renamed from: f  reason: collision with root package name */
    private final List<Smash> f25226f;

    /* loaded from: classes4.dex */
    public static final class a {

        /* renamed from: com.ironsource.lw$a$a  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public /* synthetic */ class C0407a {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f25227a;

            static {
                int[] iArr = new int[hw.values().length];
                try {
                    iArr[hw.DEFAULT.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[hw.BIDDER_SENSITIVE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f25227a = iArr;
            }
        }

        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.j jVar) {
            this();
        }

        public final <Smash extends q7<?>> lw<Smash> a(hw loadingStrategy, int i10, boolean z10, List<? extends Smash> waterfall) {
            kotlin.jvm.internal.r.g(loadingStrategy, "loadingStrategy");
            kotlin.jvm.internal.r.g(waterfall, "waterfall");
            int i11 = C0407a.f25227a[loadingStrategy.ordinal()];
            if (i11 != 1) {
                if (i11 == 2) {
                    return new v7(i10, z10, waterfall, false, 8, null);
                }
                throw new NoWhenBranchMatchedException();
            }
            return new ka(i10, z10, waterfall);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public lw(int i10, boolean z10, List<? extends Smash> waterfall) {
        kotlin.jvm.internal.r.g(waterfall, "waterfall");
        this.f25221a = i10;
        this.f25222b = z10;
        this.f25223c = waterfall;
        this.f25224d = new ArrayList();
        this.f25225e = new ArrayList();
        this.f25226f = new ArrayList();
    }

    private final int a(Smash smash) {
        return smash.i().l();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final int b() {
        Integer num;
        List<Smash> list = this.f25223c;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((q7) obj).y()) {
                arrayList.add(obj);
            }
        }
        Iterator it2 = arrayList.iterator();
        if (it2.hasNext()) {
            Integer valueOf = Integer.valueOf(a((q7) it2.next()));
            while (it2.hasNext()) {
                Integer valueOf2 = Integer.valueOf(a((q7) it2.next()));
                if (valueOf.compareTo(valueOf2) > 0) {
                    valueOf = valueOf2;
                }
            }
            num = valueOf;
        } else {
            num = null;
        }
        if (num != null) {
            return num.intValue();
        }
        return Integer.MAX_VALUE;
    }

    public final List<Smash> c() {
        return this.f25224d;
    }

    public abstract void c(Smash smash);

    public final int d() {
        return this.f25224d.size() + this.f25225e.size() + this.f25226f.size();
    }

    public boolean e() {
        if (d() >= this.f25221a) {
            return true;
        }
        return false;
    }

    private final boolean b(Smash smash) {
        return b() < a(smash);
    }

    public final List<Smash> a() {
        return this.f25226f;
    }

    public final void d(Smash smash) {
        IronLog ironLog;
        String str;
        IronLog ironLog2;
        StringBuilder sb2;
        String str2;
        List<Smash> list;
        kotlin.jvm.internal.r.g(smash, "smash");
        if (!smash.x()) {
            if (smash.y()) {
                IronLog.INTERNAL.verbose(smash.g().name() + " - Smash " + smash.k() + " is already loaded");
                list = this.f25225e;
            } else {
                if (smash.z()) {
                    ironLog2 = IronLog.INTERNAL;
                    sb2 = new StringBuilder();
                    sb2.append(smash.g().name());
                    sb2.append(" - Smash ");
                    sb2.append(smash.k());
                    str2 = " still loading";
                } else if (smash.A().get()) {
                    ironLog2 = IronLog.INTERNAL;
                    sb2 = new StringBuilder();
                    sb2.append(smash.g().name());
                    sb2.append(" - Smash ");
                    sb2.append(smash.k());
                    str2 = " marked as loading candidate";
                } else if (!this.f25222b || !b(smash)) {
                    c(smash);
                    return;
                } else {
                    ironLog = IronLog.INTERNAL;
                    str = smash.g().name() + " - Smash " + smash.k() + " is not better than already loaded smashes";
                }
                sb2.append(str2);
                ironLog2.verbose(sb2.toString());
                list = this.f25226f;
            }
            list.add(smash);
            return;
        }
        ironLog = IronLog.INTERNAL;
        str = smash.g().name() + " - smash " + smash.k() + " is failed to load";
        ironLog.verbose(str);
    }
}
