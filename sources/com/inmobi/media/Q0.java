package com.inmobi.media;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import android.util.SparseArray;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.box.androidsdk.content.models.BoxEvent;
import com.iab.omid.library.inmobi.Omid;
import com.inmobi.adquality.models.AdQualityControl;
import com.inmobi.ads.AdMetaInfo;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.ads.WatermarkData;
import com.inmobi.commons.core.configs.AdConfig;
import com.inmobi.commons.core.configs.Config;
import com.inmobi.commons.core.configs.TelemetryConfig;
import com.inmobi.media.Q0;
import com.inmobi.unification.sdk.model.Initialization.TimeoutConfigurations$ABConfig;
import com.inmobi.unification.sdk.model.Initialization.TimeoutConfigurations$AdABConfig;
import com.inmobi.unification.sdk.model.Initialization.TimeoutConfigurations$AdNonABConfig;
import com.inmobi.unification.sdk.model.Initialization.TimeoutConfigurations$AdPreloadConfig;
import com.inmobi.unification.sdk.model.Initialization.TimeoutConfigurations$MediationConfig;
import com.inmobi.unification.sdk.model.Initialization.TimeoutConfigurations$NonABConfig;
import com.inmobi.unification.sdk.model.Initialization.TimeoutConfigurations$PreloadConfig;
import com.ironsource.mediationsdk.impressionData.ImpressionData;
import com.microsoft.identity.common.java.eststelemetry.SchemaConstants;
import java.io.UnsupportedEncodingException;
import java.lang.ref.WeakReference;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Timer;
import java.util.TreeSet;
import java.util.UUID;
import java.util.concurrent.ScheduledExecutorService;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public abstract class Q0 extends AbstractC0810ab implements Z1, InterfaceC1134wc, InterfaceC0932id, Z {
    public static final /* synthetic */ int L = 0;
    public boolean A;
    public String B;
    public final A C;
    public N D;
    public K5 E;
    public Y6 F;
    public final Handler G;
    public final LinkedHashMap H;
    public final S0 I;
    public WatermarkData J;
    public final J0 K;

    /* renamed from: a  reason: collision with root package name */
    public byte f21867a;

    /* renamed from: b  reason: collision with root package name */
    public AdConfig f21868b;

    /* renamed from: c  reason: collision with root package name */
    public WeakReference f21869c;

    /* renamed from: d  reason: collision with root package name */
    public Ec f21870d;

    /* renamed from: e  reason: collision with root package name */
    public A0 f21871e;

    /* renamed from: f  reason: collision with root package name */
    public WeakReference f21872f;

    /* renamed from: g  reason: collision with root package name */
    public ArrayList f21873g;

    /* renamed from: h  reason: collision with root package name */
    public C1087t7 f21874h;

    /* renamed from: i  reason: collision with root package name */
    public HashMap f21875i;

    /* renamed from: j  reason: collision with root package name */
    public InterfaceC0879f5 f21876j;

    /* renamed from: k  reason: collision with root package name */
    public byte f21877k;

    /* renamed from: l  reason: collision with root package name */
    public Handler f21878l;

    /* renamed from: m  reason: collision with root package name */
    public boolean f21879m;

    /* renamed from: n  reason: collision with root package name */
    public Ya f21880n;

    /* renamed from: o  reason: collision with root package name */
    public boolean f21881o;

    /* renamed from: p  reason: collision with root package name */
    public boolean f21882p;

    /* renamed from: q  reason: collision with root package name */
    public boolean f21883q;

    /* renamed from: r  reason: collision with root package name */
    public boolean f21884r;

    /* renamed from: s  reason: collision with root package name */
    public C1131w9 f21885s;

    /* renamed from: t  reason: collision with root package name */
    public Y f21886t;

    /* renamed from: u  reason: collision with root package name */
    public C1136x0 f21887u;

    /* renamed from: v  reason: collision with root package name */
    public C1162yc f21888v;

    /* renamed from: w  reason: collision with root package name */
    public int f21889w;

    /* renamed from: x  reason: collision with root package name */
    public int f21890x;

    /* renamed from: y  reason: collision with root package name */
    public long f21891y;

    /* renamed from: z  reason: collision with root package name */
    public TreeSet f21892z;

    public Q0(Context context, Y adPlacement, E0 e02) {
        boolean z10;
        Boolean o10;
        kotlin.jvm.internal.r.g(context, "context");
        kotlin.jvm.internal.r.g(adPlacement, "adPlacement");
        this.f21873g = new ArrayList();
        this.f21891y = -1L;
        this.f21892z = new TreeSet();
        this.C = A.f21288a;
        this.G = new Handler(Looper.getMainLooper());
        this.H = new LinkedHashMap();
        this.I = new S0(this);
        this.K = new J0(this);
        kotlin.jvm.internal.r.f("Q0", "TAG");
        toString();
        this.f21869c = new WeakReference(context);
        this.f21886t = adPlacement;
        WeakReference weakReference = new WeakReference(e02);
        this.f21872f = weakReference;
        String q10 = q();
        C1136x0 c1136x0 = this.f21887u;
        if (c1136x0 != null && (o10 = c1136x0.o()) != null) {
            z10 = o10.booleanValue();
        } else {
            z10 = false;
        }
        this.D = new N(weakReference, q10, z10);
        n0();
    }

    public static final /* synthetic */ String e() {
        return "Q0";
    }

    public final int A() {
        return this.f21890x;
    }

    public long A0() {
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).c("Q0", C0.a("Q0", "TAG", "timeSincePodShow ", this));
        }
        if (this.A) {
            return System.currentTimeMillis() - this.f21891y;
        }
        return -1L;
    }

    public final TreeSet<Integer> B() {
        return this.f21892z;
    }

    public final C0947jd B0() {
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).c("Q0", C0.a("Q0", "TAG", "trySetTheLocalVideoDescriptor ", this));
        }
        C0903h m10 = m();
        if (m10 != null) {
            if (m10 instanceof C1130w8) {
                C1130w8 c1130w8 = (C1130w8) m10;
                C0933j b10 = Db.a().b(c1130w8.f23085a);
                if (b10 != null && b10.a()) {
                    String str = b10.f22592c;
                    String str2 = c1130w8.f23086b;
                    String str3 = c1130w8.f23087c;
                    ArrayList arrayList = c1130w8.f23088d;
                    ArrayList arrayList2 = c1130w8.f23089e;
                    AdConfig adConfig = this.f21868b;
                    kotlin.jvm.internal.r.d(adConfig);
                    return new C0947jd(str, str2, str3, arrayList, arrayList2, adConfig.getVastVideo());
                }
                throw new IllegalStateException("Asset not available in cache");
            }
            return null;
        }
        throw new IllegalStateException("No ad");
    }

    public final long C() {
        return this.f21891y;
    }

    public final void C0() {
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            kotlin.jvm.internal.r.f("Q0", "TAG");
            ((C0894g5) interfaceC0879f5).b("Q0", "ad unloaded");
        }
        InterfaceC0879f5 interfaceC0879f52 = this.f21876j;
        if (interfaceC0879f52 != null) {
            kotlin.jvm.internal.r.f("Q0", "TAG");
            ((C0894g5) interfaceC0879f52).d("Q0", "AdUnit " + this + " state - UNLOADED");
        }
        d((byte) 8);
    }

    public final Handler D() {
        return this.f21878l;
    }

    public final String E() {
        String u10;
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).c("Q0", C0.a("Q0", "TAG", "markupType getter ", this));
        }
        C0903h m10 = m();
        if (m10 == null || (u10 = m10.u()) == null) {
            return "unknown";
        }
        return u10;
    }

    public Integer F() {
        return null;
    }

    public final C1087t7 G() {
        return this.f21874h;
    }

    public final C1131w9 H() {
        return this.f21885s;
    }

    public final Y I() {
        return this.f21886t;
    }

    public abstract byte J();

    public String K() {
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).c("Q0", C0.a("Q0", "TAG", "getPodAdContext ", this));
        }
        if (this.A) {
            return this.B;
        }
        return null;
    }

    public final String L() {
        return c(0);
    }

    public final Map<String, String> M() {
        return this.f21886t.f();
    }

    public JSONArray N() {
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).c("Q0", C0.a("Q0", "TAG", "getRenderableAdIndexes ", this));
        }
        JSONArray jSONArray = new JSONArray();
        Iterator it2 = this.f21892z.iterator();
        while (it2.hasNext()) {
            Integer num = (Integer) it2.next();
            kotlin.jvm.internal.r.d(num);
            jSONArray.put(num.intValue());
        }
        return jSONArray;
    }

    public long O() {
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).c("Q0", C0.a("Q0", "TAG", "getShowTimeStamp ", this));
        }
        if (this.A) {
            return this.f21891y;
        }
        return -1L;
    }

    public final xj.e0 P() {
        E0 r10 = r();
        long currentTimeMillis = System.currentTimeMillis();
        if (a(r10, currentTimeMillis)) {
            return xj.e0.f54843a;
        }
        this.f21884r = true;
        if (this.f21885s == null) {
            this.f21885s = new C1131w9(this);
        }
        A a10 = this.C;
        int hashCode = hashCode();
        C1098u4 c1098u4 = new C1098u4(this, currentTimeMillis, this.f21876j);
        a10.getClass();
        A.a(hashCode, c1098u4);
        return xj.e0.f54843a;
    }

    public final byte Q() {
        return this.f21867a;
    }

    public final String S() {
        LinkedList<C0903h> f10;
        C0903h c0903h;
        String w10;
        C1136x0 c1136x0 = this.f21887u;
        if (c1136x0 == null || (f10 = c1136x0.f()) == null || (c0903h = (C0903h) yj.p.L(f10)) == null || (w10 = c0903h.w()) == null) {
            return "";
        }
        return w10;
    }

    public final byte T() {
        return this.f21877k;
    }

    public final void V() {
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).c("Q0", C0.a("Q0", "TAG", "handleInterActive ", this));
        }
        A a10 = this.C;
        int hashCode = hashCode();
        I0 i02 = new I0(this);
        a10.getClass();
        A.a(hashCode, i02);
    }

    public final boolean W() {
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).c("Q0", C0.a("Q0", "TAG", "hasAdExpired ", this));
        }
        C0903h m10 = m();
        if (m10 != null) {
            AdConfig adConfig = this.f21868b;
            kotlin.jvm.internal.r.d(adConfig);
            return m10.a(adConfig.getCacheConfig(q()).getTimeToLive());
        }
        return false;
    }

    public final boolean X() {
        AdConfig.RenderingConfig rendering;
        AdConfig adConfig = this.f21868b;
        if (adConfig != null && (rendering = adConfig.getRendering()) != null && rendering.getEnablePubMuteControl() && Kb.o()) {
            return true;
        }
        return false;
    }

    public final boolean Y() {
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            kotlin.jvm.internal.r.f("Q0", "TAG");
            ((C0894g5) interfaceC0879f5).c("Q0", "isBlockingStateForLoadWithResponse getter " + this + " state=" + ((int) this.f21867a));
        }
        if (!C1084t4.f22928a.a()) {
            g();
            b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.GDPR_COMPLIANCE_ENFORCED), true, (short) 2141);
            return true;
        } else if (f0()) {
            InterfaceC0879f5 interfaceC0879f52 = this.f21876j;
            if (interfaceC0879f52 != null) {
                StringBuilder a10 = AbstractC0940j6.a("Q0", "TAG", "Some of the dependency libraries for ");
                a10.append(q());
                a10.append(" not found");
                ((C0894g5) interfaceC0879f52).b("Q0", a10.toString());
            }
            b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.MISSING_REQUIRED_DEPENDENCIES), true, (short) 2007);
            return true;
        } else {
            byte b10 = this.f21867a;
            if (b10 == 1) {
                InterfaceC0879f5 interfaceC0879f53 = this.f21876j;
                if (interfaceC0879f53 != null) {
                    kotlin.jvm.internal.r.f("Q0", "TAG");
                    ((C0894g5) interfaceC0879f53).b("Q0", "load with reasponse called while loading");
                }
                b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.LOAD_WITH_RESPONSE_CALLED_WHILE_LOADING), false, (short) 2001);
                return true;
            } else if (b10 != 7) {
                return false;
            } else {
                InterfaceC0879f5 interfaceC0879f54 = this.f21876j;
                if (interfaceC0879f54 != null) {
                    kotlin.jvm.internal.r.f("Q0", "TAG");
                    ((C0894g5) interfaceC0879f54).b("Q0", "ad active before load");
                }
                b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.AD_ACTIVE), false, (short) 2003);
                return true;
            }
        }
    }

    public final boolean Z() {
        return this.f21881o;
    }

    public abstract /* synthetic */ void a(int i10, Ya ya2);

    @Override // com.inmobi.media.AbstractC0810ab
    public void a(Ya renderView, boolean z10) {
        kotlin.jvm.internal.r.g(renderView, "renderView");
        kotlin.jvm.internal.r.g(renderView, "renderView");
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            kotlin.jvm.internal.r.f("Q0", "TAG");
            ((C0894g5) interfaceC0879f5).c("Q0", "onRenderProcessGone didCrash=" + z10 + " state=" + ((int) this.f21867a));
        }
        byte b10 = this.f21867a;
        if (b10 == 0) {
            short s10 = z10 ? (short) 2214 : (short) 2213;
            m0();
            renderView.a(z10, s10);
        } else if (b10 == 1) {
            short s11 = z10 ? (short) 2216 : (short) 2215;
            m0();
            b(s11);
            E0 r10 = r();
            if (r10 != null) {
                r10.a(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
            }
        } else if (b10 == 3) {
            renderView.a(z10, z10 ? (short) 2226 : (short) 2225);
        } else if (b10 == 2) {
            m0();
            b(z10 ? (short) 2218 : (short) 2217);
            E0 r11 = r();
            if (r11 != null) {
                r11.a(this, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
            }
        } else if (b10 == 4 || b10 == 6 || b10 == 7 || b10 != 8) {
        } else {
            renderView.a(z10, z10 ? (short) 2240 : (short) 2241);
        }
    }

    public final boolean a0() {
        return this.f21879m;
    }

    public abstract /* synthetic */ void b();

    public final boolean b0() {
        return this.A;
    }

    public final String c(int i10) {
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).c("Q0", C0.a("Q0", "TAG", "getPubContent ", this));
        }
        if (i10 <= 0 || this.A) {
            C0903h a10 = a(i10);
            if (a10 != null) {
                return a10.x();
            }
            return null;
        }
        return "";
    }

    public void c0() {
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).c("Q0", C0.a("Q0", "TAG", "load  ", this));
        }
        S0 s02 = this.I;
        s02.getClass();
        s02.f21945c = SystemClock.elapsedRealtime();
        a(new K0(this), new L0(this));
    }

    public final void d(byte b10) {
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            StringBuilder a10 = AbstractC0940j6.a("Q0", "TAG", "from ");
            a10.append((int) this.f21867a);
            a10.append(" to ");
            a10.append((int) b10);
            a10.append(' ');
            a10.append(this);
            ((C0894g5) interfaceC0879f5).d("Q0", a10.toString());
        }
        this.f21867a = b10;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00f5 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00f6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void d0() {
        /*
            Method dump skipped, instructions count: 279
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.Q0.d0():void");
    }

    public final void e0() {
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).a("Q0", C0.a("Q0", "TAG", "makeUnitActive ", this));
        }
        this.f21881o = false;
    }

    public final void f(E0 listener) {
        kotlin.jvm.internal.r.g(listener, "listener");
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).a("Q0", C0.a("Q0", "TAG", "onLoadSuccess ", this));
        }
        AdMetaInfo l10 = l();
        if (l10 == null) {
            InterfaceC0879f5 interfaceC0879f52 = this.f21876j;
            if (interfaceC0879f52 != null) {
                kotlin.jvm.internal.r.f("Q0", "TAG");
                ((C0894g5) interfaceC0879f52).b("Q0", "load success - ad unit null");
            }
            b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), true, (short) 2107);
            return;
        }
        b((byte) 1);
        InterfaceC0879f5 interfaceC0879f53 = this.f21876j;
        if (interfaceC0879f53 != null) {
            kotlin.jvm.internal.r.f("Q0", "TAG");
            ((C0894g5) interfaceC0879f53).a("Q0", "callback - onAdLoadSucceeded");
        }
        listener.c(l10);
    }

    public boolean f0() {
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).c("Q0", C0.a("Q0", "TAG", "missingPrerequisitesForAd ", this));
        }
        try {
            kotlin.jvm.internal.g0.b(RecyclerView.class).e();
            kotlin.jvm.internal.g0.b(androidx.browser.customtabs.c.class).e();
            return false;
        } catch (NoClassDefFoundError unused) {
            return true;
        }
    }

    public final void g(int i10) {
        this.f21889w = i10;
    }

    public void g0() {
        S0 s02 = this.I;
        s02.getClass();
        s02.f21950h = SystemClock.elapsedRealtime();
    }

    public final void h(int i10) {
        this.f21890x = i10;
    }

    public final S h0() {
        C1089t9 c1089t9;
        String str;
        String jSONArray;
        boolean z10;
        int i10;
        Integer num;
        Integer num2;
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).a("Q0", C0.a("Q0", "TAG", "prepareAdRequest ", this));
        }
        Context t10 = t();
        C1061r9 c1061r9 = null;
        if (t10 != null) {
            c1089t9 = new C1089t9(t10, this.f21876j);
        } else {
            c1089t9 = null;
        }
        AdConfig adConfig = this.f21868b;
        if (adConfig != null) {
            str = adConfig.getUrl();
        } else {
            str = null;
        }
        AdConfig adConfig2 = this.f21868b;
        kotlin.jvm.internal.r.d(adConfig2);
        Kc kc2 = new Kc(adConfig2.getIncludeIdParams());
        ArrayList a10 = Db.a().a();
        if (a10.isEmpty()) {
            jSONArray = null;
        } else {
            JSONArray jSONArray2 = new JSONArray();
            Iterator it2 = a10.iterator();
            while (it2.hasNext()) {
                try {
                    jSONArray2.put(URLEncoder.encode(((C0933j) it2.next()).f22591b, "UTF-8"));
                } catch (UnsupportedEncodingException unused) {
                }
            }
            jSONArray = jSONArray2.toString();
        }
        Y y10 = this.f21886t;
        if (c1089t9 != null) {
            if (!c1089t9.f22985d) {
                InterfaceC0879f5 interfaceC0879f52 = c1089t9.f22983b;
                if (interfaceC0879f52 != null) {
                    ((C0894g5) interfaceC0879f52).a("NovatiqDataHandler", "Novatiq disabled. skip");
                }
                c1061r9 = new C1061r9(yj.j0.g());
            } else {
                c1061r9 = new C1061r9(yj.j0.i(xj.u.a("n-h-id", c1089t9.f22984c)));
            }
        }
        C1061r9 c1061r92 = c1061r9;
        InterfaceC0879f5 interfaceC0879f53 = this.f21876j;
        AdConfig adConfig3 = this.f21868b;
        if (adConfig3 != null) {
            z10 = adConfig3.getApplyGzipReq();
        } else {
            z10 = false;
        }
        S s10 = new S(str, kc2, jSONArray, y10, c1061r92, interfaceC0879f53, z10);
        s10.C = this.f21886t.i();
        s10.B = q();
        kotlin.jvm.internal.r.g("unifiedSdkJson", "<set-?>");
        s10.A = "unifiedSdkJson";
        s10.D = o();
        Y6 y62 = this.F;
        int i11 = Ec.DEFAULT_TIMEOUT;
        if (y62 != null && (num2 = y62.f22110d) != null) {
            i10 = num2.intValue();
        } else {
            i10 = 15000;
        }
        s10.f22676p = i10;
        Y6 y63 = this.F;
        if (y63 != null && (num = y63.f22110d) != null) {
            i11 = num.intValue();
        }
        s10.f22677q = i11;
        s10.f22675o = X();
        return s10;
    }

    public final void i() {
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).a("Q0", C0.a("Q0", "TAG", "fireAdServedBeacon ", this));
        }
        InterfaceC1135x k10 = k();
        if (k10 == null) {
            return;
        }
        k10.a((byte) 2, null);
    }

    public Ec i0() {
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).c("Q0", C0.a("Q0", "TAG", "provideTimeoutConfigurations ", this));
        }
        Ec ec2 = this.f21870d;
        kotlin.jvm.internal.r.d(ec2);
        return ec2;
    }

    public final AdConfig j() {
        return this.f21868b;
    }

    public abstract void j0();

    public final InterfaceC1135x k() {
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).c("Q0", C0.a("Q0", "TAG", "adMarkupContainer getter ", this));
        }
        byte b10 = this.f21867a;
        String E = E();
        int hashCode = E.hashCode();
        if (hashCode != -1084172778) {
            if (hashCode != 3213227) {
                if (hashCode == 1236050372 && E.equals("htmlUrl") && b10 != 0 && 1 != b10 && 3 != b10 && 8 != b10) {
                    return w();
                }
            } else if (E.equals("html") && b10 != 0 && 1 != b10 && 3 != b10 && 8 != b10) {
                return w();
            }
        } else if (E.equals("inmobiJson") && b10 != 0 && 1 != b10 && 3 != b10 && 2 != b10) {
            return this.f21874h;
        }
        return null;
    }

    public void k0() {
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).a("Q0", C0.a("Q0", "TAG", "resetContainersForNextAd ", this));
        }
        C1087t7 c1087t7 = this.f21874h;
        if (c1087t7 != null) {
            c1087t7.b();
        }
        this.f21874h = null;
        int size = this.f21873g.size();
        int i10 = this.f21890x;
        if (size > i10 && this.f21873g.get(i10) != null) {
            a(this.f21890x, false);
        }
    }

    public final AdMetaInfo l() {
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).c("Q0", C0.a("Q0", "TAG", "adMetaInfo getter ", this));
        }
        C0903h m10 = m();
        if (m10 != null) {
            return m10.d();
        }
        return null;
    }

    public final C1100u6 l0() {
        String str;
        String str2;
        String str3;
        boolean z10;
        String str4;
        String t10;
        Boolean o10;
        String w10;
        String p10;
        String s10;
        long l10 = this.f21886t.l();
        C0903h u10 = u();
        if (u10 == null || (s10 = u10.s()) == null) {
            str = "";
        } else {
            str = s10;
        }
        String valueOf = String.valueOf(this.f21886t.m());
        String q10 = q();
        String E = E();
        C0903h u11 = u();
        if (u11 == null || (p10 = u11.p()) == null) {
            str2 = "";
        } else {
            str2 = p10;
        }
        C0903h u12 = u();
        if (u12 == null || (w10 = u12.w()) == null) {
            str3 = "";
        } else {
            str3 = w10;
        }
        C1136x0 c1136x0 = this.f21887u;
        if (c1136x0 != null && (o10 = c1136x0.o()) != null) {
            z10 = o10.booleanValue();
        } else {
            z10 = false;
        }
        boolean z11 = z10;
        C0903h u13 = u();
        if (u13 == null || (t10 = u13.t()) == null) {
            str4 = "";
        } else {
            str4 = t10;
        }
        return new C1100u6(l10, str, valueOf, q10, E, str2, str3, z11, str4);
    }

    public final C0903h m() {
        return a(0);
    }

    public final void m0() {
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            kotlin.jvm.internal.r.f("Q0", "TAG");
            ((C0894g5) interfaceC0879f5).d("Q0", "AdUnit " + this + " state - FAILED");
        }
        d((byte) 3);
        b((byte) 1);
    }

    public final String n() {
        C1136x0 c1136x0 = this.f21887u;
        if (c1136x0 != null) {
            return c1136x0.c();
        }
        return null;
    }

    public final void n0() {
        kotlin.jvm.internal.r.f("Q0", "TAG");
        toString();
        String b10 = Kb.b();
        LinkedHashMap linkedHashMap = K2.f21604a;
        AdConfig adConfig = null;
        Config a10 = I2.a("ads", b10, null);
        if (a10 instanceof AdConfig) {
            adConfig = (AdConfig) a10;
        }
        this.f21868b = adConfig;
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).c("Q0", C0.a("Q0", "TAG", "timeOutConfiguration getter ", this));
        }
        AdConfig adConfig2 = this.f21868b;
        kotlin.jvm.internal.r.d(adConfig2);
        this.f21870d = adConfig2.getTimeouts();
        d((byte) 0);
        this.f21871e = new A0(this, this, this.f21886t);
        this.f21875i = new HashMap();
        this.f21877k = (byte) -1;
        this.f21878l = new Handler(Looper.getMainLooper());
        this.f21879m = false;
        this.f21888v = new C1162yc(this);
    }

    public HashMap o() {
        return new HashMap();
    }

    public final boolean o0() {
        xj.e0 e0Var;
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).c("Q0", C0.a("Q0", "TAG", "shouldBlockLoadAd ", this));
        }
        C0903h m10 = m();
        if (m10 != null && 4 == this.f21867a && !W()) {
            E0 r10 = r();
            if (r10 != null) {
                InterfaceC0879f5 interfaceC0879f52 = this.f21876j;
                if (interfaceC0879f52 != null) {
                    kotlin.jvm.internal.r.f("Q0", "TAG");
                    ((C0894g5) interfaceC0879f52).a("Q0", "ad is ready - load success");
                }
                f(r10);
                e0Var = xj.e0.f54843a;
            } else {
                e0Var = null;
            }
            if (e0Var == null) {
                b((short) 2188);
            }
            return true;
        } else if (m10 == null) {
            b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.AD_NO_LONGER_AVAILABLE), true, (short) 2131);
            InterfaceC0879f5 interfaceC0879f53 = this.f21876j;
            if (interfaceC0879f53 != null) {
                kotlin.jvm.internal.r.f("Q0", "TAG");
                ((C0894g5) interfaceC0879f53).b("Q0", "ad no longer available");
            }
            return true;
        } else if (2 != this.f21867a) {
            b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.AD_NO_LONGER_AVAILABLE), true, (short) 2132);
            InterfaceC0879f5 interfaceC0879f54 = this.f21876j;
            if (interfaceC0879f54 != null) {
                StringBuilder a10 = AbstractC0940j6.a("Q0", "TAG", "ad no longer available. state - ");
                a10.append((int) this.f21867a);
                ((C0894g5) interfaceC0879f54).b("Q0", a10.toString());
            }
            return true;
        } else if (W()) {
            b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.AD_NO_LONGER_AVAILABLE), true, (short) 2133);
            InterfaceC0879f5 interfaceC0879f55 = this.f21876j;
            if (interfaceC0879f55 != null) {
                kotlin.jvm.internal.r.f("Q0", "TAG");
                ((C0894g5) interfaceC0879f55).b("Q0", "ad is expired");
            }
            return true;
        } else {
            return false;
        }
    }

    public final A0 p() {
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).c("Q0", C0.a("Q0", "TAG", "adStore getter ", this));
        }
        if (this.f21871e == null) {
            this.f21871e = new A0(this, this, this.f21886t);
        }
        A0 a02 = this.f21871e;
        kotlin.jvm.internal.r.d(a02);
        return a02;
    }

    public final boolean p0() {
        AdConfig adConfig;
        if (kotlin.jvm.internal.r.b(this.f21886t.m(), "AB") && (adConfig = this.f21868b) != null && adConfig.getSkipNetCheckHB()) {
            return true;
        }
        return false;
    }

    public abstract String q();

    public void q0() {
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).c("Q0", C0.a("Q0", "TAG", "signalAvailabilityChange ", this));
        }
    }

    public final E0 r() {
        InterfaceC0879f5 interfaceC0879f5;
        InterfaceC0879f5 interfaceC0879f52 = this.f21876j;
        if (interfaceC0879f52 != null) {
            ((C0894g5) interfaceC0879f52).c("Q0", C0.a("Q0", "TAG", "adUnitEventListener getter ", this));
        }
        E0 e02 = (E0) this.f21872f.get();
        if (e02 == null && (interfaceC0879f5 = this.f21876j) != null) {
            ((C0894g5) interfaceC0879f5).b("InMobi", "Listener was garbage collected. Unable to give callback");
        }
        return e02;
    }

    public void r0() {
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).c("Q0", C0.a("Q0", "TAG", "signalSuccess ", this));
        }
    }

    public final S0 s() {
        return this.I;
    }

    public final void s0() {
        String str;
        LinkedList<C0903h> f10;
        C0903h c0903h;
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).c("Q0", C0.a("Q0", "TAG", "startLoadingHTMLAd ", this));
        }
        Ya ya2 = null;
        try {
            e(this.f21889w);
            InterfaceC0879f5 interfaceC0879f52 = this.f21876j;
            if (interfaceC0879f52 != null) {
                kotlin.jvm.internal.r.f("Q0", "TAG");
                StringBuilder sb2 = new StringBuilder("Loading ad with impressionId : ");
                C1136x0 c1136x0 = this.f21887u;
                if (c1136x0 != null && (f10 = c1136x0.f()) != null && (c0903h = f10.get(this.f21889w)) != null) {
                    str = c0903h.s();
                } else {
                    str = null;
                }
                sb2.append(str);
                ((C0894g5) interfaceC0879f52).a("Q0", sb2.toString());
            }
            Ya ya3 = (Ya) this.f21873g.get(this.f21889w);
            String E = E();
            if (kotlin.jvm.internal.r.b(E, "html")) {
                InterfaceC0879f5 interfaceC0879f53 = this.f21876j;
                if (interfaceC0879f53 != null) {
                    kotlin.jvm.internal.r.f("Q0", "TAG");
                    ((C0894g5) interfaceC0879f53).a("Q0", "loading into weview for " + E());
                }
                if (ya3 != null) {
                    ya3.c(c(this.f21889w));
                }
            } else if (kotlin.jvm.internal.r.b(E, "htmlUrl")) {
                InterfaceC0879f5 interfaceC0879f54 = this.f21876j;
                if (interfaceC0879f54 != null) {
                    kotlin.jvm.internal.r.f("Q0", "TAG");
                    ((C0894g5) interfaceC0879f54).a("Q0", "loading into weview for " + E());
                }
                if (ya3 != null) {
                    ya3.d(c(this.f21889w));
                }
            }
            a(true, ya3);
            if (ya3 != null && kotlin.jvm.internal.r.b(E(), "htmlUrl")) {
                k(ya3);
            }
        } catch (Exception e10) {
            InterfaceC0879f5 interfaceC0879f55 = this.f21876j;
            if (interfaceC0879f55 != null) {
                ((C0894g5) interfaceC0879f55).a("Q0", Ed.a(e10, AbstractC0940j6.a("Q0", "TAG", "Loading ad markup into container encountered an unexpected error: ")));
            }
            C1127w5 c1127w5 = C1127w5.f23075a;
            C1127w5.f23078d.a(AbstractC0834c5.a(e10, BoxEvent.TYPE));
            int i10 = this.f21889w;
            if (i10 >= 0 && i10 < this.f21873g.size()) {
                ya2 = (Ya) this.f21873g.get(this.f21889w);
            }
            a(ya2, (short) 2135);
        }
    }

    public final Context t() {
        WeakReference weakReference = this.f21869c;
        if (weakReference != null) {
            return (Context) weakReference.get();
        }
        return null;
    }

    public final void t0() {
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).c("Q0", C0.a("Q0", "TAG", "submitAdLoadCalled ", this));
        }
        HashMap hashMap = new HashMap();
        c(hashMap);
        c("AdLoadCalled", hashMap);
    }

    public final C0903h u() {
        if (this.A) {
            return a(this.f21889w);
        }
        return m();
    }

    public final void u0() {
        Boolean o10;
        String p10;
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            StringBuilder a10 = AbstractC0940j6.a("Q0", "TAG", "submitAdLoadSuccessfulEvent ADunit markuptype : ");
            a10.append(E());
            a10.append(' ');
            a10.append(this);
            ((C0894g5) interfaceC0879f5).c("Q0", a10.toString());
        }
        HashMap hashMap = new HashMap();
        long j10 = this.I.f21945c;
        ScheduledExecutorService scheduledExecutorService = Xc.f22080a;
        hashMap.put("latency", Long.valueOf(SystemClock.elapsedRealtime() - j10));
        hashMap.put("markupType", E());
        C0903h u10 = u();
        if (u10 != null && (p10 = u10.p()) != null) {
            hashMap.put("creativeType", "\"" + p10 + '\"');
        }
        K5 k52 = this.E;
        if (k52 != null) {
            hashMap.put("retryCount", Integer.valueOf(k52.f21616b));
        }
        C1136x0 c1136x0 = this.f21887u;
        if (c1136x0 != null && (o10 = c1136x0.o()) != null) {
            hashMap.put("isRewarded", o10);
        }
        if (S().length() > 0) {
            hashMap.put("metadataBlob", S());
        }
        c(hashMap);
        c("AdLoadSuccessful", hashMap);
    }

    public final A v() {
        return this.C;
    }

    public final void v0() {
        String p10;
        Boolean o10;
        HashMap hashMap = new HashMap();
        c(hashMap);
        hashMap.put("markupType", E());
        long j10 = this.I.f21950h;
        ScheduledExecutorService scheduledExecutorService = Xc.f22080a;
        hashMap.put("latency", Long.valueOf(SystemClock.elapsedRealtime() - j10));
        hashMap.put("metadataBlob", S());
        K5 k52 = this.E;
        if (k52 != null) {
            hashMap.put("retryCount", Integer.valueOf(k52.f21616b));
        }
        C1136x0 c1136x0 = this.f21887u;
        if (c1136x0 != null && (o10 = c1136x0.o()) != null) {
            hashMap.put("isRewarded", o10);
        }
        C0903h u10 = u();
        if (u10 != null && (p10 = u10.p()) != null) {
            hashMap.put("creativeType", "\"" + p10 + '\"');
        }
        c("ParseSuccess", hashMap);
    }

    public Ya w() {
        if (this.f21873g.size() > 0 && this.f21890x < this.f21873g.size()) {
            return (Ya) this.f21873g.get(this.f21890x);
        }
        return null;
    }

    public final void w0() {
        C0903h m10;
        Boolean o10;
        String p10;
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).c("Q0", C0.a("Q0", "TAG", "submitAdShowCalled ", this));
        }
        S0 s02 = this.I;
        s02.getClass();
        s02.f21947e = SystemClock.elapsedRealtime();
        HashMap hashMap = new HashMap();
        hashMap.put("markupType", E());
        long j10 = this.I.f21951i;
        ScheduledExecutorService scheduledExecutorService = Xc.f22080a;
        hashMap.put("latency", Long.valueOf(SystemClock.elapsedRealtime() - j10));
        if (this.A) {
            m10 = a(this.f21890x);
        } else {
            m10 = m();
        }
        if (m10 != null && (p10 = m10.p()) != null) {
            hashMap.put("creativeType", "\"" + p10 + '\"');
        }
        C1136x0 c1136x0 = this.f21887u;
        if (c1136x0 != null && (o10 = c1136x0.o()) != null) {
            hashMap.put("isRewarded", o10);
        }
        if (S().length() > 0) {
            hashMap.put("metadataBlob", S());
        }
        c(hashMap);
        c("AdShowCalled", hashMap);
    }

    public final Ya x() {
        return this.f21880n;
    }

    public final void x0() {
        C0903h m10;
        Boolean o10;
        String p10;
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).c("Q0", C0.a("Q0", "TAG", "submitAdShowSuccess ", this));
        }
        HashMap hashMap = new HashMap();
        long j10 = this.I.f21947e;
        ScheduledExecutorService scheduledExecutorService = Xc.f22080a;
        hashMap.put("latency", Long.valueOf(SystemClock.elapsedRealtime() - j10));
        hashMap.put("markupType", E());
        if (this.A) {
            m10 = a(this.f21890x);
        } else {
            m10 = m();
        }
        if (m10 != null && (p10 = m10.p()) != null) {
            hashMap.put("creativeType", "\"" + p10 + '\"');
        }
        C1136x0 c1136x0 = this.f21887u;
        if (c1136x0 != null && (o10 = c1136x0.o()) != null) {
            hashMap.put("isRewarded", o10);
        }
        if (S().length() > 0) {
            hashMap.put("metadataBlob", S());
        }
        c(hashMap);
        c("AdShowSuccessful", hashMap);
    }

    public final C1136x0 y() {
        return this.f21887u;
    }

    public final void y0() {
        HashMap hashMap = new HashMap();
        c(hashMap);
        c("AdGetSignalsCalled", hashMap);
    }

    public final int z() {
        return this.f21889w;
    }

    public final void z0() {
        C0903h m10;
        Boolean o10;
        String p10;
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            StringBuilder a10 = AbstractC0940j6.a("Q0", "TAG", "submitRenderSuccessEvent ADunit markuptype : ");
            a10.append(E());
            a10.append(' ');
            a10.append(this);
            ((C0894g5) interfaceC0879f5).c("Q0", a10.toString());
        }
        HashMap hashMap = new HashMap();
        long j10 = this.I.f21949g;
        ScheduledExecutorService scheduledExecutorService = Xc.f22080a;
        hashMap.put("latency", Long.valueOf(SystemClock.elapsedRealtime() - j10));
        hashMap.put("markupType", E());
        if (this.A) {
            m10 = a(this.f21890x);
        } else {
            m10 = m();
        }
        if (m10 != null && (p10 = m10.p()) != null) {
            hashMap.put("creativeType", "\"" + p10 + '\"');
        }
        K5 k52 = this.E;
        if (k52 != null) {
            hashMap.put("retryCount", Integer.valueOf(k52.f21616b));
        }
        hashMap.put("plType", Byte.valueOf(J()));
        C1136x0 c1136x0 = this.f21887u;
        if (c1136x0 != null && (o10 = c1136x0.o()) != null) {
            hashMap.put("isRewarded", o10);
        }
        if (S().length() > 0) {
            hashMap.put("metadataBlob", S());
        }
        c(hashMap);
        c((Map) hashMap);
        c("RenderSuccess", hashMap);
    }

    public final void e(C1136x0 c1136x0) {
        this.f21887u = c1136x0;
    }

    public final void g(E0 e02) {
        Boolean o10;
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).c("Q0", C0.a("Q0", "TAG", "adUnitEventListener setter ", this));
        }
        WeakReference weakReference = new WeakReference(e02);
        this.f21872f = weakReference;
        String q10 = q();
        C1136x0 c1136x0 = this.f21887u;
        N n10 = new N(weakReference, q10, (c1136x0 == null || (o10 = c1136x0.o()) == null) ? false : o10.booleanValue());
        this.D = n10;
        InterfaceC0879f5 logger = this.f21876j;
        if (logger != null) {
            kotlin.jvm.internal.r.g(logger, "logger");
            n10.f21738f = logger;
        }
    }

    @Override // com.inmobi.media.AbstractC0810ab
    public void h(final Ya renderView) {
        kotlin.jvm.internal.r.g(renderView, "renderView");
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).a("Q0", C0.a("Q0", "TAG", "onRenderViewSignaledAdReady ", this));
        }
        if (!this.f21881o && t() != null) {
            Handler handler = this.f21878l;
            if (handler != null) {
                handler.post(new Runnable() { // from class: af.e2
                    @Override // java.lang.Runnable
                    public final void run() {
                        Q0.c(Q0.this, renderView);
                    }
                });
                return;
            } else {
                b((short) 2187);
                return;
            }
        }
        b((short) 2186);
    }

    @Override // com.inmobi.media.AbstractC0810ab
    public void j(Ya renderView) {
        kotlin.jvm.internal.r.g(renderView, "renderView");
        byte b10 = this.f21867a;
        if (b10 == 2) {
            C0();
            b((byte) 1);
            E0 r10 = r();
            InMobiAdRequestStatus inMobiAdRequestStatus = new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR);
            if (r10 != null) {
                r10.a(this, inMobiAdRequestStatus);
            } else {
                InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
                if (interfaceC0879f5 != null) {
                    ((C0894g5) interfaceC0879f5).a();
                }
            }
            b((short) 2238);
            renderView.b();
        } else if (b10 == 4) {
            n(renderView);
            renderView.b();
            b((byte) 4);
        } else if (b10 == 6 || b10 == 7) {
            o(renderView);
        } else {
            InterfaceC0879f5 interfaceC0879f52 = this.f21876j;
            if (interfaceC0879f52 != null) {
                StringBuilder a10 = AbstractC0940j6.a("Q0", "TAG", "onUnloadCalled - invalid state - ");
                a10.append((int) this.f21867a);
                ((C0894g5) interfaceC0879f52).b("Q0", a10.toString());
            }
        }
    }

    public void m(Ya ya2) {
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            StringBuilder a10 = AbstractC0940j6.a("Q0", "TAG", "Render view signaled ad ready, for index ");
            a10.append(this.f21873g.indexOf(ya2));
            a10.append(' ');
            a10.append(this);
            ((C0894g5) interfaceC0879f5).a("Q0", a10.toString());
        }
        InterfaceC0879f5 interfaceC0879f52 = this.f21876j;
        if (interfaceC0879f52 != null) {
            kotlin.jvm.internal.r.f("Q0", "TAG");
            ((C0894g5) interfaceC0879f52).a("Q0", "==== CHECKPOINT REACHED - LOAD SUCCESS ====");
        }
        InterfaceC0879f5 interfaceC0879f53 = this.f21876j;
        if (interfaceC0879f53 != null) {
            ((C0894g5) interfaceC0879f53).b();
        }
    }

    public void n(Ya renderView) {
        int l10;
        kotlin.jvm.internal.r.g(renderView, "renderView");
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            kotlin.jvm.internal.r.f("Q0", "TAG");
            ((C0894g5) interfaceC0879f5).c("Q0", "onAdUnloadedAfterLoadSuccess");
        }
        if (this.A && (l10 = l(renderView)) > this.f21890x) {
            this.f21892z.remove(Integer.valueOf(l10));
        } else {
            C0();
        }
    }

    public void o(Ya renderView) {
        kotlin.jvm.internal.r.g(renderView, "renderView");
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            kotlin.jvm.internal.r.f("Q0", "TAG");
            ((C0894g5) interfaceC0879f5).c("Q0", "onAdUnloadedAfterShowSuccess");
        }
        renderView.a();
        b((byte) 4);
    }

    public final void b(boolean z10) {
        this.f21879m = z10;
    }

    public final void e(int i10) {
        Ya ya2;
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).a("Q0", C0.a("Q0", "TAG", "initializeHtmlAdContainer ", this));
        }
        Context t10 = t();
        if (t10 == null) {
            return;
        }
        try {
            if (this.f21873g.get(i10) == null || ((ya2 = (Ya) this.f21873g.get(i10)) != null && ya2.D.get())) {
                C0903h a10 = a(i10);
                C0825bb a11 = a(i10, a10);
                byte J = J();
                HashMap hashMap = this.f21875i;
                Set set = hashMap != null ? (Set) hashMap.get(Integer.valueOf(i10)) : null;
                C0903h a12 = a(i10);
                Ya ya3 = new Ya(t10, J, set, a12 != null ? a12.s() : null, false, (a10 == null || (r6 = a10.t()) == null) ? "DEFAULT" : "DEFAULT", 0L, a11, this.f21876j, 80);
                String p10 = a10 != null ? a10.p() : null;
                InterfaceC0879f5 interfaceC0879f52 = ya3.f22137i;
                if (interfaceC0879f52 != null) {
                    String TAG = Ya.P0;
                    kotlin.jvm.internal.r.f(TAG, "TAG");
                    ((C0894g5) interfaceC0879f52).c(TAG, "creativeType " + ya3 + ' ' + p10);
                }
                ya3.f22154q0 = p10;
                ya3.setMarkupTypeAdUnit((a10 == null || (r6 = a10.u()) == null) ? "html" : "html");
                this.f21873g.set(i10, ya3);
                if (kotlin.jvm.internal.r.b(this.f21886t.b(), "banner") || kotlin.jvm.internal.r.b(this.f21886t.b(), "audio")) {
                    ya3.setAdSize(this.f21886t.a());
                }
                ya3.setAdType(this.f21886t.b());
                ya3.setImmersiveMode(b(a10));
                AdConfig adConfig = this.f21868b;
                kotlin.jvm.internal.r.d(adConfig);
                ya3.a(this, adConfig);
                ya3.setAdPodHandler(this);
                ya3.setPlacementId(this.f21886t.l());
                ya3.setAllowAutoRedirection(b(i10));
                ya3.setContentURL(this.f21886t.e());
                AdMetaInfo l10 = l();
                if (l10 != null) {
                    ya3.setCreativeId(l10.getCreativeID());
                }
                if (this.f21886t.p()) {
                    ya3.e();
                }
                ya3.setTelemetryManagerMap(this.H);
                InterfaceC0879f5 interfaceC0879f53 = ya3.f22137i;
                if (interfaceC0879f53 != null) {
                    String str = Ya.P0;
                    ((C0894g5) interfaceC0879f53).c(str, Wa.a(ya3, str, "TAG", "initContextualData "));
                }
                ya3.I0 = new Z2(a10, ya3.L);
                a(a10, ya3);
                WatermarkData watermarkData = this.J;
                if (watermarkData != null) {
                    ya3.setWatermark(watermarkData);
                }
            }
        } catch (Exception e10) {
            a((Ya) this.f21873g.get(this.f21889w), (short) 2136);
            InterfaceC0879f5 interfaceC0879f54 = this.f21876j;
            if (interfaceC0879f54 != null) {
                kotlin.jvm.internal.r.f("Q0", "TAG");
                ((C0894g5) interfaceC0879f54).a("Q0", "Exception while initializing WebView", e10);
            }
            C1127w5 c1127w5 = C1127w5.f23075a;
            C1127w5.f23078d.a(AbstractC0834c5.a(e10, BoxEvent.TYPE));
        }
    }

    public final boolean b(C0903h c0903h) {
        C1039q0 q10;
        AdConfig.RenderingConfig rendering;
        AdConfig adConfig = this.f21868b;
        boolean z10 = false;
        boolean enableImmersive = (adConfig == null || (rendering = adConfig.getRendering()) == null) ? false : rendering.getEnableImmersive();
        boolean z11 = N3.f21752i;
        boolean a10 = (c0903h == null || (q10 = c0903h.q()) == null) ? false : q10.a(false);
        if (enableImmersive && z11 && a10) {
            z10 = true;
        }
        if (!z10) {
            b(enableImmersive, z11, a10);
        }
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            kotlin.jvm.internal.r.f("Q0", "TAG");
            ((C0894g5) interfaceC0879f5).a("Q0", "Immersive support - config, device, adResponse - (" + enableImmersive + ' ' + z11 + ' ' + a10 + ')');
        }
        return z10;
    }

    public final Set d(int i10) {
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).c("Q0", C0.a("Q0", "TAG", "getViewabilityTrackers ", this));
        }
        HashMap hashMap = this.f21875i;
        if (hashMap != null) {
            return (Set) hashMap.get(Integer.valueOf(i10));
        }
        return null;
    }

    public final void c(boolean z10) {
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).c("Q0", C0.a("Q0", "TAG", "setIsAssetReady ", this));
        }
        this.f21882p = z10;
    }

    @Override // com.inmobi.media.AbstractC0810ab
    public void i(Ya renderView) {
        kotlin.jvm.internal.r.g(renderView, "renderView");
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            StringBuilder a10 = AbstractC0940j6.a("Q0", "TAG", "RenderView visible, for index ");
            a10.append(this.f21873g.indexOf(renderView));
            a10.append(' ');
            a10.append(this);
            ((C0894g5) interfaceC0879f5).a("Q0", a10.toString());
        }
    }

    public int l(Ya renderView) {
        kotlin.jvm.internal.r.g(renderView, "renderView");
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).c("Q0", C0.a("Q0", "TAG", "getCurrentRenderingPodAdIndex ", this));
        }
        if (this.A) {
            int indexOf = this.f21873g.indexOf(renderView);
            InterfaceC0879f5 interfaceC0879f52 = this.f21876j;
            if (interfaceC0879f52 != null) {
                ((C0894g5) interfaceC0879f52).c("Q0", AbstractC1144x8.a("Q0", "TAG", "getCurrentRenderingPodAdIndex ", indexOf));
                return indexOf;
            }
            return indexOf;
        }
        return -1;
    }

    public final void h() {
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).c("Q0", C0.a("Q0", "TAG", "destroyAllContainer ", this));
        }
        int size = this.f21873g.size();
        for (int i10 = 0; i10 < size; i10++) {
            a(this, i10, false, 2, null);
        }
    }

    public final void d(E0 listener) {
        kotlin.jvm.internal.r.g(listener, "listener");
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).c("Q0", C0.a("Q0", "TAG", "onAdDisplayed ", this));
        }
        AdMetaInfo l10 = l();
        if (l10 == null) {
            InterfaceC0879f5 interfaceC0879f52 = this.f21876j;
            if (interfaceC0879f52 != null) {
                kotlin.jvm.internal.r.f("Q0", "TAG");
                ((C0894g5) interfaceC0879f52).b("Q0", "callback onAdDisplayed failed. ad meta info is null");
            }
            a(listener, (short) 85);
            return;
        }
        InterfaceC0879f5 interfaceC0879f53 = this.f21876j;
        if (interfaceC0879f53 != null) {
            kotlin.jvm.internal.r.f("Q0", "TAG");
            ((C0894g5) interfaceC0879f53).a("Q0", "callback - onAdDisplayed");
        }
        listener.a(l10);
    }

    public final void c(C1136x0 adSet) {
        kotlin.jvm.internal.r.g(adSet, "adSet");
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).c("Q0", C0.a("Q0", "TAG", "onAdFetchSuccessful ", this));
        }
        if (this.f21867a == 1) {
            this.f21887u = adSet;
        }
        if (!this.f21881o && t() != null) {
            a(adSet);
            return;
        }
        b((short) 2185);
        InterfaceC0879f5 interfaceC0879f52 = this.f21876j;
        if (interfaceC0879f52 != null) {
            kotlin.jvm.internal.r.f("Q0", "TAG");
            ((C0894g5) interfaceC0879f52).b("Q0", "adUnit is destroyed");
        }
    }

    @Override // com.inmobi.media.AbstractC0810ab
    public void f(Ya renderView) {
        kotlin.jvm.internal.r.g(renderView, "renderView");
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            StringBuilder a10 = AbstractC0940j6.a("Q0", "TAG", "RenderView completed loading ad content, for index ");
            a10.append(this.f21873g.indexOf(renderView));
            a10.append(' ');
            a10.append(this);
            ((C0894g5) interfaceC0879f5).a("Q0", a10.toString());
        }
    }

    public void g() {
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).a("Q0", C0.a("Q0", "TAG", "clear ", this));
        }
        if (this.f21881o) {
            return;
        }
        this.f21881o = true;
        Handler handler = this.f21878l;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        InterfaceC0879f5 interfaceC0879f52 = this.f21876j;
        if (interfaceC0879f52 != null) {
            ((C0894g5) interfaceC0879f52).a("Q0", C0.a("Q0", "TAG", "clearAdPods ", this));
        }
        if (this.A) {
            h();
            this.f21873g.clear();
            this.f21889w = 0;
            this.f21890x = 0;
            this.f21892z.clear();
        }
        K5 k52 = this.E;
        if (k52 != null) {
            k52.f21616b = 0;
        }
        HashMap hashMap = this.f21875i;
        if (hashMap != null) {
            hashMap.clear();
        }
        k0();
        d((byte) 0);
        InterfaceC0879f5 interfaceC0879f53 = this.f21876j;
        if (interfaceC0879f53 != null) {
            kotlin.jvm.internal.r.f("Q0", "TAG");
            ((C0894g5) interfaceC0879f53).d("Q0", "AdUnit " + this + " state - CREATED");
        }
        A a10 = this.C;
        int hashCode = hashCode();
        a10.getClass();
        SparseArray sparseArray = A.f21289b;
        sparseArray.remove(hashCode);
        kotlin.jvm.internal.r.f("A", "TAG");
        sparseArray.size();
        this.f21883q = false;
        this.f21880n = null;
        this.f21879m = false;
        this.f21882p = false;
        this.f21884r = false;
        this.f21887u = null;
        this.A = false;
    }

    public final void k(Ya ya2) {
        List<String> c10;
        int indexOf = this.f21873g.indexOf(ya2);
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            kotlin.jvm.internal.r.f("Q0", "TAG");
            ((C0894g5) interfaceC0879f5).a("Q0", "fireLoadAdTokenUrlSuccessful : " + indexOf + ' ' + this);
        }
        C0903h a10 = a(indexOf);
        if (a10 == null || (c10 = a10.c(C0903h.LOAD_AD_TOKEN_URL)) == null) {
            return;
        }
        for (String str : c10) {
            C1096u2.f22993a.a(str, true, this.f21876j);
        }
    }

    public final void b(boolean z10, boolean z11, boolean z12) {
        xj.o<String, Short> a10 = a(z10, z11, z12);
        short shortValue = a10.b().shortValue();
        HashMap hashMap = new HashMap();
        hashMap.put("reason", a10.a());
        hashMap.put("errorCode", Short.valueOf(shortValue));
        c("ImmersiveNotSupported", hashMap);
    }

    public final void f() {
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).c("Q0", C0.a("Q0", "TAG", "checkInteractiveAndSignal ", this));
        }
        if (this.f21879m && this.f21882p && this.f21883q) {
            r0();
        }
    }

    public final boolean b(int i10) {
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            kotlin.jvm.internal.r.f("Q0", "TAG");
            ((C0894g5) interfaceC0879f5).c("Q0", "getAllowAutoRedirectionForIndex " + this + " index - " + i10);
        }
        C0903h a10 = a(i10);
        return a10 != null && a10.i();
    }

    public final void d(C1136x0 adSet) {
        kotlin.jvm.internal.r.g(adSet, "adSet");
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).c("Q0", C0.a("Q0", "TAG", "onAuctionNotClosed ", this));
        }
        if (this.f21881o || t() == null) {
            return;
        }
        InterfaceC0879f5 interfaceC0879f52 = this.f21876j;
        if (interfaceC0879f52 != null) {
            ((C0894g5) interfaceC0879f52).c("Q0", C0.a("Q0", "TAG", "handleAuctionNotClosed ", this));
        }
        if (this.f21867a == 1) {
            this.f21887u = adSet;
            this.A = adSet != null ? adSet.n() : false;
            E0 r10 = r();
            if (r10 != null) {
                r10.a(this.f21886t, adSet);
            }
        }
    }

    public static final void a(Context context, Q0 this$0) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        H9 h92 = G9.f21522a;
        AdConfig adConfig = this$0.f21868b;
        h92.getClass();
        try {
            if (!Omid.isActive()) {
                Omid.activate(context);
            } else {
                h92.a(adConfig);
            }
        } catch (Exception e10) {
            C1127w5 c1127w5 = C1127w5.f23075a;
            C1127w5.f23078d.a(AbstractC0834c5.a(e10, BoxEvent.TYPE));
        }
    }

    public void c(String monetizationContext) {
        kotlin.jvm.internal.r.g(monetizationContext, "monetizationContext");
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).c("Q0", C0.a("Q0", "TAG", "setMonetizationContext ", this));
        }
        this.f21886t.b(monetizationContext);
    }

    public final void f(int i10) {
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).c("Q0", C0.a("Q0", "TAG", "resetCurrentRenderingIndex ", this));
        }
        this.f21890x = i10;
    }

    public final int b(String str) {
        boolean K;
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).a("Q0", C0.a("Q0", "TAG", "parseViewabilityResponseValue ", this));
        }
        K = kotlin.text.u.K(str, "track_", false, 2, null);
        if (K) {
            str = str.substring(6);
            kotlin.jvm.internal.r.f(str, "this as java.lang.String).substring(startIndex)");
        }
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            return -1;
        }
    }

    public static /* synthetic */ void R() {
    }

    public static /* synthetic */ void U() {
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:44:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void c(com.inmobi.media.Q0 r9) {
        /*
            Method dump skipped, instructions count: 245
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.Q0.c(com.inmobi.media.Q0):void");
    }

    public final void b(InMobiAdRequestStatus requestStatus, boolean z10, short s10) {
        kotlin.jvm.internal.r.g(requestStatus, "requestStatus");
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            kotlin.jvm.internal.r.f("Q0", "TAG");
            ((C0894g5) interfaceC0879f5).b("Q0", "handleAdLoadFailure " + this + " errorCode - " + ((int) s10));
        }
        if (this.f21867a == 1 && z10) {
            InterfaceC0879f5 interfaceC0879f52 = this.f21876j;
            if (interfaceC0879f52 != null) {
                ((C0894g5) interfaceC0879f52).b("Q0", AbstractC1144x8.a("Q0", "TAG", "load failed - ", s10));
            }
            InterfaceC0879f5 interfaceC0879f53 = this.f21876j;
            if (interfaceC0879f53 != null) {
                kotlin.jvm.internal.r.f("Q0", "TAG");
                ((C0894g5) interfaceC0879f53).d("Q0", "AdUnit " + this + " state - FAILED");
            }
            d((byte) 3);
            b((byte) 1);
        }
        E0 r10 = r();
        if (r10 != null) {
            r10.a(this, requestStatus);
        } else {
            InterfaceC0879f5 interfaceC0879f54 = this.f21876j;
            if (interfaceC0879f54 != null) {
                ((C0894g5) interfaceC0879f54).a();
            }
        }
        if (s10 != 0) {
            b(s10);
        }
    }

    public void d(String podAdContext) {
        kotlin.jvm.internal.r.g(podAdContext, "podAdContext");
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).c("Q0", C0.a("Q0", "TAG", "setPodAdContext ", this));
        }
        if (this.A) {
            this.B = podAdContext;
        }
    }

    public static final /* synthetic */ void a(Q0 q02, C0903h c0903h, Ya ya2) {
        q02.getClass();
        a(c0903h, ya2);
    }

    public final void a(AdConfig adConfig) {
        this.f21868b = adConfig;
    }

    public final void a(Handler handler) {
        this.f21878l = handler;
    }

    public static final void d(Q0 this$0) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        if (6 == this$0.f21867a) {
            this$0.a(true, (short) 2158);
        }
    }

    public final void a(C1131w9 c1131w9) {
        this.f21885s = c1131w9;
    }

    public final void a(long j10) {
        this.f21891y = j10;
    }

    public final void a(TreeSet<Integer> treeSet) {
        kotlin.jvm.internal.r.g(treeSet, "<set-?>");
        this.f21892z = treeSet;
    }

    public final void d(boolean z10) {
        this.A = z10;
    }

    public final void a(Context context, Y adPlacement, E0 e02) {
        String placementType;
        String adTypes;
        TimeoutConfigurations$AdNonABConfig banner;
        Y6 y62;
        TimeoutConfigurations$AdPreloadConfig banner2;
        TimeoutConfigurations$AdABConfig banner3;
        InterfaceC0879f5 interfaceC0879f5;
        InterfaceC0879f5 interfaceC0879f52;
        InterfaceC0879f5 interfaceC0879f53;
        Boolean o10;
        kotlin.jvm.internal.r.g(context, "context");
        kotlin.jvm.internal.r.g(adPlacement, "adPlacement");
        kotlin.jvm.internal.r.f("Q0", "TAG");
        toString();
        a(context);
        WeakReference weakReference = new WeakReference(e02);
        this.f21872f = weakReference;
        String q10 = q();
        C1136x0 c1136x0 = this.f21887u;
        this.D = new N(weakReference, q10, (c1136x0 == null || (o10 = c1136x0.o()) == null) ? false : o10.booleanValue());
        this.f21886t = adPlacement;
        InterfaceC0879f5 interfaceC0879f54 = this.f21876j;
        if (interfaceC0879f54 != null) {
            ((C0894g5) interfaceC0879f54).a("Q0", C0.a("Q0", "TAG", "initTelemetry ", this));
        }
        this.H.put("AdImpressionSuccessful", this.I);
        InterfaceC0879f5 interfaceC0879f55 = this.f21876j;
        if (interfaceC0879f55 != null) {
            kotlin.jvm.internal.r.f("Q0", "TAG");
            ((C0894g5) interfaceC0879f55).c("Q0", "initInternetAvailabilityAdRetry");
        }
        if (this.f21868b == null && (interfaceC0879f53 = this.f21876j) != null) {
            kotlin.jvm.internal.r.f("Q0", "TAG");
            ((C0894g5) interfaceC0879f53).c("Q0", "adConfig is null");
            xj.e0 e0Var = xj.e0.f54843a;
        }
        if (this.f21886t.m() == null && (interfaceC0879f52 = this.f21876j) != null) {
            kotlin.jvm.internal.r.f("Q0", "TAG");
            ((C0894g5) interfaceC0879f52).c("Q0", "placement.placementType is null");
            xj.e0 e0Var2 = xj.e0.f54843a;
        }
        if (this.f21886t.b() == null && (interfaceC0879f5 = this.f21876j) != null) {
            kotlin.jvm.internal.r.f("Q0", "TAG");
            ((C0894g5) interfaceC0879f5).c("Q0", "placement.adType is null");
            xj.e0 e0Var3 = xj.e0.f54843a;
        }
        AdConfig adConfig = this.f21868b;
        if (adConfig != null && (placementType = this.f21886t.m()) != null && (adTypes = this.f21886t.b()) != null) {
            TimeoutConfigurations$MediationConfig mediationConfig = adConfig.getTimeouts().X();
            String d10 = Lb.d();
            kotlin.jvm.internal.r.g(mediationConfig, "mediationConfig");
            kotlin.jvm.internal.r.g(placementType, "placementType");
            kotlin.jvm.internal.r.g(adTypes, "adTypes");
            if (placementType.equals("AB")) {
                TimeoutConfigurations$ABConfig aBConfig = mediationConfig.getABConfig();
                int hashCode = adTypes.hashCode();
                if (hashCode == -1396342996) {
                    if (adTypes.equals("banner")) {
                        banner3 = aBConfig.getBanner();
                        y62 = new Y6(X6.a(d10, banner3.getRetryInterval()), X6.a(d10, banner3.getMaxRetries()), X6.a(d10, banner3.getLoadTimeout()), (Integer) null, 24);
                    }
                    banner3 = aBConfig.getBanner();
                    y62 = new Y6(X6.a(d10, banner3.getRetryInterval()), X6.a(d10, banner3.getMaxRetries()), X6.a(d10, banner3.getLoadTimeout()), (Integer) null, 24);
                } else if (hashCode == -1052618729) {
                    if (adTypes.equals("native")) {
                        banner3 = aBConfig.getNative();
                        y62 = new Y6(X6.a(d10, banner3.getRetryInterval()), X6.a(d10, banner3.getMaxRetries()), X6.a(d10, banner3.getLoadTimeout()), (Integer) null, 24);
                    }
                    banner3 = aBConfig.getBanner();
                    y62 = new Y6(X6.a(d10, banner3.getRetryInterval()), X6.a(d10, banner3.getMaxRetries()), X6.a(d10, banner3.getLoadTimeout()), (Integer) null, 24);
                } else if (hashCode == 104431) {
                    if (adTypes.equals("int")) {
                        banner3 = aBConfig.getInterstitial();
                        y62 = new Y6(X6.a(d10, banner3.getRetryInterval()), X6.a(d10, banner3.getMaxRetries()), X6.a(d10, banner3.getLoadTimeout()), (Integer) null, 24);
                    }
                    banner3 = aBConfig.getBanner();
                    y62 = new Y6(X6.a(d10, banner3.getRetryInterval()), X6.a(d10, banner3.getMaxRetries()), X6.a(d10, banner3.getLoadTimeout()), (Integer) null, 24);
                } else {
                    if (hashCode == 93166550 && adTypes.equals("audio")) {
                        banner3 = aBConfig.getAudio();
                        y62 = new Y6(X6.a(d10, banner3.getRetryInterval()), X6.a(d10, banner3.getMaxRetries()), X6.a(d10, banner3.getLoadTimeout()), (Integer) null, 24);
                    }
                    banner3 = aBConfig.getBanner();
                    y62 = new Y6(X6.a(d10, banner3.getRetryInterval()), X6.a(d10, banner3.getMaxRetries()), X6.a(d10, banner3.getLoadTimeout()), (Integer) null, 24);
                }
            } else if (placementType.equals("Preload")) {
                TimeoutConfigurations$PreloadConfig preloadConfig = mediationConfig.getPreloadConfig();
                int hashCode2 = adTypes.hashCode();
                if (hashCode2 == -1396342996) {
                    if (adTypes.equals("banner")) {
                        banner2 = preloadConfig.getBanner();
                        y62 = new Y6(X6.a(d10, banner2.getRetryInterval()), X6.a(d10, banner2.getMaxRetries()), X6.a(d10, banner2.getLoadTimeout()), Integer.valueOf(X6.a(d10, banner2.getMuttTimeout())), Integer.valueOf(X6.a(d10, banner2.getPreloadTimeout())));
                    }
                    banner2 = preloadConfig.getBanner();
                    y62 = new Y6(X6.a(d10, banner2.getRetryInterval()), X6.a(d10, banner2.getMaxRetries()), X6.a(d10, banner2.getLoadTimeout()), Integer.valueOf(X6.a(d10, banner2.getMuttTimeout())), Integer.valueOf(X6.a(d10, banner2.getPreloadTimeout())));
                } else if (hashCode2 == -1052618729) {
                    if (adTypes.equals("native")) {
                        banner2 = preloadConfig.getNative();
                        y62 = new Y6(X6.a(d10, banner2.getRetryInterval()), X6.a(d10, banner2.getMaxRetries()), X6.a(d10, banner2.getLoadTimeout()), Integer.valueOf(X6.a(d10, banner2.getMuttTimeout())), Integer.valueOf(X6.a(d10, banner2.getPreloadTimeout())));
                    }
                    banner2 = preloadConfig.getBanner();
                    y62 = new Y6(X6.a(d10, banner2.getRetryInterval()), X6.a(d10, banner2.getMaxRetries()), X6.a(d10, banner2.getLoadTimeout()), Integer.valueOf(X6.a(d10, banner2.getMuttTimeout())), Integer.valueOf(X6.a(d10, banner2.getPreloadTimeout())));
                } else if (hashCode2 == 104431) {
                    if (adTypes.equals("int")) {
                        banner2 = preloadConfig.getInterstitial();
                        y62 = new Y6(X6.a(d10, banner2.getRetryInterval()), X6.a(d10, banner2.getMaxRetries()), X6.a(d10, banner2.getLoadTimeout()), Integer.valueOf(X6.a(d10, banner2.getMuttTimeout())), Integer.valueOf(X6.a(d10, banner2.getPreloadTimeout())));
                    }
                    banner2 = preloadConfig.getBanner();
                    y62 = new Y6(X6.a(d10, banner2.getRetryInterval()), X6.a(d10, banner2.getMaxRetries()), X6.a(d10, banner2.getLoadTimeout()), Integer.valueOf(X6.a(d10, banner2.getMuttTimeout())), Integer.valueOf(X6.a(d10, banner2.getPreloadTimeout())));
                } else {
                    if (hashCode2 == 93166550 && adTypes.equals("audio")) {
                        banner2 = preloadConfig.getAudio();
                        y62 = new Y6(X6.a(d10, banner2.getRetryInterval()), X6.a(d10, banner2.getMaxRetries()), X6.a(d10, banner2.getLoadTimeout()), Integer.valueOf(X6.a(d10, banner2.getMuttTimeout())), Integer.valueOf(X6.a(d10, banner2.getPreloadTimeout())));
                    }
                    banner2 = preloadConfig.getBanner();
                    y62 = new Y6(X6.a(d10, banner2.getRetryInterval()), X6.a(d10, banner2.getMaxRetries()), X6.a(d10, banner2.getLoadTimeout()), Integer.valueOf(X6.a(d10, banner2.getMuttTimeout())), Integer.valueOf(X6.a(d10, banner2.getPreloadTimeout())));
                }
            } else {
                TimeoutConfigurations$NonABConfig nonABConfig = mediationConfig.getNonABConfig();
                int hashCode3 = adTypes.hashCode();
                if (hashCode3 == -1396342996) {
                    if (adTypes.equals("banner")) {
                        banner = nonABConfig.getBanner();
                        y62 = new Y6(X6.a(d10, banner.getRetryInterval()), X6.a(d10, banner.getMaxRetries()), X6.a(d10, banner.getLoadTimeout()), Integer.valueOf(X6.a(d10, banner.getMuttTimeout())), 16);
                    }
                    banner = nonABConfig.getBanner();
                    y62 = new Y6(X6.a(d10, banner.getRetryInterval()), X6.a(d10, banner.getMaxRetries()), X6.a(d10, banner.getLoadTimeout()), Integer.valueOf(X6.a(d10, banner.getMuttTimeout())), 16);
                } else if (hashCode3 == -1052618729) {
                    if (adTypes.equals("native")) {
                        banner = nonABConfig.getNative();
                        y62 = new Y6(X6.a(d10, banner.getRetryInterval()), X6.a(d10, banner.getMaxRetries()), X6.a(d10, banner.getLoadTimeout()), Integer.valueOf(X6.a(d10, banner.getMuttTimeout())), 16);
                    }
                    banner = nonABConfig.getBanner();
                    y62 = new Y6(X6.a(d10, banner.getRetryInterval()), X6.a(d10, banner.getMaxRetries()), X6.a(d10, banner.getLoadTimeout()), Integer.valueOf(X6.a(d10, banner.getMuttTimeout())), 16);
                } else if (hashCode3 == 104431) {
                    if (adTypes.equals("int")) {
                        banner = nonABConfig.getInterstitial();
                        y62 = new Y6(X6.a(d10, banner.getRetryInterval()), X6.a(d10, banner.getMaxRetries()), X6.a(d10, banner.getLoadTimeout()), Integer.valueOf(X6.a(d10, banner.getMuttTimeout())), 16);
                    }
                    banner = nonABConfig.getBanner();
                    y62 = new Y6(X6.a(d10, banner.getRetryInterval()), X6.a(d10, banner.getMaxRetries()), X6.a(d10, banner.getLoadTimeout()), Integer.valueOf(X6.a(d10, banner.getMuttTimeout())), 16);
                } else {
                    if (hashCode3 == 93166550 && adTypes.equals("audio")) {
                        banner = nonABConfig.getAudio();
                        y62 = new Y6(X6.a(d10, banner.getRetryInterval()), X6.a(d10, banner.getMaxRetries()), X6.a(d10, banner.getLoadTimeout()), Integer.valueOf(X6.a(d10, banner.getMuttTimeout())), 16);
                    }
                    banner = nonABConfig.getBanner();
                    y62 = new Y6(X6.a(d10, banner.getRetryInterval()), X6.a(d10, banner.getMaxRetries()), X6.a(d10, banner.getLoadTimeout()), Integer.valueOf(X6.a(d10, banner.getMuttTimeout())), 16);
                }
            }
            this.E = new K5(y62);
            this.F = y62;
        }
        O3 o32 = N3.f21744a;
        if (context != null && N3.f21751h == null) {
            N3.f21751h = Float.valueOf(new TextView(context).getTextSize());
            kotlin.jvm.internal.r.f("N3", "TAG");
        } else {
            kotlin.jvm.internal.r.f("N3", "TAG");
        }
        n0();
    }

    public final void b(C1136x0 adSet) {
        kotlin.jvm.internal.r.g(adSet, "adSet");
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).c("Q0", C0.a("Q0", "TAG", "loadResponse ", this));
        }
        c(adSet);
    }

    public void b(E0 e02) {
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).c("Q0", C0.a("Q0", "TAG", "handleAdScreenDisplayed ", this));
        }
    }

    @Override // com.inmobi.media.AbstractC0810ab
    public void g(final Ya renderView) {
        Handler handler;
        kotlin.jvm.internal.r.g(renderView, "renderView");
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).a("Q0", C0.a("Q0", "TAG", "onRenderViewSignaledAdFailed ", this));
        }
        if (this.f21881o || t() == null || (handler = this.f21878l) == null) {
            return;
        }
        handler.post(new Runnable() { // from class: af.h2
            @Override // java.lang.Runnable
            public final void run() {
                Q0.b(Q0.this, renderView);
            }
        });
    }

    public static final void b(Q0 this$0, Ya renderView) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        kotlin.jvm.internal.r.g(renderView, "$renderView");
        this$0.a(renderView, (short) 2137);
    }

    public void b(final Ya renderView, final short s10) {
        kotlin.jvm.internal.r.g(renderView, "renderView");
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).c("Q0", C0.a("Q0", "TAG", "onRenderViewError ", this));
        }
        if (this.f21881o || t() == null) {
            return;
        }
        try {
            Handler handler = this.f21878l;
            if (handler != null) {
                handler.post(new Runnable() { // from class: af.k2
                    @Override // java.lang.Runnable
                    public final void run() {
                        Q0.a(Q0.this, renderView, s10);
                    }
                });
            }
        } catch (Exception e10) {
            InterfaceC0879f5 interfaceC0879f52 = this.f21876j;
            if (interfaceC0879f52 != null) {
                ((C0894g5) interfaceC0879f52).b("Q0", Ed.a(e10, AbstractC0940j6.a("Q0", "TAG", "Loading ad markup into container encountered an unexpected error: ")));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0129  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final short c(com.inmobi.media.E0 r25) {
        /*
            Method dump skipped, instructions count: 369
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.Q0.c(com.inmobi.media.E0):short");
    }

    public final void e(E0 listener) {
        kotlin.jvm.internal.r.g(listener, "listener");
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).c("Q0", C0.a("Q0", "TAG", "onFetchSuccess ", this));
        }
        v0();
        AdMetaInfo l10 = l();
        if (l10 == null) {
            InterfaceC0879f5 interfaceC0879f52 = this.f21876j;
            if (interfaceC0879f52 != null) {
                kotlin.jvm.internal.r.f("Q0", "TAG");
                ((C0894g5) interfaceC0879f52).b("Q0", "ad meta info null. fail");
            }
            b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), true, (short) 2106);
            return;
        }
        InterfaceC0879f5 interfaceC0879f53 = this.f21876j;
        if (interfaceC0879f53 != null) {
            kotlin.jvm.internal.r.f("Q0", "TAG");
            ((C0894g5) interfaceC0879f53).a("Q0", "callback - onAdFetchSuccess");
        }
        listener.b(l10);
    }

    @Override // com.inmobi.media.AbstractC0810ab
    public void b(HashMap<Object, Object> rewards) {
        kotlin.jvm.internal.r.g(rewards, "rewards");
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).c("Q0", C0.a("Q0", "TAG", "onAdRewardActionCompleted ", this));
        }
        if (this.f21881o || t() == null) {
            return;
        }
        InterfaceC0879f5 interfaceC0879f52 = this.f21876j;
        if (interfaceC0879f52 != null) {
            kotlin.jvm.internal.r.f("Q0", "TAG");
            ((C0894g5) interfaceC0879f52).a("Q0", "Ad reward action completed. Params:" + rewards);
        }
        E0 r10 = r();
        if (r10 != null) {
            r10.b(rewards);
        }
    }

    public final boolean e(byte b10) {
        int Y;
        Integer num;
        long j10;
        Integer num2;
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).a("Q0", C0.a("Q0", "TAG", "startTimer ", this));
        }
        if (b10 == 0) {
            Y6 y62 = this.F;
            if (y62 != null && (num2 = y62.f22110d) != null) {
                Y = num2.intValue();
                j10 = Y;
            }
            j10 = 15000;
        } else if (b10 == 1) {
            Y6 y63 = this.F;
            if (y63 != null) {
                Y = y63.f22109c;
                j10 = Y;
            }
            j10 = 15000;
        } else {
            if (b10 == 2) {
                Y6 y64 = this.F;
                if (y64 != null && (num = y64.f22111e) != null) {
                    Y = num.intValue();
                }
                j10 = 15000;
            } else if (b10 == 4) {
                Ec ec2 = this.f21870d;
                kotlin.jvm.internal.r.d(ec2);
                Y = ec2.Y();
            } else {
                InterfaceC0879f5 interfaceC0879f52 = this.f21876j;
                if (interfaceC0879f52 != null) {
                    kotlin.jvm.internal.r.f("Q0", "TAG");
                    ((C0894g5) interfaceC0879f52).b("Q0", "Invalid value for timeOutScenario passed!. Please pass a valid value");
                }
                return false;
            }
            j10 = Y;
        }
        C1162yc c1162yc = this.f21888v;
        if (c1162yc != null) {
            kotlin.jvm.internal.r.f("yc", "TAG");
            if (c1162yc.f23137b.containsKey(Byte.valueOf(b10))) {
                kotlin.jvm.internal.r.f("yc", "TAG");
                Timer timer = (Timer) c1162yc.f23137b.get(Byte.valueOf(b10));
                if (timer != null) {
                    timer.cancel();
                    c1162yc.f23137b.remove(Byte.valueOf(b10));
                }
            }
            try {
                Timer timer2 = new Timer("yc");
                c1162yc.f23137b.put(Byte.valueOf(b10), timer2);
                timer2.schedule(new C1148xc(c1162yc, b10), j10);
                return true;
            } catch (InternalError e10) {
                kotlin.jvm.internal.r.f("yc", "TAG");
                e10.toString();
                return false;
            } catch (OutOfMemoryError unused) {
                kotlin.jvm.internal.r.f("yc", "TAG");
                I6.a((byte) 1, "yc", "Could not execute timer due to OutOfMemory.");
                c1162yc.f23136a.c(b10);
                return false;
            }
        }
        return false;
    }

    public final void b(short s10) {
        long j10;
        long elapsedRealtime;
        Boolean o10;
        String p10;
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).c("Q0", C0.a("Q0", "TAG", "submitAdLoadFailedEvent ", this));
        }
        HashMap hashMap = new HashMap();
        if (s10 == 2138 || s10 == 2109) {
            j10 = this.I.f21946d;
            ScheduledExecutorService scheduledExecutorService = Xc.f22080a;
            elapsedRealtime = SystemClock.elapsedRealtime();
        } else if (s10 == 2139) {
            j10 = this.I.f21949g;
            ScheduledExecutorService scheduledExecutorService2 = Xc.f22080a;
            elapsedRealtime = SystemClock.elapsedRealtime();
        } else {
            j10 = this.I.f21945c;
            ScheduledExecutorService scheduledExecutorService3 = Xc.f22080a;
            elapsedRealtime = SystemClock.elapsedRealtime();
        }
        hashMap.put("latency", Long.valueOf(elapsedRealtime - j10));
        hashMap.put("errorCode", Short.valueOf(s10));
        hashMap.put("markupType", E());
        C0903h u10 = u();
        if (u10 != null && (p10 = u10.p()) != null) {
            hashMap.put("creativeType", "\"" + p10 + '\"');
        }
        K5 k52 = this.E;
        if (k52 != null) {
            hashMap.put("retryCount", Integer.valueOf(k52.f21616b));
        }
        C1136x0 c1136x0 = this.f21887u;
        if (c1136x0 != null && (o10 = c1136x0.o()) != null) {
            hashMap.put("isRewarded", o10);
        }
        if (S().length() > 0) {
            hashMap.put("metadataBlob", S());
        }
        c(hashMap);
        c((Map) hashMap);
        c("AdLoadFailed", hashMap);
    }

    public final void b(Map<String, Object> payload) {
        Boolean o10;
        String p10;
        kotlin.jvm.internal.r.g(payload, "payload");
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).c("Q0", C0.a("Q0", "TAG", "submitServerError ", this));
        }
        if (this.f21871e == null) {
            return;
        }
        if (payload.get("reason") == null) {
            payload.put("reason", "");
        }
        C0903h u10 = u();
        if (u10 != null && (p10 = u10.p()) != null) {
            payload.put("creativeType", "\"" + p10 + '\"');
        }
        K5 k52 = this.E;
        if (k52 != null) {
            payload.put("retryCount", Integer.valueOf(k52.f21616b));
        }
        C1136x0 c1136x0 = this.f21887u;
        if (c1136x0 != null && (o10 = c1136x0.o()) != null) {
            payload.put("isRewarded", o10);
        }
        c(payload);
        A0 a02 = this.f21871e;
        kotlin.jvm.internal.r.d(a02);
        a02.a(payload);
    }

    public static final void c(Q0 this$0, Ya renderView) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        kotlin.jvm.internal.r.g(renderView, "$renderView");
        this$0.m(renderView);
    }

    @Override // com.inmobi.media.AbstractC0810ab
    public void c() {
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).c("Q0", C0.a("Q0", "TAG", "onAdScreenDisplayFailed ", this));
        }
        if (this.f21881o || t() == null) {
            return;
        }
        InterfaceC0879f5 interfaceC0879f52 = this.f21876j;
        if (interfaceC0879f52 != null) {
            kotlin.jvm.internal.r.f("Q0", "TAG");
            ((C0894g5) interfaceC0879f52).b("Q0", "Ad failed to display");
        }
        Handler handler = this.f21878l;
        if (handler != null) {
            handler.post(new Runnable() { // from class: af.i2
                @Override // java.lang.Runnable
                public final void run() {
                    Q0.d(Q0.this);
                }
            });
        }
    }

    public final void c(HashMap hashMap) {
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).c("Q0", C0.a("Q0", "TAG", "constructTelemetryPayload ", this));
        }
        hashMap.put("adType", q());
        hashMap.put("networkType", E3.q());
        hashMap.put("plId", Long.valueOf(this.f21886t.l()));
        String m10 = this.f21886t.m();
        if (m10 != null) {
            hashMap.put("plType", m10);
        }
    }

    public final void b(long j10) {
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).c("Q0", C0.a("Q0", "TAG", "submitAdGetSignalsSucceeded ", this));
        }
        this.f21884r = false;
        HashMap hashMap = new HashMap();
        hashMap.put("adType", q());
        hashMap.put("latency", Long.valueOf(System.currentTimeMillis() - j10));
        hashMap.put("networkType", E3.q());
        c("AdGetSignalsSucceeded", hashMap);
    }

    public final void c(short s10) {
        C0903h m10;
        Boolean o10;
        String p10;
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).c("Q0", C0.a("Q0", "TAG", "submitAdShowFailed ", this));
        }
        HashMap hashMap = new HashMap();
        long j10 = this.I.f21947e;
        ScheduledExecutorService scheduledExecutorService = Xc.f22080a;
        hashMap.put("latency", Long.valueOf(SystemClock.elapsedRealtime() - j10));
        hashMap.put("errorCode", Short.valueOf(s10));
        hashMap.put("markupType", E());
        if (this.A) {
            m10 = a(this.f21890x);
        } else {
            m10 = m();
        }
        if (m10 != null && (p10 = m10.p()) != null) {
            hashMap.put("creativeType", "\"" + p10 + '\"');
        }
        C1136x0 c1136x0 = this.f21887u;
        if (c1136x0 != null && (o10 = c1136x0.o()) != null) {
            hashMap.put("isRewarded", o10);
        }
        if (S().length() > 0) {
            hashMap.put("metadataBlob", S());
        }
        c(hashMap);
        c((Map) hashMap);
        c("AdShowFailed", hashMap);
    }

    public void a(Context context) {
        kotlin.jvm.internal.r.g(context, "context");
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).c("Q0", C0.a("Q0", "TAG", "setContext ", this));
        }
        this.f21869c = new WeakReference(context);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x005c, code lost:
        if (r6.equals("ServerNoFill") == false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0065, code lost:
        if (r6.equals("AdLoadFailed") == false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x006e, code lost:
        if (r6.equals("AdLoadSuccessful") == false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0075, code lost:
        if (r6.equals("ServerError") == false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x007c, code lost:
        if (r6.equals("ServerFill") == false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0085, code lost:
        if (r6.equals("RenderSuccess") != false) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0087, code lost:
        r0 = r5.E;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0089, code lost:
        if (r0 == null) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x008b, code lost:
        r7.put("retryCount", java.lang.Integer.valueOf(r0.f21616b));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void b(java.lang.String r6, java.util.Map<java.lang.String, java.lang.Object> r7) {
        /*
            r5 = this;
            java.lang.String r0 = "eventType"
            kotlin.jvm.internal.r.g(r6, r0)
            java.lang.String r0 = "kv"
            kotlin.jvm.internal.r.g(r7, r0)
            com.inmobi.media.f5 r0 = r5.f21876j
            java.lang.String r1 = "TAG"
            java.lang.String r2 = "Q0"
            if (r0 == 0) goto L32
            kotlin.jvm.internal.r.f(r2, r1)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "onTelemetryEvent "
            r3.<init>(r4)
            r3.append(r5)
            java.lang.String r4 = " adState="
            r3.append(r4)
            byte r4 = r5.f21867a
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            com.inmobi.media.g5 r0 = (com.inmobi.media.C0894g5) r0
            r0.c(r2, r3)
        L32:
            byte r0 = r5.f21867a
            r3 = 3
            if (r0 == r3) goto Lb8
            r3 = 8
            if (r0 == r3) goto Lb8
            com.inmobi.media.f5 r0 = r5.f21876j
            if (r0 == 0) goto L4a
            java.lang.String r3 = "addRetryCountToTelemetryEvent event - "
            java.lang.String r1 = com.inmobi.media.AbstractC0955k6.a(r2, r1, r3, r6)
            com.inmobi.media.g5 r0 = (com.inmobi.media.C0894g5) r0
            r0.c(r2, r1)
        L4a:
            int r0 = r6.hashCode()
            java.lang.String r1 = "ServerError"
            java.lang.String r2 = "ServerFill"
            switch(r0) {
                case -1959333523: goto L7f;
                case 167123846: goto L78;
                case 885222501: goto L71;
                case 925075267: goto L68;
                case 1881615718: goto L5f;
                case 1925668903: goto L56;
                default: goto L55;
            }
        L55:
            goto L96
        L56:
            java.lang.String r0 = "ServerNoFill"
            boolean r0 = r6.equals(r0)
            if (r0 != 0) goto L87
            goto L96
        L5f:
            java.lang.String r0 = "AdLoadFailed"
            boolean r0 = r6.equals(r0)
            if (r0 != 0) goto L87
            goto L96
        L68:
            java.lang.String r0 = "AdLoadSuccessful"
            boolean r0 = r6.equals(r0)
            if (r0 != 0) goto L87
            goto L96
        L71:
            boolean r0 = r6.equals(r1)
            if (r0 != 0) goto L87
            goto L96
        L78:
            boolean r0 = r6.equals(r2)
            if (r0 != 0) goto L87
            goto L96
        L7f:
            java.lang.String r0 = "RenderSuccess"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L96
        L87:
            com.inmobi.media.K5 r0 = r5.E
            if (r0 == 0) goto L96
            int r0 = r0.f21616b
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.String r3 = "retryCount"
            r7.put(r3, r0)
        L96:
            boolean r0 = kotlin.jvm.internal.r.b(r6, r2)
            if (r0 == 0) goto L9e
            r0 = 1
            goto La2
        L9e:
            boolean r0 = kotlin.jvm.internal.r.b(r6, r1)
        La2:
            if (r0 == 0) goto Lb5
            com.inmobi.media.h r0 = r5.u()
            if (r0 == 0) goto Lb5
            java.lang.String r0 = r0.p()
            if (r0 == 0) goto Lb5
            java.lang.String r1 = "creativeType"
            r7.put(r1, r0)
        Lb5:
            r5.c(r6, r7)
        Lb8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.Q0.b(java.lang.String, java.util.Map):void");
    }

    public final void a(InterfaceC0879f5 logger) {
        kotlin.jvm.internal.r.g(logger, "logger");
        this.f21876j = logger;
        A0 p10 = p();
        p10.getClass();
        kotlin.jvm.internal.r.g(logger, "logger");
        p10.f21296f = logger;
        N n10 = this.D;
        n10.getClass();
        kotlin.jvm.internal.r.g(logger, "logger");
        n10.f21738f = logger;
    }

    public final C0825bb a(int i10, C0903h c0903h) {
        Boolean o10;
        String w10;
        LinkedHashMap linkedHashMap = K2.f21604a;
        C0870eb c0870eb = new C0870eb(((TelemetryConfig) V4.a("telemetry", "null cannot be cast to non-null type com.inmobi.commons.core.configs.TelemetryConfig", null)).getMaxTemplateEvents());
        Y y10 = this.f21886t;
        String E = E();
        String str = (c0903h == null || (w10 = c0903h.w()) == null) ? "" : w10;
        K5 k52 = this.E;
        int i11 = k52 != null ? k52.f21616b : 0;
        C0903h u10 = u();
        String str2 = (u10 == null || (str2 = u10.p()) == null) ? "" : "";
        C0903h u11 = u();
        String str3 = (u11 == null || (str3 = u11.o()) == null) ? "" : "";
        C1136x0 c1136x0 = this.f21887u;
        return new C0825bb(y10, E, str, i11, str2, str3, (c1136x0 == null || (o10 = c1136x0.o()) == null) ? false : o10.booleanValue(), i10, this.I.f21952j, c0870eb);
    }

    public final void b(byte b10) {
        C1162yc c1162yc;
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).a("Q0", C0.a("Q0", "TAG", "cancelTimer ", this));
        }
        if (b10 == 1 && (c1162yc = this.f21888v) != null) {
            kotlin.jvm.internal.r.f("yc", "TAG");
            Timer timer = (Timer) c1162yc.f23137b.get((byte) 2);
            if (timer != null) {
                timer.cancel();
                c1162yc.f23137b.remove((byte) 2);
            }
        }
        C1162yc c1162yc2 = this.f21888v;
        if (c1162yc2 != null) {
            kotlin.jvm.internal.r.f("yc", "TAG");
            Timer timer2 = (Timer) c1162yc2.f23137b.get(Byte.valueOf(b10));
            if (timer2 != null) {
                timer2.cancel();
                c1162yc2.f23137b.remove(Byte.valueOf(b10));
            }
        }
    }

    public final void c(Map map) {
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).c("Q0", C0.a("Q0", "TAG", "updateIdsInTelemetryPayload ", this));
        }
        C0903h m10 = m();
        if (m10 != null) {
            map.put(ImpressionData.IMPRESSION_DATA_KEY_CREATIVE_ID, "\"" + m10.o() + '\"');
            map.put("impressionId", "\"" + m10.s() + '\"');
        }
    }

    public final void c(String eventType, Map<String, Object> kv) {
        kotlin.jvm.internal.r.g(eventType, "eventType");
        kotlin.jvm.internal.r.g(kv, "kv");
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).c("Q0", C0.a("Q0", "TAG", "submitTelemetryEvent ", this));
        }
        C0931ic c0931ic = C0931ic.f22580a;
        C0931ic.b(eventType, kv, EnumC0991mc.f22736a);
    }

    public final void b(int i10, boolean z10) {
        Ya ya2;
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).a("Q0", C0.a("Q0", "TAG", "fireAdPodShowResult ", this));
        }
        ArrayList list = this.f21873g;
        kotlin.jvm.internal.r.g(list, "list");
        if (i10 < 0 || i10 >= list.size() || (ya2 = (Ya) this.f21873g.get(i10)) == null) {
            return;
        }
        ya2.b(z10);
    }

    public void c(byte b10) {
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).b("Q0", C0.a("Q0", "TAG", "onOOM ", this));
        }
        if (b10 == 0) {
            a(this.f21886t, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.LOW_MEMORY), (short) 2110);
        } else if (b10 == 2 || b10 == 1) {
            byte b11 = this.f21867a;
            if (b11 == 0 || 1 == b11 || 2 == b11) {
                InterfaceC0879f5 interfaceC0879f52 = this.f21876j;
                if (interfaceC0879f52 != null) {
                    kotlin.jvm.internal.r.f("Q0", "TAG");
                    ((C0894g5) interfaceC0879f52).a("Q0", "onOOM INTERNAL_LOAD_TIME_OUT or PRE_LOAD_TIME_OUT");
                }
                this.G.removeCallbacksAndMessages(null);
                m0();
                b((short) 2112);
                E0 r10 = r();
                if (r10 != null) {
                    r10.a(this, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.LOW_MEMORY));
                }
            }
        } else if (b10 == 4) {
            E0 r11 = r();
            if (r11 != null) {
                r11.g();
            }
        } else if (b10 == 3) {
            InterfaceC0879f5 interfaceC0879f53 = this.f21876j;
            if (interfaceC0879f53 != null) {
                ((C0894g5) interfaceC0879f53).a("Q0", AbstractC1144x8.a("Q0", "TAG", "OOM Timeout scenario ignored for : ", b10));
            }
        } else {
            InterfaceC0879f5 interfaceC0879f54 = this.f21876j;
            if (interfaceC0879f54 != null) {
                ((C0894g5) interfaceC0879f54).a("Q0", AbstractC1144x8.a("Q0", "TAG", "OOM Timeout scenario ignored for : ", b10));
            }
        }
    }

    public final xj.o<String, Short> a(boolean z10, boolean z11, boolean z12) {
        Short sh2;
        StringBuilder sb2 = new StringBuilder("Immersive not supported on");
        BitSet bitSet = new BitSet(3);
        ArrayList arrayList = new ArrayList();
        if (!z10) {
            arrayList.add(" config");
            bitSet.set(0);
        }
        if (!z11) {
            arrayList.add(" device");
            bitSet.set(1);
        }
        if (!z12) {
            arrayList.add(" ad");
            bitSet.set(2);
        }
        sb2.append(yj.p.S(arrayList, SchemaConstants.SEPARATOR_COMMA, null, null, 0, null, null, 62, null));
        kotlin.jvm.internal.r.g(bitSet, "bitSet");
        if (bitSet.get(0) && bitSet.get(1) && bitSet.get(2)) {
            sh2 = (short) 2202;
        } else if (bitSet.get(0) && bitSet.get(1)) {
            sh2 = (short) 2200;
        } else if (bitSet.get(0) && bitSet.get(2)) {
            sh2 = (short) 2199;
        } else if (bitSet.get(1) && bitSet.get(2)) {
            sh2 = (short) 2201;
        } else if (bitSet.get(0)) {
            sh2 = (short) 2196;
        } else if (bitSet.get(1)) {
            sh2 = (short) 2197;
        } else {
            sh2 = bitSet.get(2) ? (short) 2198 : null;
        }
        short shortValue = sh2 != null ? sh2.shortValue() : (short) -1;
        if (shortValue == -1) {
            return new xj.o<>("Invalid Reason", (short) -1);
        }
        return new xj.o<>(sb2.toString(), Short.valueOf(shortValue));
    }

    @Override // com.inmobi.media.AbstractC0810ab
    public void b(Ya renderView) {
        List<String> c10;
        kotlin.jvm.internal.r.g(renderView, "renderView");
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).a("Q0", C0.a("Q0", "TAG", "fireClickTracker ", this));
        }
        kotlin.jvm.internal.r.g(renderView, "renderView");
        C0903h a10 = a(this.f21873g.indexOf(renderView));
        if (((a10 != null ? a10.p() : null) != null && kotlin.jvm.internal.r.b(a10.p(), "video")) || a10 == null || (c10 = a10.c("click")) == null) {
            return;
        }
        for (String str : c10) {
            C1096u2.f22993a.a(str, true, this.f21876j);
        }
    }

    @Override // com.inmobi.media.AbstractC0810ab
    public void c(Ya renderView) {
        List<String> c10;
        kotlin.jvm.internal.r.g(renderView, "renderView");
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).a("Q0", C0.a("Q0", "TAG", "fireImpressionTracker ", this));
        }
        kotlin.jvm.internal.r.g(renderView, "renderView");
        C0903h a10 = a(this.f21873g.indexOf(renderView));
        if (((a10 != null ? a10.p() : null) != null && kotlin.jvm.internal.r.b(a10.p(), "video")) || a10 == null || (c10 = a10.c("impression")) == null) {
            return;
        }
        for (String str : c10) {
            C1064rc telemetryOnAdImpression = renderView.getTelemetryOnAdImpression();
            telemetryOnAdImpression.getClass();
            kotlin.jvm.internal.r.g("adResponseTracker", "<set-?>");
            telemetryOnAdImpression.f22902e = "adResponseTracker";
            C1096u2.f22993a.b(str, true, (X1) new M(this.D, telemetryOnAdImpression), this.f21876j);
        }
    }

    public static void a(C0903h c0903h, Ya ya2) {
        AdQualityControl adQualityControl;
        C0994n0 adQualityManager;
        if (c0903h == null || (adQualityControl = c0903h.e()) == null || ya2 == null || (adQualityManager = ya2.getAdQualityManager()) == null) {
            return;
        }
        kotlin.jvm.internal.r.g(adQualityControl, "adQualityControl");
        adQualityManager.a("adQuality session setup");
        if (!adQualityManager.f22743a.getEnabled()) {
            adQualityManager.a("config kill switch - false. ad quality will skip");
        } else if (adQualityManager.f22745c.get()) {
            adQualityManager.a("session already started. skip");
        } else {
            adQualityManager.a("verifying control flags");
            String beacon = adQualityControl.getBeacon();
            if (beacon != null && beacon.length() == 0) {
                adQualityManager.a("no beacon received. aborting...");
                ScheduledExecutorService scheduledExecutorService = C0859e0.f22420a;
                if (scheduledExecutorService != null) {
                    scheduledExecutorService.shutdown();
                    try {
                        try {
                            scheduledExecutorService.shutdownNow();
                        } catch (Exception e10) {
                            kotlin.jvm.internal.r.g("AdQualityComponent", "tag");
                            kotlin.jvm.internal.r.g("shutdown fail", "message");
                            Log.e("AdQualityComponent", "shutdown fail", e10);
                            Thread.currentThread().interrupt();
                            adQualityManager.a("session end - cleanup");
                            adQualityManager.f22749g = null;
                            adQualityManager.f22748f.clear();
                            adQualityManager.f22745c.set(false);
                            adQualityManager.f22746d.set(false);
                            adQualityManager.a("ad quality session is already in progress. skipping...");
                            return;
                        }
                    } catch (InterruptedException unused) {
                        scheduledExecutorService.shutdownNow();
                        Thread.currentThread().interrupt();
                        adQualityManager.a("session end - cleanup");
                        adQualityManager.f22749g = null;
                        adQualityManager.f22748f.clear();
                        adQualityManager.f22745c.set(false);
                        adQualityManager.f22746d.set(false);
                        adQualityManager.a("ad quality session is already in progress. skipping...");
                        return;
                    }
                }
                adQualityManager.a("session end - cleanup");
                adQualityManager.f22749g = null;
                adQualityManager.f22748f.clear();
                adQualityManager.f22745c.set(false);
                adQualityManager.f22746d.set(false);
                adQualityManager.a("ad quality session is already in progress. skipping...");
                return;
            }
            adQualityManager.f22749g = adQualityControl;
        }
    }

    public final C0903h a(int i10) {
        Iterable j10;
        LinkedList<C0903h> f10;
        LinkedList<C0903h> f11;
        kotlin.jvm.internal.r.f("Q0", "TAG");
        toString();
        C1136x0 c1136x0 = this.f21887u;
        if (c1136x0 == null || (f11 = c1136x0.f()) == null || (j10 = yj.p.k(f11)) == null) {
            j10 = yj.p.j();
        }
        if (yj.p.E(j10, Integer.valueOf(i10))) {
            C1136x0 c1136x02 = this.f21887u;
            if (c1136x02 != null && (f10 = c1136x02.f()) != null) {
                return f10.get(i10);
            }
        } else {
            C1136x0 c1136x03 = this.f21887u;
            if (c1136x03 != null) {
                return c1136x03.p();
            }
        }
        return null;
    }

    public final void a(E0 listener, short s10) {
        kotlin.jvm.internal.r.g(listener, "listener");
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).a("Q0", C0.a("Q0", "TAG", "onAdShowFailed ", this));
        }
        c(s10);
        listener.d();
    }

    public void a(int i10, Ya renderView, Context context) {
        kotlin.jvm.internal.r.g(renderView, "renderView");
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            kotlin.jvm.internal.r.f("Q0", "TAG");
            ((C0894g5) interfaceC0879f5).c("Q0", "Show pod ad with index : " + i10 + " from creative: " + this.f21873g.indexOf(renderView) + ' ' + this);
        }
        if (i10 >= 0) {
            this.f21890x = i10;
        } else {
            this.f21890x++;
        }
    }

    @Override // com.inmobi.media.Z
    public void a(Ya renderView, Context context) {
        kotlin.jvm.internal.r.g(renderView, "renderView");
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).c("Q0", C0.a("Q0", "TAG", "closeCurrentPodAd ", this));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x0258, code lost:
        r6 = "reason";
        r5 = r17;
        r3 = "errorCode";
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x02b4, code lost:
        kotlin.jvm.internal.r.f("Q0", "TAG");
        ((com.inmobi.media.C0894g5) r4).a("Q0", "Invalid Base64 encoding in received ad.", r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x02d1, code lost:
        r4 = new java.util.HashMap();
        r4.put(r3, (short) 2121);
        r0 = r0.getMessage();
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x02e3, code lost:
        if (r0 != null) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x02e5, code lost:
        r4.put("reason", r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x02ea, code lost:
        b((java.util.Map<java.lang.String, java.lang.Object>) r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0239, code lost:
        r0 = r18;
        r3 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0240, code lost:
        if (r14.has(r0) != true) goto L125;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x024c, code lost:
        if (kotlin.jvm.internal.r.b(r19, r14.getString(r0)) == false) goto L125;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x024e, code lost:
        r2 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x024f, code lost:
        r27.f21877k = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0252, code lost:
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0253, code lost:
        r3 = "errorCode";
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0257, code lost:
        r0 = e;
     */
    /* JADX WARN: Not initialized variable reg: 26, insn: 0x0269: MOVE  (r3 I:??[OBJECT, ARRAY]) = (r26 I:??[OBJECT, ARRAY]), block:B:104:0x0265 */
    /* JADX WARN: Not initialized variable reg: 26, insn: 0x029e: MOVE  (r3 I:??[OBJECT, ARRAY]) = (r26 I:??[OBJECT, ARRAY]), block:B:123:0x029e */
    /* JADX WARN: Removed duplicated region for block: B:134:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x02f9  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0333  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean a(com.inmobi.media.C0903h r28, int r29, boolean r30) {
        /*
            Method dump skipped, instructions count: 842
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.Q0.a(com.inmobi.media.h, int, boolean):boolean");
    }

    public final HashMap a(JSONArray jSONArray) {
        JSONObject jSONObject;
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).a("Q0", C0.a("Q0", "TAG", "parseInMobiViewabilityParams ", this));
        }
        try {
            int length = jSONArray.length();
            int i10 = 0;
            while (true) {
                if (i10 >= length) {
                    jSONObject = null;
                    break;
                }
                JSONObject jSONObject2 = jSONArray.getJSONObject(i10);
                if (jSONObject2.has("inmobi")) {
                    jSONObject = jSONObject2.getJSONObject("inmobi");
                    break;
                }
                i10++;
            }
            if (jSONObject != null) {
                HashMap hashMap = new HashMap();
                String optString = jSONObject.optString("time");
                kotlin.jvm.internal.r.f(optString, "optString(...)");
                int b10 = b(optString);
                if (b10 != -1) {
                    hashMap.put("time", Integer.valueOf(b10));
                }
                String optString2 = jSONObject.optString("view");
                kotlin.jvm.internal.r.f(optString2, "optString(...)");
                int b11 = b(optString2);
                if (b11 != -1) {
                    hashMap.put("view", Integer.valueOf(b11));
                }
                String optString3 = jSONObject.optString("pixel");
                kotlin.jvm.internal.r.f(optString3, "optString(...)");
                int b12 = b(optString3);
                if (b12 != -1) {
                    hashMap.put("pixel", Integer.valueOf(b12));
                }
                int optInt = jSONObject.optInt("type");
                if (optInt != -1) {
                    hashMap.put("type", Integer.valueOf(optInt));
                    if (optInt == 2) {
                        JSONArray optJSONArray = jSONObject.optJSONArray("frame");
                        if (optJSONArray != null && optJSONArray.length() == 4) {
                            JSONArray optJSONArray2 = jSONObject.optJSONArray("frame");
                            kotlin.jvm.internal.r.f(optJSONArray2, "optJSONArray(...)");
                            hashMap.put("frame", optJSONArray2);
                        } else {
                            hashMap.put("frame", new JSONArray("[0,0,0,0]"));
                        }
                    }
                }
                return hashMap;
            }
            return null;
        } catch (JSONException e10) {
            InterfaceC0879f5 interfaceC0879f52 = this.f21876j;
            if (interfaceC0879f52 != null) {
                ((C0894g5) interfaceC0879f52).b("Q0", D0.a(e10, AbstractC0940j6.a("Q0", "TAG", "Exception while parsing MoatParams from response : ")));
            }
            C1127w5 c1127w5 = C1127w5.f23075a;
            C0846d2 event = new C0846d2(e10);
            kotlin.jvm.internal.r.g(event, "event");
            C1127w5.f23078d.a(event);
            return null;
        }
    }

    public void a(Y placement, boolean z10, short s10) {
        kotlin.jvm.internal.r.g(placement, "placement");
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).a("Q0", C0.a("Q0", "TAG", "onAssetAvailabilityChanged ", this));
        }
        if (this.f21881o || t() == null) {
            return;
        }
        if (s10 != 0) {
            b(s10);
        }
        a(placement, z10);
    }

    public void a(Y placement, boolean z10) {
        kotlin.jvm.internal.r.g(placement, "placement");
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).c("Q0", C0.a("Q0", "TAG", "handleAssetAvailabilityChanged ", this));
        }
        InterfaceC0879f5 interfaceC0879f52 = this.f21876j;
        if (interfaceC0879f52 != null) {
            kotlin.jvm.internal.r.f("Q0", "TAG");
            ((C0894g5) interfaceC0879f52).a("Q0", "Asset availability changed (" + z10 + ") for placement ID (" + placement + ')');
        }
    }

    public void a(C1136x0 adSet) {
        LinkedList<C0903h> f10;
        LinkedList<C0903h> f11;
        kotlin.jvm.internal.r.g(adSet, "adSet");
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).c("Q0", C0.a("Q0", "TAG", "handleAdFetchSuccessful ", this));
        }
        if (this.f21867a == 1) {
            this.f21887u = adSet;
            int i10 = 0;
            this.A = adSet != null ? adSet.n() : false;
            C1136x0 c1136x0 = this.f21887u;
            if (c1136x0 != null && (f11 = c1136x0.f()) != null) {
                i10 = f11.size();
            }
            this.f21873g = new ArrayList(i10);
            C1136x0 c1136x02 = this.f21887u;
            if (c1136x02 != null && (f10 = c1136x02.f()) != null) {
                for (C0903h c0903h : f10) {
                    this.f21873g.add(null);
                }
            }
            C0903h p10 = adSet.p();
            if (p10 == null) {
                InterfaceC0879f5 interfaceC0879f52 = this.f21876j;
                if (interfaceC0879f52 != null) {
                    kotlin.jvm.internal.r.f("Q0", "TAG");
                    ((C0894g5) interfaceC0879f52).b("Q0", "top ad is null. failed.");
                }
                b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), true, (short) 2119);
                return;
            }
            InterfaceC0879f5 interfaceC0879f53 = this.f21876j;
            if (interfaceC0879f53 != null) {
                kotlin.jvm.internal.r.f("Q0", "TAG");
                ((C0894g5) interfaceC0879f53).a("Q0", "starting executor. parsing ad response");
            }
            A a10 = this.C;
            int hashCode = hashCode();
            N9 n92 = new N9(this, p10, adSet, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), this.f21876j);
            a10.getClass();
            A.a(hashCode, n92);
            return;
        }
        InterfaceC0879f5 interfaceC0879f54 = this.f21876j;
        if (interfaceC0879f54 != null) {
            StringBuilder a11 = AbstractC0940j6.a("Q0", "TAG", "incorrect state - ");
            a11.append((int) this.f21867a);
            ((C0894g5) interfaceC0879f54).b("Q0", a11.toString());
        }
        b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), true, (short) 2118);
    }

    @Override // com.inmobi.media.Z
    public boolean a(Ya renderView) {
        kotlin.jvm.internal.r.g(renderView, "renderView");
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).c("Q0", C0.a("Q0", "TAG", "hasNextAdInAdPod ", this));
            return false;
        }
        return false;
    }

    @Override // com.inmobi.media.InterfaceC1134wc
    public void a(byte b10) {
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).a("Q0", C0.a("Q0", "TAG", "onTimeOut ", this));
        }
        if (b10 == 0) {
            InterfaceC0879f5 interfaceC0879f52 = this.f21876j;
            if (interfaceC0879f52 != null) {
                StringBuilder a10 = AbstractC0940j6.a("Q0", "TAG", "AdRequestTimeOut by timer, Adstate=");
                a10.append((int) this.f21867a);
                ((C0894g5) interfaceC0879f52).a("Q0", a10.toString());
            }
            if (this.f21867a != 3) {
                a(this.f21886t, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.REQUEST_TIMED_OUT), (short) 2109);
            }
        } else if (b10 != 2 && b10 != 1) {
            if (b10 == 4) {
                InterfaceC0879f5 interfaceC0879f53 = this.f21876j;
                if (interfaceC0879f53 != null) {
                    kotlin.jvm.internal.r.f("Q0", "TAG");
                    ((C0894g5) interfaceC0879f53).a("Q0", "Show RequestTimeOut by show timer");
                }
                E0 r10 = r();
                if (r10 != null) {
                    r10.g();
                }
            } else if (b10 == 3) {
                InterfaceC0879f5 interfaceC0879f54 = this.f21876j;
                if (interfaceC0879f54 != null) {
                    kotlin.jvm.internal.r.f("Q0", "TAG");
                    ((C0894g5) interfaceC0879f54).a("Q0", "Bitmap TimeOut not handled here");
                }
            } else {
                InterfaceC0879f5 interfaceC0879f55 = this.f21876j;
                if (interfaceC0879f55 != null) {
                    kotlin.jvm.internal.r.f("Q0", "TAG");
                    ((C0894g5) interfaceC0879f55).a("Q0", "Unknown TimeOut ignored");
                }
            }
        } else {
            InterfaceC0879f5 interfaceC0879f56 = this.f21876j;
            if (interfaceC0879f56 != null) {
                StringBuilder a11 = AbstractC0940j6.a("Q0", "TAG", "Internal LoadTimeOut by timer, Adstate=");
                a11.append((int) this.f21867a);
                ((C0894g5) interfaceC0879f56).a("Q0", a11.toString());
            }
            if (this.f21867a != 3) {
                this.G.removeCallbacksAndMessages(null);
                InterfaceC0879f5 interfaceC0879f57 = this.f21876j;
                if (interfaceC0879f57 != null) {
                    StringBuilder a12 = AbstractC0940j6.a("Q0", "TAG", "adUnitEventListener=");
                    a12.append(r());
                    a12.append(", Adstate=");
                    a12.append((int) this.f21867a);
                    ((C0894g5) interfaceC0879f57).a("Q0", a12.toString());
                }
                byte b11 = this.f21867a;
                if (2 == b11) {
                    m0();
                    b(C1033p9.a(false) == null ? (short) 2139 : (short) 2203);
                    E0 r11 = r();
                    if (r11 != null) {
                        r11.a(this, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
                    }
                } else if (1 == b11) {
                    m0();
                    b((short) 2138);
                    E0 r12 = r();
                    if (r12 != null) {
                        r12.a(this, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.REQUEST_TIMED_OUT));
                    }
                }
            }
        }
    }

    public void a(boolean z10, InMobiAdRequestStatus status) {
        kotlin.jvm.internal.r.g(status, "status");
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).c("Q0", C0.a("Q0", "TAG", "onDidParseAfterFetch ", this));
        }
        if (z10) {
            InterfaceC0879f5 interfaceC0879f52 = this.f21876j;
            if (interfaceC0879f52 != null) {
                kotlin.jvm.internal.r.f("Q0", "TAG");
                ((C0894g5) interfaceC0879f52).a("Q0", "Ad fetch successful");
            }
            InterfaceC0879f5 interfaceC0879f53 = this.f21876j;
            if (interfaceC0879f53 != null) {
                kotlin.jvm.internal.r.f("Q0", "TAG");
                ((C0894g5) interfaceC0879f53).d("Q0", "AdUnit " + this + " state - AVAILABLE");
            }
            d((byte) 2);
            return;
        }
        InterfaceC0879f5 interfaceC0879f54 = this.f21876j;
        if (interfaceC0879f54 != null) {
            kotlin.jvm.internal.r.f("Q0", "TAG");
            ((C0894g5) interfaceC0879f54).b("Q0", "onComplete parse success");
        }
        b(status, true, (short) 0);
    }

    public final void a(Y placement, InMobiAdRequestStatus requestStatus, short s10) {
        kotlin.jvm.internal.r.g(placement, "placement");
        kotlin.jvm.internal.r.g(requestStatus, "requestStatus");
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).a("Q0", C0.a("Q0", "TAG", "onAdFetchFailed ", this));
        }
        if (!this.f21881o && t() != null && this.f21867a != 3) {
            InterfaceC0879f5 interfaceC0879f52 = this.f21876j;
            if (interfaceC0879f52 != null) {
                ((C0894g5) interfaceC0879f52).c("Q0", C0.a("Q0", "TAG", "handleMarkupFetchFailure ", this));
            }
            try {
                if (kotlin.jvm.internal.r.b(this.f21886t, placement) && this.f21867a == 1) {
                    InterfaceC0879f5 interfaceC0879f53 = this.f21876j;
                    if (interfaceC0879f53 != null) {
                        kotlin.jvm.internal.r.f("Q0", "TAG");
                        ((C0894g5) interfaceC0879f53).b("Q0", "Failed to fetch ad for placement id: " + placement + ", reason - " + requestStatus.getMessage());
                    }
                    String str = "MarkupFetch failed reason is: " + requestStatus.getMessage();
                    InterfaceC0879f5 interfaceC0879f54 = this.f21876j;
                    if (interfaceC0879f54 != null) {
                        kotlin.jvm.internal.r.f("Q0", "TAG");
                        ((C0894g5) interfaceC0879f54).b("Q0", str);
                    }
                    InterfaceC0879f5 interfaceC0879f55 = this.f21876j;
                    if (interfaceC0879f55 != null) {
                        kotlin.jvm.internal.r.f("Q0", "TAG");
                        ((C0894g5) interfaceC0879f55).d("Q0", "AdUnit " + this + " state - FAILED");
                    }
                    d((byte) 3);
                    b((byte) 1);
                    if (s10 != 0) {
                        a(s10);
                    }
                    E0 r10 = r();
                    if (r10 != null) {
                        r10.a(requestStatus);
                        return;
                    }
                    InterfaceC0879f5 interfaceC0879f56 = this.f21876j;
                    if (interfaceC0879f56 != null) {
                        ((C0894g5) interfaceC0879f56).a();
                        return;
                    }
                    return;
                }
                return;
            } catch (Exception e10) {
                InterfaceC0879f5 interfaceC0879f57 = this.f21876j;
                if (interfaceC0879f57 != null) {
                    kotlin.jvm.internal.r.f("Q0", "TAG");
                    ((C0894g5) interfaceC0879f57).a("Q0", "onAdFetchFailed with error: ", e10);
                }
                C1127w5 c1127w5 = C1127w5.f23075a;
                C1127w5.f23078d.a(AbstractC0834c5.a(e10, BoxEvent.TYPE));
                return;
            }
        }
        InterfaceC0879f5 interfaceC0879f58 = this.f21876j;
        if (interfaceC0879f58 != null) {
            StringBuilder a10 = AbstractC0940j6.a("Q0", "TAG", "callback ignored - isDestroyed - ");
            a10.append(this.f21881o);
            a10.append(" context - ");
            a10.append(t());
            a10.append(" state- ");
            a10.append((int) this.f21867a);
            ((C0894g5) interfaceC0879f58).b("Q0", a10.toString());
        }
    }

    public final void a(boolean z10, short s10) {
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            kotlin.jvm.internal.r.f("Q0", "TAG");
            ((C0894g5) interfaceC0879f5).b("Q0", "handleAdShowFailure " + this + " errorCode - " + ((int) s10));
        }
        if (z10) {
            InterfaceC0879f5 interfaceC0879f52 = this.f21876j;
            if (interfaceC0879f52 != null) {
                kotlin.jvm.internal.r.f("Q0", "TAG");
                ((C0894g5) interfaceC0879f52).d("Q0", "AdUnit " + this + " state - FAILED");
            }
            d((byte) 3);
            b((byte) 4);
        }
        E0 r10 = r();
        if (r10 != null) {
            r10.d();
        }
        if (s10 != 0) {
            c(s10);
        }
    }

    public final void a(InMobiAdRequestStatus requestStatus, boolean z10, short s10) {
        kotlin.jvm.internal.r.g(requestStatus, "requestStatus");
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            kotlin.jvm.internal.r.f("Q0", "TAG");
            ((C0894g5) interfaceC0879f5).b("Q0", "handleAdFetchFailure " + this + " errorCode - " + ((int) s10));
        }
        if (this.f21867a == 3 && z10) {
            InterfaceC0879f5 interfaceC0879f52 = this.f21876j;
            if (interfaceC0879f52 != null) {
                kotlin.jvm.internal.r.f("Q0", "TAG");
                ((C0894g5) interfaceC0879f52).d("Q0", "AdUnit " + this + " state - FAILED");
            }
            d((byte) 3);
            b((byte) 1);
        }
        E0 r10 = r();
        if (r10 != null) {
            r10.a(this, requestStatus);
        }
        if (s10 != 0) {
            a(s10);
        }
    }

    public final void a(Map<String, String> map) {
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            kotlin.jvm.internal.r.f("Q0", "TAG");
            ((C0894g5) interfaceC0879f5).c("Q0", "setPublisherSuppliedExtras " + this + " - " + map);
        }
        this.f21886t.a(map);
    }

    public final void a(final JSONObject responseJson) {
        kotlin.jvm.internal.r.g(responseJson, "responseJson");
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).c("Q0", C0.a("Q0", "TAG", "onAuctionClosed ", this));
        }
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: af.j2
            @Override // java.lang.Runnable
            public final void run() {
                Q0.a(Q0.this, responseJson);
            }
        });
    }

    public static final void a(Q0 this$0, JSONObject responseJson) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        kotlin.jvm.internal.r.g(responseJson, "$responseJson");
        A a10 = this$0.C;
        int hashCode = this$0.hashCode();
        C1123w1 c1123w1 = new C1123w1(this$0, responseJson, this$0.f21876j);
        a10.getClass();
        A.a(hashCode, c1123w1);
    }

    public final void a(final jk.a onSuccess, final jk.l onMaxRetryReached) {
        kotlin.jvm.internal.r.g(onSuccess, "onSuccess");
        kotlin.jvm.internal.r.g(onMaxRetryReached, "onMaxRetryReached");
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        Object obj = null;
        if (interfaceC0879f5 != null) {
            StringBuilder a10 = AbstractC0940j6.a("Q0", "TAG", "loadWithRetry ");
            K5 k52 = this.E;
            a10.append(k52 != null ? Integer.valueOf(k52.f21616b) : null);
            ((C0894g5) interfaceC0879f5).c("Q0", a10.toString());
        }
        K5 k53 = this.E;
        if (k53 != null) {
            EnumC0833c4 a11 = C1033p9.a(false);
            if (a11 == null) {
                obj = M9.f21716a;
            } else {
                int i10 = k53.f21616b + 1;
                k53.f21616b = i10;
                if (i10 >= k53.f21615a.f22108b) {
                    obj = new O6(a11);
                } else {
                    obj = C1160ya.f23134a;
                }
            }
        }
        if (obj instanceof O6) {
            onMaxRetryReached.invoke(((O6) obj).f21786a);
        } else if (obj instanceof M9) {
            InterfaceC0879f5 interfaceC0879f52 = this.f21876j;
            if (interfaceC0879f52 != null) {
                kotlin.jvm.internal.r.f("Q0", "TAG");
                ((C0894g5) interfaceC0879f52).c("Q0", "load with retry success");
            }
            onSuccess.invoke();
        } else if (!(obj instanceof C1160ya)) {
            if (obj == null) {
                InterfaceC0879f5 interfaceC0879f53 = this.f21876j;
                if (interfaceC0879f53 != null) {
                    kotlin.jvm.internal.r.f("Q0", "TAG");
                    ((C0894g5) interfaceC0879f53).c("Q0", "shouldProceedToLoad result null. starting as if we have internet.");
                }
                onSuccess.invoke();
            }
        } else {
            InterfaceC0879f5 interfaceC0879f54 = this.f21876j;
            if (interfaceC0879f54 != null) {
                kotlin.jvm.internal.r.f("Q0", "TAG");
                ((C0894g5) interfaceC0879f54).c("Q0", "load failed, retrying");
            }
            Handler handler = this.G;
            Runnable runnable = new Runnable() { // from class: af.f2
                @Override // java.lang.Runnable
                public final void run() {
                    Q0.a(Q0.this, onSuccess, onMaxRetryReached);
                }
            };
            Y6 y62 = this.F;
            handler.postDelayed(runnable, y62 != null ? y62.f22107a : 1000L);
        }
    }

    public static final void a(Q0 this$0, jk.a onSuccess, jk.l onMaxRetryReached) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        kotlin.jvm.internal.r.g(onSuccess, "$onSuccess");
        kotlin.jvm.internal.r.g(onMaxRetryReached, "$onMaxRetryReached");
        InterfaceC0879f5 interfaceC0879f5 = this$0.f21876j;
        if (interfaceC0879f5 != null) {
            StringBuilder a10 = AbstractC0940j6.a("Q0", "TAG", "Loading from retry Handler ");
            K5 k52 = this$0.E;
            a10.append(k52 != null ? Integer.valueOf(k52.f21616b) : null);
            ((C0894g5) interfaceC0879f5).c("Q0", a10.toString());
        }
        this$0.a(onSuccess, onMaxRetryReached);
    }

    public void a(byte[] bArr) {
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).c("Q0", C0.a("Q0", "TAG", "load response ", this));
        }
        S0 s02 = this.I;
        s02.getClass();
        s02.f21945c = SystemClock.elapsedRealtime();
        S0 s03 = this.I;
        s03.getClass();
        s03.f21950h = SystemClock.elapsedRealtime();
        if (Y()) {
            InterfaceC0879f5 interfaceC0879f52 = this.f21876j;
            if (interfaceC0879f52 != null) {
                kotlin.jvm.internal.r.f("Q0", "TAG");
                ((C0894g5) interfaceC0879f52).a("Q0", "isBlockingStateForLoadWithResponse - blocking");
            }
        } else if (bArr != null && bArr.length != 0) {
            if (this.f21885s == null) {
                this.f21885s = new C1131w9(this);
            }
            N0 n02 = new N0(this, bArr);
            if (p0()) {
                InterfaceC0879f5 interfaceC0879f53 = this.f21876j;
                if (interfaceC0879f53 != null) {
                    kotlin.jvm.internal.r.f("Q0", "TAG");
                    ((C0894g5) interfaceC0879f53).a("Q0", "skipping internet check on load(byte[])");
                }
                n02.invoke();
                return;
            }
            InterfaceC0879f5 interfaceC0879f54 = this.f21876j;
            if (interfaceC0879f54 != null) {
                kotlin.jvm.internal.r.f("Q0", "TAG");
                ((C0894g5) interfaceC0879f54).a("Q0", "starting load with retry");
            }
            a(n02, new M0(this));
        } else {
            b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INVALID_RESPONSE_IN_LOAD), true, (short) 2143);
            InterfaceC0879f5 interfaceC0879f55 = this.f21876j;
            if (interfaceC0879f55 != null) {
                kotlin.jvm.internal.r.f("Q0", "TAG");
                ((C0894g5) interfaceC0879f55).a("Q0", "null response. failing");
            }
        }
    }

    public final void a(InMobiAdRequestStatus requestStatus, short s10) {
        kotlin.jvm.internal.r.g(requestStatus, "requestStatus");
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            kotlin.jvm.internal.r.f("Q0", "TAG");
            ((C0894g5) interfaceC0879f5).b("Q0", "loadResponseFailed " + this + " errorCode - " + ((int) s10));
        }
        b(requestStatus, true, s10);
    }

    public final boolean a(E0 e02, long j10) {
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).c("Q0", C0.a("Q0", "TAG", "isBlockingStateForGetSignals ", this));
        }
        if (this.f21884r) {
            I6.a((byte) 2, "InMobi", "getSignals() call is already in progress. Please wait for its execution to get complete");
            InterfaceC0879f5 interfaceC0879f52 = this.f21876j;
            if (interfaceC0879f52 != null) {
                kotlin.jvm.internal.r.f("Q0", "TAG");
                ((C0894g5) interfaceC0879f52).b("Q0", "getSignals() call is already in progress. Please wait for its execution to get complete");
            }
            return true;
        } else if (f0()) {
            if (e02 != null) {
                e02.b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.MISSING_REQUIRED_DEPENDENCIES));
            }
            a(2007, j10);
            return true;
        } else {
            return false;
        }
    }

    public final void a(WeakReference<E0> listenerWeakReference, short s10, InMobiAdRequestStatus status) {
        kotlin.jvm.internal.r.g(listenerWeakReference, "listenerWeakReference");
        kotlin.jvm.internal.r.g(status, "status");
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).a("Q0", C0.a("Q0", "TAG", "onLoadAdMarkupFailed ", this));
        }
        d((byte) 3);
        InterfaceC0879f5 interfaceC0879f52 = this.f21876j;
        if (interfaceC0879f52 != null) {
            kotlin.jvm.internal.r.f("Q0", "TAG");
            ((C0894g5) interfaceC0879f52).d("Q0", "AdUnit " + this + " state - FAILED");
        }
        b((byte) 1);
        if (this.f21881o) {
            InterfaceC0879f5 interfaceC0879f53 = this.f21876j;
            if (interfaceC0879f53 != null) {
                kotlin.jvm.internal.r.f("Q0", "TAG");
                ((C0894g5) interfaceC0879f53).b("Q0", "AdUnit destroyed while onLoadAdMarkupFailed");
                return;
            }
            return;
        }
        E0 e02 = listenerWeakReference.get();
        if (e02 != null) {
            if (kotlin.jvm.internal.r.b("int", q())) {
                a(e02, s10);
                return;
            }
            b(s10);
            e02.a(this, status);
            return;
        }
        InterfaceC0879f5 interfaceC0879f54 = this.f21876j;
        if (interfaceC0879f54 != null) {
            kotlin.jvm.internal.r.f("Q0", "TAG");
            ((C0894g5) interfaceC0879f54).b("Q0", "Listener was garbage collected.Unable to give callback");
        }
    }

    public final void a(WatermarkData watermarkData) {
        kotlin.jvm.internal.r.g(watermarkData, "watermarkData");
        this.J = watermarkData;
        Ya w10 = w();
        if (w10 != null) {
            w10.setWatermark(watermarkData);
        }
    }

    public static /* synthetic */ void a(Q0 q02, int i10, boolean z10, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: destroyContainer");
        }
        if ((i11 & 2) != 0) {
            z10 = true;
        }
        q02.a(i10, z10);
    }

    public final void a(int i10, boolean z10) {
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            kotlin.jvm.internal.r.f("Q0", "TAG");
            ((C0894g5) interfaceC0879f5).a("Q0", "Destroying container for index " + i10 + ' ' + this);
        }
        ArrayList list = this.f21873g;
        kotlin.jvm.internal.r.g(list, "list");
        if (i10 < 0 || i10 >= list.size()) {
            return;
        }
        Ya ya2 = (Ya) this.f21873g.get(i10);
        if (ya2 != null) {
            ya2.f22160t0.set(z10);
            ya2.stopLoading();
            ya2.b();
        }
        this.f21873g.set(i10, null);
    }

    @Override // com.inmobi.media.AbstractC0810ab
    public void a(Ya renderView, String trackerName, Map<String, String> macros) {
        kotlin.jvm.internal.r.g(renderView, "renderView");
        kotlin.jvm.internal.r.g(trackerName, "trackerName");
        kotlin.jvm.internal.r.g(macros, "macros");
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            kotlin.jvm.internal.r.f("Q0", "TAG");
            ((C0894g5) interfaceC0879f5).a("Q0", "fireLandingPageTracker " + trackerName + ' ' + this);
        }
        C0903h a10 = a(this.f21873g.indexOf(renderView));
        if (a10 != null) {
            List<String> c10 = a10.c(trackerName);
            if (c10 == null) {
                return;
            }
            Iterator<String> it2 = c10.iterator();
            while (it2.hasNext()) {
                String next = it2.next();
                for (Map.Entry<String, String> entry : macros.entrySet()) {
                    next = kotlin.text.u.G(next, entry.getKey(), entry.getValue(), false, 4, null);
                }
                C1096u2.f22993a.a(next, true, this.f21876j);
            }
            return;
        }
        InterfaceC0879f5 interfaceC0879f52 = this.f21876j;
        if (interfaceC0879f52 != null) {
            kotlin.jvm.internal.r.f("Q0", "TAG");
            ((C0894g5) interfaceC0879f52).a("Q0", "fireLandingPageTracker failed");
        }
    }

    @Override // com.inmobi.media.AbstractC0810ab
    public void a(String log) {
        kotlin.jvm.internal.r.g(log, "log");
        E0 r10 = r();
        if (r10 != null) {
            r10.a(log);
        }
    }

    public final void a(Ya renderView, int i10) {
        kotlin.jvm.internal.r.g(renderView, "renderView");
        this.f21873g.add(i10, renderView);
        this.f21892z.add(Integer.valueOf(i10));
    }

    public void a(E0 e02) {
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).c("Q0", C0.a("Q0", "TAG", "handleAdScreenDismissed ", this));
        }
    }

    public void a(Ya ya2, short s10) {
        List<String> c10;
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            StringBuilder a10 = AbstractC0940j6.a("Q0", "TAG", "Render view signaled ad failed, for index ");
            a10.append(this.f21873g.indexOf(ya2));
            a10.append(' ');
            a10.append(this);
            ((C0894g5) interfaceC0879f5).b("Q0", a10.toString());
        }
        if (ya2 == null || !kotlin.jvm.internal.r.b(ya2.getMarkupType(), "htmlUrl")) {
            return;
        }
        int indexOf = this.f21873g.indexOf(ya2);
        InterfaceC0879f5 interfaceC0879f52 = this.f21876j;
        if (interfaceC0879f52 != null) {
            kotlin.jvm.internal.r.f("Q0", "TAG");
            ((C0894g5) interfaceC0879f52).b("Q0", "fireLoadAdTokenUrlFailed : " + indexOf + ' ' + this);
        }
        C0903h a11 = a(indexOf);
        if (a11 == null || (c10 = a11.c(C0903h.LOAD_AD_TOKEN_URL_FAILURE)) == null) {
            return;
        }
        for (String str : c10) {
            C1096u2.f22993a.a(str, true, this.f21876j);
        }
    }

    public static final void a(Q0 this$0, Ya renderView, short s10) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        kotlin.jvm.internal.r.g(renderView, "$renderView");
        this$0.a(renderView, s10);
    }

    @Override // com.inmobi.media.AbstractC0810ab
    public void a(HashMap<Object, Object> params) {
        kotlin.jvm.internal.r.g(params, "params");
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).c("Q0", C0.a("Q0", "TAG", "onAdInteraction ", this));
        }
        if (this.f21881o || t() == null) {
            return;
        }
        InterfaceC0879f5 interfaceC0879f52 = this.f21876j;
        if (interfaceC0879f52 != null) {
            kotlin.jvm.internal.r.f("Q0", "TAG");
            ((C0894g5) interfaceC0879f52).a("Q0", "Ad interaction. Params: " + params);
        }
        E0 r10 = r();
        if (r10 != null) {
            r10.a(params);
        }
    }

    @Override // com.inmobi.media.AbstractC0810ab
    public void a(final C1064rc telemetryOnAdImpression) {
        kotlin.jvm.internal.r.g(telemetryOnAdImpression, "telemetryOnAdImpression");
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).c("Q0", C0.a("Q0", "TAG", "onImpressionFiredFromTemplate ", this));
        }
        telemetryOnAdImpression.getClass();
        kotlin.jvm.internal.r.g("imraid_impressionFired", "<set-?>");
        telemetryOnAdImpression.f22902e = "imraid_impressionFired";
        if (!this.f21881o && t() != null) {
            InterfaceC0879f5 interfaceC0879f52 = this.f21876j;
            if (interfaceC0879f52 != null) {
                kotlin.jvm.internal.r.f("Q0", "TAG");
                ((C0894g5) interfaceC0879f52).a("Q0", "onImpressionFiredFromTemplate");
            }
            Handler handler = this.f21878l;
            if (handler != null) {
                handler.post(new Runnable() { // from class: af.l2
                    @Override // java.lang.Runnable
                    public final void run() {
                        Q0.a(Q0.this, telemetryOnAdImpression);
                    }
                });
                return;
            }
            return;
        }
        telemetryOnAdImpression.b();
    }

    public static final void a(Q0 this$0, C1064rc telemetryOnAdImpression) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        kotlin.jvm.internal.r.g(telemetryOnAdImpression, "$telemetryOnAdImpression");
        this$0.D.a(telemetryOnAdImpression);
    }

    @Override // com.inmobi.media.AbstractC0810ab, com.inmobi.media.Vc
    public void a() {
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).c("Q0", C0.a("Q0", "TAG", "onUserLeaveApplication ", this));
        }
        if (this.f21881o || t() == null) {
            return;
        }
        InterfaceC0879f5 interfaceC0879f52 = this.f21876j;
        if (interfaceC0879f52 != null) {
            kotlin.jvm.internal.r.f("Q0", "TAG");
            ((C0894g5) interfaceC0879f52).a("Q0", "User left application");
        }
        E0 r10 = r();
        if (r10 != null) {
            r10.h();
        }
    }

    public final void a(short s10) {
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).c("Q0", C0.a("Q0", "TAG", "submitAdLoadDroppedAtSDK ", this));
        }
        HashMap hashMap = new HashMap();
        hashMap.put("errorCode", Short.valueOf(s10));
        c(hashMap);
        c("AdLoadDroppedAtSDK", hashMap);
    }

    public final void a(int i10, long j10) {
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).c("Q0", C0.a("Q0", "TAG", "submitAdGetSignalsFailed ", this));
        }
        this.f21884r = false;
        HashMap hashMap = new HashMap();
        hashMap.put("adType", q());
        hashMap.put("latency", Long.valueOf(System.currentTimeMillis() - j10));
        hashMap.put("networkType", E3.q());
        hashMap.put("errorCode", Integer.valueOf(i10));
        c("AdGetSignalsFailed", hashMap);
    }

    @Override // com.inmobi.media.AbstractC0810ab
    public void a(String eventType, Map<String, Object> kv) {
        kotlin.jvm.internal.r.g(eventType, "eventType");
        kotlin.jvm.internal.r.g(kv, "kv");
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).c("Q0", C0.a("Q0", "TAG", "onRenderViewRequestedAction ", this));
        }
        c(eventType, kv);
    }

    /* JADX WARN: Code restructure failed: missing block: B:135:0x03ad, code lost:
        if (r8 == null) goto L193;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0224, code lost:
        if (r8 == null) goto L103;
     */
    /* JADX WARN: Removed duplicated region for block: B:162:0x041d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(com.inmobi.media.C0903h r40) {
        /*
            Method dump skipped, instructions count: 1092
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.Q0.a(com.inmobi.media.h):void");
    }

    public final D7 a(P7 p72) {
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).c("Q0", C0.a("Q0", "TAG", "isSkippableVideo ", this));
        }
        Iterator it2 = p72.c().iterator();
        while (it2.hasNext()) {
            D7 d72 = (D7) p72.n((String) it2.next()).get(0);
            if (2 == d72.f21395k) {
                return d72;
            }
        }
        return null;
    }

    public final void a(boolean z10, Ya ya2) {
        Set<Hc> d10;
        AdConfig.ViewabilityConfig viewability;
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).a("Q0", C0.a("Q0", "TAG", "omidSessionForHtmlMarkup ", this));
        }
        AdConfig adConfig = this.f21868b;
        AdConfig.OmidConfig omidConfig = (adConfig == null || (viewability = adConfig.getViewability()) == null) ? null : viewability.getOmidConfig();
        if (omidConfig == null || omidConfig.isOmidEnabled()) {
            G9.f21522a.getClass();
            if (Omid.isActive() && (d10 = d(this.f21873g.indexOf(ya2))) != null) {
                for (Hc hc2 : d10) {
                    if (3 == hc2.f21543a) {
                        try {
                            String str = (String) hc2.a("creativeType", String.class);
                            String str2 = (String) hc2.a("customReferenceData", String.class);
                            Boolean bool = (Boolean) hc2.a("isolateVerificationScripts", Boolean.class);
                            Byte b10 = (Byte) hc2.a("impressionType", Byte.class);
                            C1173z9 a10 = (str == null || bool == null || b10 == null) ? null : C9.a(str, ya2, bool.booleanValue(), this.f21886t.e(), b10.byteValue(), str2);
                            if (a10 != null) {
                                hc2.f21544b.put("omidAdSession", a10);
                                hc2.f21544b.put("deferred", Boolean.valueOf(z10));
                                InterfaceC0879f5 interfaceC0879f52 = this.f21876j;
                                if (interfaceC0879f52 != null) {
                                    kotlin.jvm.internal.r.f("Q0", "TAG");
                                    ((C0894g5) interfaceC0879f52).a("Q0", "OMID ad session created and WebView container registered with OMID");
                                }
                            } else {
                                InterfaceC0879f5 interfaceC0879f53 = this.f21876j;
                                if (interfaceC0879f53 != null) {
                                    kotlin.jvm.internal.r.f("Q0", "TAG");
                                    ((C0894g5) interfaceC0879f53).a("Q0", "Ignoring IAB meta data for this ad markup");
                                }
                            }
                        } catch (Exception e10) {
                            InterfaceC0879f5 interfaceC0879f54 = this.f21876j;
                            if (interfaceC0879f54 != null) {
                                ((C0894g5) interfaceC0879f54).b("Q0", Ed.a(e10, AbstractC0940j6.a("Q0", "TAG", "Setting up impression tracking for IAB encountered an unexpected error: ")));
                            }
                            C1127w5 c1127w5 = C1127w5.f23075a;
                            C1127w5.f23078d.a(AbstractC0834c5.a(e10, BoxEvent.TYPE));
                        }
                    }
                }
            }
        }
    }

    public static final void a(Q0 q02, C0903h c0903h, String str) {
        InterfaceC0879f5 interfaceC0879f5 = q02.f21876j;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).c("Q0", C0.a("Q0", "TAG", "updateAdForBlob ", q02));
        }
        c0903h.e(str);
        InterfaceC0879f5 interfaceC0879f52 = q02.f21876j;
        if (interfaceC0879f52 != null) {
            ((C0894g5) interfaceC0879f52).c("Q0", C0.a("Q0", "TAG", "updateAd ", q02));
        }
        C1136x0 c1136x0 = q02.f21887u;
        if (c1136x0 != null) {
            c1136x0.a(c0903h);
        }
    }

    public void a(String blob, String str) {
        kotlin.jvm.internal.r.g(blob, "blob");
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).c("Q0", C0.a("Q0", "TAG", "saveBlob ", this));
        }
        A a10 = this.C;
        int hashCode = hashCode();
        P0 p02 = new P0(this, str, blob);
        a10.getClass();
        A.a(hashCode, p02);
    }

    public void a(String jsCallbackNamespace, String callback, InterfaceC0801a2 receiver, String str) {
        kotlin.jvm.internal.r.g(jsCallbackNamespace, "jsCallbackNamespace");
        kotlin.jvm.internal.r.g(callback, "callback");
        kotlin.jvm.internal.r.g(receiver, "receiver");
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).c("Q0", C0.a("Q0", "TAG", "getBlob ", this));
        }
        A a10 = this.C;
        int hashCode = hashCode();
        H0 h02 = new H0(this, str, receiver, jsCallbackNamespace, callback);
        a10.getClass();
        A.a(hashCode, h02);
    }

    public void a(C0903h primaryAd, boolean z10, short s10) {
        C1136x0 c1136x0;
        kotlin.jvm.internal.r.g(primaryAd, "ad");
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).c("Q0", C0.a("Q0", "TAG", "onVastProcessCompleted ", this));
        }
        C0903h c0903h = (m() == null || W()) ? null : null;
        if (c0903h == null) {
            return;
        }
        InterfaceC0879f5 interfaceC0879f52 = this.f21876j;
        if (interfaceC0879f52 != null) {
            StringBuilder a10 = AbstractC0940j6.a("Q0", "TAG", "Vast processing completed for ad with impressionId : ");
            a10.append(c0903h.s());
            ((C0894g5) interfaceC0879f52).c("Q0", a10.toString());
        }
        String u10 = c0903h.u();
        int hashCode = u10.hashCode();
        if (hashCode != -1084172778) {
            if (hashCode != 3213227) {
                if (hashCode == 1236050372 && u10.equals("htmlUrl")) {
                    return;
                }
            } else if (u10.equals("html")) {
                return;
            }
        } else if (u10.equals("inmobiJson")) {
            if (this.f21867a == 2 && (c1136x0 = this.f21887u) != null) {
                c1136x0.a(primaryAd);
                A0 p10 = p();
                String clientReqId = c1136x0.k();
                p10.getClass();
                kotlin.jvm.internal.r.g(primaryAd, "primaryAd");
                kotlin.jvm.internal.r.g(clientReqId, "clientReqId");
                Set<C1174za> y10 = primaryAd.y();
                if (y10.isEmpty()) {
                    p10.f21291a.a(p10.f21293c, true, (short) 0);
                    return;
                }
                String uuid = UUID.randomUUID().toString();
                kotlin.jvm.internal.r.f(uuid, "toString(...)");
                C0948k c0948k = new C0948k(uuid, y10, p10.f21297g, null, 16);
                String f10 = primaryAd.f();
                if (f10 != null) {
                    C1053r1.a(c0948k, f10);
                    return;
                }
                return;
            }
            InterfaceC0879f5 interfaceC0879f53 = this.f21876j;
            if (interfaceC0879f53 != null) {
                kotlin.jvm.internal.r.f("Q0", "TAG");
                ((C0894g5) interfaceC0879f53).b("Q0", "Found inconsistent state after vast processing");
                return;
            }
            return;
        }
        InterfaceC0879f5 interfaceC0879f54 = this.f21876j;
        if (interfaceC0879f54 != null) {
            StringBuilder a11 = AbstractC0940j6.a("Q0", "TAG", "Can not handle fallback for");
            a11.append(c0903h.u());
            ((C0894g5) interfaceC0879f54).b("Q0", a11.toString());
        }
        throw new IllegalStateException("Can not handle fallback for markup type: " + c0903h.u());
    }
}
