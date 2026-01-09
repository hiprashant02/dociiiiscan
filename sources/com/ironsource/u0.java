package com.ironsource;

import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.model.NetworkSettings;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
/* loaded from: classes4.dex */
public class u0 {

    /* renamed from: q  reason: collision with root package name */
    public static final a f27867q = new a(null);

    /* renamed from: r  reason: collision with root package name */
    public static final int f27868r = -1;

    /* renamed from: a  reason: collision with root package name */
    private final IronSource.AD_UNIT f27869a;

    /* renamed from: b  reason: collision with root package name */
    private final String f27870b;

    /* renamed from: c  reason: collision with root package name */
    private final List<NetworkSettings> f27871c;

    /* renamed from: d  reason: collision with root package name */
    private final o5 f27872d;

    /* renamed from: e  reason: collision with root package name */
    private int f27873e;

    /* renamed from: f  reason: collision with root package name */
    private final int f27874f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f27875g;

    /* renamed from: h  reason: collision with root package name */
    private final int f27876h;

    /* renamed from: i  reason: collision with root package name */
    private final int f27877i;

    /* renamed from: j  reason: collision with root package name */
    private final o2 f27878j;

    /* renamed from: k  reason: collision with root package name */
    private final i2 f27879k;

    /* renamed from: l  reason: collision with root package name */
    private final long f27880l;

    /* renamed from: m  reason: collision with root package name */
    private final boolean f27881m;

    /* renamed from: n  reason: collision with root package name */
    private final boolean f27882n;

    /* renamed from: o  reason: collision with root package name */
    private final boolean f27883o;

    /* renamed from: p  reason: collision with root package name */
    private boolean f27884p;

    /* loaded from: classes4.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.j jVar) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public u0(IronSource.AD_UNIT adUnit, String str, List<? extends NetworkSettings> list, o5 auctionSettings, int i10, int i11, boolean z10, int i12, int i13, o2 loadingData, i2 interactionData, long j10, boolean z11, boolean z12, boolean z13, boolean z14) {
        kotlin.jvm.internal.r.g(adUnit, "adUnit");
        kotlin.jvm.internal.r.g(auctionSettings, "auctionSettings");
        kotlin.jvm.internal.r.g(loadingData, "loadingData");
        kotlin.jvm.internal.r.g(interactionData, "interactionData");
        this.f27869a = adUnit;
        this.f27870b = str;
        this.f27871c = list;
        this.f27872d = auctionSettings;
        this.f27873e = i10;
        this.f27874f = i11;
        this.f27875g = z10;
        this.f27876h = i12;
        this.f27877i = i13;
        this.f27878j = loadingData;
        this.f27879k = interactionData;
        this.f27880l = j10;
        this.f27881m = z11;
        this.f27882n = z12;
        this.f27883o = z13;
        this.f27884p = z14;
    }

    public final int a() {
        return this.f27877i;
    }

    public final IronSource.AD_UNIT b() {
        return this.f27869a;
    }

    public final boolean c() {
        return this.f27875g;
    }

    public final o5 d() {
        return this.f27872d;
    }

    public final long e() {
        return this.f27880l;
    }

    public final int f() {
        return this.f27876h;
    }

    public final i2 g() {
        return this.f27879k;
    }

    public final o2 h() {
        return this.f27878j;
    }

    public final int i() {
        return this.f27873e;
    }

    public List<NetworkSettings> j() {
        return this.f27871c;
    }

    public final boolean k() {
        return this.f27881m;
    }

    public final boolean l() {
        return this.f27883o;
    }

    public final boolean m() {
        return this.f27884p;
    }

    public final int n() {
        return this.f27874f;
    }

    public String o() {
        return this.f27870b;
    }

    public final boolean p() {
        return this.f27882n;
    }

    public final boolean q() {
        if (this.f27872d.g() > 0) {
            return true;
        }
        return false;
    }

    public final String r() {
        String format = String.format(Locale.getDefault(), "%s: %d, %s: %b, %s: %b", com.ironsource.mediationsdk.d.f25446x, Integer.valueOf(this.f27873e), com.ironsource.mediationsdk.d.f25447y, Boolean.valueOf(this.f27875g), com.ironsource.mediationsdk.d.f25448z, Boolean.valueOf(this.f27884p));
        kotlin.jvm.internal.r.f(format, "format(\n          Locale…     showPriorityEnabled)");
        return format;
    }

    public /* synthetic */ u0(IronSource.AD_UNIT ad_unit, String str, List list, o5 o5Var, int i10, int i11, boolean z10, int i12, int i13, o2 o2Var, i2 i2Var, long j10, boolean z11, boolean z12, boolean z13, boolean z14, int i14, kotlin.jvm.internal.j jVar) {
        this(ad_unit, str, list, o5Var, i10, i11, z10, i12, i13, o2Var, i2Var, j10, z11, z12, z13, (i14 & 32768) != 0 ? false : z14);
    }

    public final NetworkSettings a(String instanceName) {
        kotlin.jvm.internal.r.g(instanceName, "instanceName");
        List<NetworkSettings> j10 = j();
        Object obj = null;
        if (j10 != null) {
            Iterator<T> it2 = j10.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next = it2.next();
                if (((NetworkSettings) next).getProviderInstanceName().equals(instanceName)) {
                    obj = next;
                    break;
                }
            }
            return (NetworkSettings) obj;
        }
        return null;
    }

    public final void b(boolean z10) {
        this.f27884p = z10;
    }

    public final void a(int i10) {
        this.f27873e = i10;
    }

    public final void a(boolean z10) {
        this.f27875g = z10;
    }
}
