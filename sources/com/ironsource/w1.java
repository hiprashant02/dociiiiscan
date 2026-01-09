package com.ironsource;

import com.facebook.spectrum.image.ImageSize;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdData;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.model.Placement;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public abstract class w1 {

    /* renamed from: r  reason: collision with root package name */
    public static final a f28176r = new a(null);

    /* renamed from: s  reason: collision with root package name */
    public static final int f28177s = -1;

    /* renamed from: a  reason: collision with root package name */
    private final f1 f28178a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f28179b;

    /* renamed from: c  reason: collision with root package name */
    private final String f28180c;

    /* renamed from: d  reason: collision with root package name */
    private final List<NetworkSettings> f28181d;

    /* renamed from: e  reason: collision with root package name */
    private final rk f28182e;

    /* renamed from: f  reason: collision with root package name */
    private final o5 f28183f;

    /* renamed from: g  reason: collision with root package name */
    private int f28184g;

    /* renamed from: h  reason: collision with root package name */
    private final int f28185h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f28186i;

    /* renamed from: j  reason: collision with root package name */
    private final int f28187j;

    /* renamed from: k  reason: collision with root package name */
    private final int f28188k;

    /* renamed from: l  reason: collision with root package name */
    private final o2 f28189l;

    /* renamed from: m  reason: collision with root package name */
    private final long f28190m;

    /* renamed from: n  reason: collision with root package name */
    private final boolean f28191n;

    /* renamed from: o  reason: collision with root package name */
    private final boolean f28192o;

    /* renamed from: p  reason: collision with root package name */
    private final boolean f28193p;

    /* renamed from: q  reason: collision with root package name */
    private boolean f28194q;

    /* loaded from: classes4.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.j jVar) {
            this();
        }

        public final <AdFormatConfig, AdUnitData> AdUnitData a(f1 adProperties, fl flVar, jk.l<? super s8, ? extends AdFormatConfig> getAdFormatConfig, jk.p<? super v1, ? super AdFormatConfig, ? extends AdUnitData> createAdUnitData) {
            s8 s8Var;
            List<ao> j10;
            int t10;
            ms d10;
            kotlin.jvm.internal.r.g(adProperties, "adProperties");
            kotlin.jvm.internal.r.g(getAdFormatConfig, "getAdFormatConfig");
            kotlin.jvm.internal.r.g(createAdUnitData, "createAdUnitData");
            if (flVar != null && (d10 = flVar.d()) != null) {
                s8Var = d10.c();
            } else {
                s8Var = null;
            }
            Object obj = (AdFormatConfig) getAdFormatConfig.invoke(s8Var);
            if (obj != null) {
                if (flVar == null || (j10 = flVar.c(adProperties.d(), adProperties.c())) == null) {
                    j10 = yj.r.j();
                }
                String userIdForNetworks = IronSourceUtils.getUserIdForNetworks();
                List<ao> list = j10;
                t10 = yj.s.t(list, 10);
                ArrayList arrayList = new ArrayList(t10);
                for (ao aoVar : list) {
                    arrayList.add(aoVar.f());
                }
                rk b10 = rk.b();
                kotlin.jvm.internal.r.f(b10, "getInstance()");
                return createAdUnitData.invoke(new v1(userIdForNetworks, arrayList, b10), obj);
            }
            throw new IllegalStateException("Error getting " + adProperties.a() + " configurations");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public w1(f1 adProperties, boolean z10, String str, List<? extends NetworkSettings> providerList, rk publisherDataHolder, o5 auctionSettings, int i10, int i11, boolean z11, int i12, int i13, o2 loadingData, long j10, boolean z12, boolean z13, boolean z14, boolean z15) {
        kotlin.jvm.internal.r.g(adProperties, "adProperties");
        kotlin.jvm.internal.r.g(providerList, "providerList");
        kotlin.jvm.internal.r.g(publisherDataHolder, "publisherDataHolder");
        kotlin.jvm.internal.r.g(auctionSettings, "auctionSettings");
        kotlin.jvm.internal.r.g(loadingData, "loadingData");
        this.f28178a = adProperties;
        this.f28179b = z10;
        this.f28180c = str;
        this.f28181d = providerList;
        this.f28182e = publisherDataHolder;
        this.f28183f = auctionSettings;
        this.f28184g = i10;
        this.f28185h = i11;
        this.f28186i = z11;
        this.f28187j = i12;
        this.f28188k = i13;
        this.f28189l = loadingData;
        this.f28190m = j10;
        this.f28191n = z12;
        this.f28192o = z13;
        this.f28193p = z14;
        this.f28194q = z15;
    }

    public final int a() {
        return this.f28188k;
    }

    public f1 b() {
        return this.f28178a;
    }

    public abstract JSONObject b(NetworkSettings networkSettings);

    public abstract String c();

    public final boolean d() {
        return this.f28186i;
    }

    public final o5 e() {
        return this.f28183f;
    }

    public final long f() {
        return this.f28190m;
    }

    public final int g() {
        return this.f28187j;
    }

    public final int h() {
        return this.f28185h;
    }

    public final o2 i() {
        return this.f28189l;
    }

    public abstract String j();

    public final int k() {
        return this.f28184g;
    }

    public final String l() {
        String placementName;
        Placement e10 = b().e();
        if (e10 == null || (placementName = e10.getPlacementName()) == null) {
            return "";
        }
        return placementName;
    }

    public final List<NetworkSettings> m() {
        return this.f28181d;
    }

    public final boolean n() {
        return this.f28191n;
    }

    public final rk o() {
        return this.f28182e;
    }

    public final boolean p() {
        return this.f28193p;
    }

    public final boolean q() {
        return this.f28194q;
    }

    public final String r() {
        return this.f28180c;
    }

    public final boolean s() {
        return this.f28192o;
    }

    public final boolean t() {
        if (this.f28183f.g() > 0) {
            return true;
        }
        return false;
    }

    public boolean u() {
        return this.f28179b;
    }

    public final String v() {
        String format = String.format(Locale.getDefault(), "%s: %d, %s: %b, %s: %b", com.ironsource.mediationsdk.d.f25446x, Integer.valueOf(this.f28184g), com.ironsource.mediationsdk.d.f25447y, Boolean.valueOf(this.f28186i), com.ironsource.mediationsdk.d.f25448z, Boolean.valueOf(this.f28194q));
        kotlin.jvm.internal.r.f(format, "format(\n          Locale…     showPriorityEnabled)");
        return format;
    }

    public /* synthetic */ w1(f1 f1Var, boolean z10, String str, List list, rk rkVar, o5 o5Var, int i10, int i11, boolean z11, int i12, int i13, o2 o2Var, long j10, boolean z12, boolean z13, boolean z14, boolean z15, int i14, kotlin.jvm.internal.j jVar) {
        this(f1Var, z10, str, list, rkVar, o5Var, i10, i11, z11, i12, i13, o2Var, j10, z12, z13, z14, (i14 & ImageSize.MAX_IMAGE_SIDE_DIMENSION) != 0 ? false : z15);
    }

    public AdData a(NetworkSettings providerSettings) {
        kotlin.jvm.internal.r.g(providerSettings, "providerSettings");
        AdData createAdDataForNetworkAdapter = AdData.createAdDataForNetworkAdapter(b(providerSettings), b().a(), this.f28180c);
        kotlin.jvm.internal.r.f(createAdDataForNetworkAdapter, "createAdDataForNetworkAd…perties.adFormat, userId)");
        return createAdDataForNetworkAdapter;
    }

    public final void b(boolean z10) {
        this.f28194q = z10;
    }

    public final NetworkSettings a(String instanceName) {
        Object obj;
        kotlin.jvm.internal.r.g(instanceName, "instanceName");
        Iterator<T> it2 = this.f28181d.iterator();
        while (true) {
            if (!it2.hasNext()) {
                obj = null;
                break;
            }
            obj = it2.next();
            if (((NetworkSettings) obj).getProviderInstanceName().equals(instanceName)) {
                break;
            }
        }
        return (NetworkSettings) obj;
    }

    public final void a(int i10) {
        this.f28184g = i10;
    }

    public final void a(boolean z10) {
        this.f28186i = z10;
    }
}
