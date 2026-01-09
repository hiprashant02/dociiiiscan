package com.ironsource;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.ironsource.b9;
import com.ironsource.da;
import com.ironsource.dc;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.IronSourceSegment;
import com.ironsource.mediationsdk.events.ISErrorListener;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.ironsource.tf;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public abstract class s7 implements sf {
    private int[] A;
    private int[] B;
    private int[] C;
    int G;
    String H;
    String I;
    Set<Integer> J;
    private bc K;
    private IronSourceSegment L;
    private ns M;
    private ISErrorListener N;

    /* renamed from: l */
    private boolean f27023l;

    /* renamed from: p */
    private da f27027p;

    /* renamed from: q */
    private com.ironsource.e f27028q;

    /* renamed from: r */
    private ArrayList<zb> f27029r;

    /* renamed from: t */
    private int f27031t;

    /* renamed from: u */
    private yh f27032u;

    /* renamed from: v */
    private Context f27033v;

    /* renamed from: z */
    private int[] f27037z;

    /* renamed from: a */
    final int f27012a = 1;

    /* renamed from: b */
    final int f27013b = 100;

    /* renamed from: c */
    final int f27014c = 5000;

    /* renamed from: d */
    final int f27015d = 90000;

    /* renamed from: e */
    final int f27016e = 1024;

    /* renamed from: f */
    final int f27017f = 5;

    /* renamed from: g */
    final String f27018g = "supersonic_sdk.db";

    /* renamed from: h */
    final String f27019h = IronSourceConstants.EVENTS_PROVIDER;

    /* renamed from: i */
    final String f27020i = "placement";

    /* renamed from: j */
    private final String f27021j = ge.M0;

    /* renamed from: k */
    private final String f27022k = ge.X0;

    /* renamed from: m */
    private boolean f27024m = false;

    /* renamed from: n */
    private boolean f27025n = false;

    /* renamed from: o */
    private int f27026o = -1;

    /* renamed from: s */
    private boolean f27030s = true;

    /* renamed from: w */
    private int f27034w = 100;

    /* renamed from: x */
    private int f27035x = 5000;

    /* renamed from: y */
    private int f27036y = 1;
    private Map<String, String> D = new HashMap();
    private Map<String, String> E = new HashMap();
    private String F = "";
    private final Object O = new Object();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes4.dex */
    public class a implements Runnable {
        a() {
            s7.this = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            s7.this.a();
        }
    }

    /* loaded from: classes4.dex */
    public class b implements Runnable {

        /* renamed from: a */
        final /* synthetic */ zb f27039a;

        /* renamed from: b */
        final /* synthetic */ IronSource.AD_UNIT f27040b;

        b(zb zbVar, IronSource.AD_UNIT ad_unit) {
            s7.this = r1;
            this.f27039a = zbVar;
            this.f27040b = ad_unit;
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean d10;
            this.f27039a.a("eventSessionId", s7.this.f27032u.b());
            this.f27039a.a("essn", Integer.valueOf(s7.this.f27032u.c()));
            String connectionType = IronSourceUtils.getConnectionType(s7.this.f27033v);
            if (s7.this.g(this.f27039a)) {
                this.f27039a.a(b9.i.f23697t, connectionType);
            }
            if (s7.this.a(connectionType, this.f27039a)) {
                zb zbVar = this.f27039a;
                zbVar.a(s7.this.b(zbVar));
            }
            String d11 = y8.d(s7.this.f27033v);
            if (d11 != null) {
                this.f27039a.a(b9.i.f23698u, d11);
            }
            int a10 = s7.this.a(this.f27039a.c(), this.f27040b);
            if (a10 != e.NOT_SUPPORTED.a()) {
                this.f27039a.a("adUnit", Integer.valueOf(a10));
            }
            s7.this.a(this.f27039a, "reason");
            s7.this.a(this.f27039a, IronSourceConstants.EVENTS_EXT1);
            if (!s7.this.E.isEmpty()) {
                for (Map.Entry entry : s7.this.E.entrySet()) {
                    if (!this.f27039a.b().has((String) entry.getKey()) && entry.getKey() != "eventId" && entry.getKey() != da.a.f23979d) {
                        this.f27039a.a((String) entry.getKey(), entry.getValue());
                    }
                }
            }
            if (s7.this.i(this.f27039a)) {
                if (s7.this.h(this.f27039a) && !s7.this.e(this.f27039a)) {
                    this.f27039a.a("sessionDepth", Integer.valueOf(s7.this.c(this.f27039a)));
                }
                if (s7.this.j(this.f27039a)) {
                    s7.this.f(this.f27039a);
                }
                long a11 = s7.this.f27032u.a();
                if (a11 > 0) {
                    this.f27039a.a("firstSessionTimestamp", Long.valueOf(a11));
                }
                IronLog.EVENT.verbose(this.f27039a.toString());
                s7.this.f27029r.add(this.f27039a);
                s7.d(s7.this);
            }
            s7 s7Var = s7.this;
            if (s7Var.a(s7Var.B)) {
                d10 = s7.this.a(this.f27039a.c(), s7.this.B);
            } else {
                d10 = s7.this.d(this.f27039a);
            }
            if (!s7.this.f27024m && d10) {
                s7.this.f27024m = true;
            }
            if (s7.this.f27027p != null) {
                if (s7.this.g()) {
                    s7.this.f();
                    return;
                }
                s7 s7Var2 = s7.this;
                if (s7Var2.b(s7Var2.f27029r) || d10) {
                    s7.this.a();
                }
            }
        }
    }

    /* loaded from: classes4.dex */
    public class c implements tf {
        c() {
            s7.this = r1;
        }

        public /* synthetic */ void b(tf.a aVar) {
            try {
                if (aVar.c()) {
                    ArrayList<zb> a10 = s7.this.f27027p.a(s7.this.I);
                    s7.this.f27031t = a10.size() + s7.this.f27029r.size();
                } else {
                    IronLog.INTERNAL.error("Failed to send events. Saving them back to storage.");
                    s7.this.a(s7.this.a(aVar.b(), aVar.a()));
                }
            } catch (Exception e10) {
                o9.d().a(e10);
                if (s7.this.N != null) {
                    s7.this.N.onError(new IllegalStateException("Error on sending data ", e10));
                }
            }
            a(aVar.b());
        }

        @Override // com.ironsource.tf
        public synchronized void a(tf.a aVar) {
            s7.this.K.a(new t00(this, aVar));
        }

        public void a(ArrayList<zb> arrayList) {
            if (arrayList != null) {
                try {
                    arrayList.clear();
                } catch (Exception e10) {
                    o9.d().a(e10);
                    IronLog ironLog = IronLog.INTERNAL;
                    ironLog.error("clearData exception: " + e10.getMessage());
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes4.dex */
    public class d implements Runnable {
        d() {
            s7.this = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            s7.this.f();
        }
    }

    /* loaded from: classes4.dex */
    public enum e {
        NOT_SUPPORTED(-1),
        INTERSTITIAL(2),
        REWARDED_VIDEO(3),
        NATIVE_AD(4),
        BANNER(8);
        

        /* renamed from: a */
        private int f27050a;

        e(int i10) {
            this.f27050a = i10;
        }

        public int a() {
            return this.f27050a;
        }
    }

    public int a(int i10, IronSource.AD_UNIT ad_unit) {
        e eVar;
        int a10 = e.NOT_SUPPORTED.a();
        if (ad_unit == IronSource.AD_UNIT.REWARDED_VIDEO || ((i10 >= 1000 && i10 < 2000) || (i10 >= 91000 && i10 < 92000))) {
            eVar = e.REWARDED_VIDEO;
        } else if (ad_unit == IronSource.AD_UNIT.INTERSTITIAL || ((i10 >= 2000 && i10 < 3000) || (i10 >= 92000 && i10 < 93000))) {
            eVar = e.INTERSTITIAL;
        } else if (ad_unit == IronSource.AD_UNIT.BANNER || ((i10 >= 3000 && i10 < 4000) || (i10 >= 93000 && i10 < 94000))) {
            eVar = e.BANNER;
        } else if (ad_unit != IronSource.AD_UNIT.NATIVE_AD && ((i10 < 4000 || i10 >= 5000) && (i10 < 94000 || i10 >= 95000))) {
            return a10;
        } else {
            eVar = e.NATIVE_AD;
        }
        return eVar.a();
    }

    public synchronized int b(zb zbVar) {
        return zbVar.c() + 90000;
    }

    static /* synthetic */ int d(s7 s7Var) {
        int i10 = s7Var.f27031t;
        s7Var.f27031t = i10 + 1;
        return i10;
    }

    protected abstract int c(zb zbVar);

    abstract void d();

    protected abstract boolean d(zb zbVar);

    protected abstract String e(int i10);

    public void e() {
        this.f27029r = new ArrayList<>();
        this.f27031t = 0;
        this.f27028q = gc.a(this.H, this.G);
        bc bcVar = new bc(this.I + "EventThread");
        this.K = bcVar;
        bcVar.start();
        this.K.a();
        this.f27032u = nm.S().h();
        this.J = new HashSet();
        d();
    }

    public int f(int i10) {
        return a(i10, (IronSource.AD_UNIT) null);
    }

    protected abstract void f(zb zbVar);

    public void h() {
        this.K.a(new d());
    }

    protected abstract boolean j(zb zbVar);

    public boolean e(zb zbVar) {
        JSONObject b10 = zbVar.b();
        if (b10 == null) {
            return false;
        }
        return b10.has("sessionDepth");
    }

    public void f() {
        ArrayList<zb> a10;
        try {
            this.f27024m = false;
            ArrayList<zb> arrayList = new ArrayList<>();
            synchronized (this.O) {
                a10 = this.f27027p.a(this.I);
                this.f27027p.b(this.I);
            }
            dc.c cVar = new dc.c(new dc.a(a10, this.f27029r), this.f27035x);
            this.f27027p.a(cVar.a(), this.I);
            arrayList.addAll(cVar.b());
            if (arrayList.size() > 0) {
                this.f27029r.clear();
                this.f27031t = 0;
                JSONObject b10 = de.a().b();
                a(b10);
                String b11 = b();
                if (!TextUtils.isEmpty(b11)) {
                    b10.put(ge.M0, b11);
                }
                String q10 = com.ironsource.mediationsdk.p.m().q();
                if (!TextUtils.isEmpty(q10)) {
                    b10.put(ge.X0, q10);
                }
                Map<String, String> c10 = c();
                if (!c10.isEmpty()) {
                    for (Map.Entry<String, String> entry : c10.entrySet()) {
                        if (!b10.has(entry.getKey())) {
                            b10.put(entry.getKey(), entry.getValue());
                        }
                    }
                }
                JSONObject a11 = new ic().a();
                Iterator<String> keys = a11.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    b10.put(next, a11.get(next));
                }
                String a12 = this.f27028q.a(arrayList, b10);
                if (TextUtils.isEmpty(a12)) {
                    IronLog.INTERNAL.error("Failed to parse events.");
                    ISErrorListener iSErrorListener = this.N;
                    if (iSErrorListener != null) {
                        iSErrorListener.onError(new IllegalStateException("Event parse failed"));
                        return;
                    }
                    return;
                }
                if (this.f27025n) {
                    try {
                        a12 = Base64.encodeToString(yj.a(a12, this.f27026o), 0);
                    } catch (Exception e10) {
                        o9.d().a(e10);
                        ISErrorListener iSErrorListener2 = this.N;
                        if (iSErrorListener2 != null) {
                            iSErrorListener2.onError(new IllegalStateException("Error on compression: ", e10));
                        }
                    }
                }
                xt.f28402a.a(new jc(new c(), a12, this.f27028q.b(), arrayList));
            }
        } catch (Throwable th2) {
            o9.d().a(th2);
            IronLog ironLog = IronLog.INTERNAL;
            ironLog.error("Send event exception: " + th2.getMessage());
        }
    }

    public boolean g() {
        return (this.f27031t >= this.f27034w || this.f27024m) && this.f27023l;
    }

    public boolean i(zb zbVar) {
        if (zbVar != null) {
            if (a(this.f27037z)) {
                return true ^ a(zbVar.c(), this.f27037z);
            }
            if (a(this.A)) {
                return a(zbVar.c(), this.A);
            }
            return true;
        }
        return false;
    }

    public Map<String, String> c() {
        return this.D;
    }

    @Override // com.ironsource.sf
    public void d(int i10) {
        this.f27026o = i10;
    }

    public String b() {
        return this.F;
    }

    @Override // com.ironsource.sf
    public void c(int i10) {
        if (i10 > 0) {
            this.f27036y = i10;
        }
    }

    @Override // com.ironsource.sf
    public void d(int[] iArr, Context context) {
        this.C = iArr;
        IronSourceUtils.saveDefaultNonConnectivityEvents(context, this.I, iArr);
    }

    protected boolean g(zb zbVar) {
        return (zbVar.c() == 40 || zbVar.c() == 41 || zbVar.c() == 50 || zbVar.c() == 51 || zbVar.c() == 52) ? false : true;
    }

    protected boolean h(zb zbVar) {
        return (zbVar.c() == 14 || zbVar.c() == 114 || zbVar.c() == 514 || zbVar.c() == 515 || zbVar.c() == 516 || zbVar.c() == 140 || zbVar.c() == 40 || zbVar.c() == 41 || zbVar.c() == 50 || zbVar.c() == 51 || zbVar.c() == 52) ? false : true;
    }

    @Override // com.ironsource.sf
    public void b(int i10) {
        if (i10 > 0) {
            this.f27034w = i10;
        }
    }

    public void c(boolean z10) {
        this.f27023l = z10;
    }

    private void b(String str) {
        com.ironsource.e eVar = this.f27028q;
        if (eVar == null || !eVar.c().equals(str)) {
            this.f27028q = gc.a(str, this.G);
        }
    }

    String a(String str, int i10) {
        return (TextUtils.isEmpty(str) || str.length() <= i10) ? str : str.substring(0, i10);
    }

    @Override // com.ironsource.sf
    public void c(int[] iArr, Context context) {
        this.f27037z = iArr;
        IronSourceUtils.saveDefaultOptOutEvents(context, this.I, iArr);
    }

    @Override // com.ironsource.sf
    public void b(String str, Context context) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        com.ironsource.e eVar = this.f27028q;
        if (eVar != null) {
            eVar.a(str);
        }
        IronSourceUtils.saveDefaultEventsURL(context, this.I, str);
    }

    public ArrayList<zb> a(ArrayList<zb> arrayList, String str) {
        String a10 = a(str, 1024);
        Iterator<zb> it2 = arrayList.iterator();
        while (it2.hasNext()) {
            it2.next().a(a10);
        }
        return arrayList;
    }

    public void b(Map<String, String> map) {
        this.E.putAll(map);
    }

    public void a() {
        synchronized (this.O) {
            this.f27027p.a(this.f27029r, this.I);
            this.f27029r.clear();
        }
    }

    @Override // com.ironsource.sf
    public void b(boolean z10) {
        this.f27030s = z10;
    }

    @Override // com.ironsource.sf
    public void a(int i10) {
        if (i10 > 0) {
            this.f27035x = i10;
        }
    }

    @Override // com.ironsource.sf
    public void b(int[] iArr, Context context) {
        this.B = iArr;
        IronSourceUtils.saveDefaultTriggerEvents(context, this.I, iArr);
    }

    public synchronized void a(Context context, IronSourceSegment ironSourceSegment) {
        String defaultEventsFormatterType = IronSourceUtils.getDefaultEventsFormatterType(context, this.I, this.H);
        this.H = defaultEventsFormatterType;
        b(defaultEventsFormatterType);
        this.f27028q.a(IronSourceUtils.getDefaultEventsURL(context, this.I, null));
        this.f27027p = da.a(context, "supersonic_sdk.db", 5);
        this.K.a(new a());
        this.f27037z = IronSourceUtils.getDefaultOptOutEvents(context, this.I);
        this.A = IronSourceUtils.getDefaultOptInEvents(context, this.I);
        this.B = IronSourceUtils.getDefaultTriggerEvents(context, this.I);
        this.C = IronSourceUtils.getDefaultNonConnectivityEvents(context, this.I);
        this.L = ironSourceSegment;
        this.f27033v = context;
    }

    public boolean b(ArrayList<zb> arrayList) {
        return arrayList != null && arrayList.size() >= this.f27036y;
    }

    public void a(IronSourceSegment ironSourceSegment) {
        this.L = ironSourceSegment;
    }

    public void a(ISErrorListener iSErrorListener) {
        this.N = iSErrorListener;
    }

    public synchronized void a(ns nsVar) {
        this.M = nsVar;
    }

    @Override // com.ironsource.sf
    public synchronized void a(zb zbVar) {
        a(zbVar, (IronSource.AD_UNIT) null);
    }

    public synchronized void a(zb zbVar, IronSource.AD_UNIT ad_unit) {
        if (zbVar != null) {
            if (this.f27030s) {
                this.K.a(new b(zbVar, ad_unit));
            }
        }
    }

    public void a(zb zbVar, String str) {
        a(zbVar, str, 1024);
    }

    private void a(zb zbVar, String str, int i10) {
        JSONObject b10 = zbVar.b();
        if (b10 == null || !b10.has(str)) {
            return;
        }
        try {
            zbVar.a(str, a(b10.optString(str, null), i10));
        } catch (Exception e10) {
            o9.d().a(e10);
            IronLog.INTERNAL.error(e10.toString());
        }
    }

    void a(Runnable runnable) {
        this.K.a(runnable);
    }

    public void a(String str) {
        this.F = str;
    }

    @Override // com.ironsource.sf
    public void a(String str, Context context) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.H = str;
        IronSourceUtils.saveDefaultEventsFormatterType(context, this.I, str);
        b(str);
    }

    protected void a(ArrayList<zb> arrayList) {
        if (arrayList != null) {
            synchronized (this.O) {
                this.f27027p.a(arrayList, this.I);
                this.f27031t = this.f27027p.a(this.I).size() + this.f27029r.size();
            }
        }
    }

    public void a(Map<String, String> map) {
        this.D.putAll(map);
    }

    public void a(Map<String, Object> map, int i10, String str) {
        map.put(IronSourceConstants.AUCTION_TRIALS, Integer.valueOf(i10));
        if (TextUtils.isEmpty(str)) {
            return;
        }
        map.put(IronSourceConstants.AUCTION_FALLBACK, str);
    }

    private void a(JSONObject jSONObject) {
        try {
            IronSourceSegment ironSourceSegment = this.L;
            if (ironSourceSegment != null) {
                if (ironSourceSegment.getAge() > 0) {
                    jSONObject.put(IronSourceSegment.AGE, this.L.getAge());
                }
                if (!TextUtils.isEmpty(this.L.getGender())) {
                    jSONObject.put(IronSourceSegment.GENDER, this.L.getGender());
                }
                if (this.L.getLevel() > 0) {
                    jSONObject.put(IronSourceSegment.LEVEL, this.L.getLevel());
                }
                if (this.L.getIsPaying() != null) {
                    jSONObject.put(IronSourceSegment.PAYING, this.L.getIsPaying().get());
                }
                if (this.L.getIapt() > 0.0d) {
                    jSONObject.put(IronSourceSegment.IAPT, this.L.getIapt());
                }
                if (this.L.getUcd() > 0) {
                    jSONObject.put(IronSourceSegment.USER_CREATION_DATE, this.L.getUcd());
                }
            }
            ns nsVar = this.M;
            if (nsVar != null) {
                String b10 = nsVar.b();
                if (!TextUtils.isEmpty(b10)) {
                    jSONObject.put("segmentId", b10);
                }
                JSONObject a10 = this.M.a();
                Iterator<String> keys = a10.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    jSONObject.put(next, a10.get(next));
                }
            }
        } catch (JSONException e10) {
            o9.d().a(e10);
            IronLog.INTERNAL.error(e10.toString());
        }
    }

    @Override // com.ironsource.sf
    public void a(boolean z10) {
        this.f27025n = z10;
    }

    @Override // com.ironsource.sf
    public void a(int[] iArr, Context context) {
        this.A = iArr;
        IronSourceUtils.saveDefaultOptInEvents(context, this.I, iArr);
    }

    public boolean a(int i10, int[] iArr) {
        if (a(iArr)) {
            for (int i11 : iArr) {
                if (i10 == i11) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public synchronized boolean a(String str, zb zbVar) {
        if (str.equalsIgnoreCase("none")) {
            return a(this.C) ? a(zbVar.c(), this.C) : this.J.contains(Integer.valueOf(zbVar.c()));
        }
        return false;
    }

    public boolean a(int[] iArr) {
        return iArr != null && iArr.length > 0;
    }
}
