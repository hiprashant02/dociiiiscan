package com.apm.insight.b;

import android.os.Looper;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import com.apm.insight.runtime.r;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.microsoft.identity.common.java.authscheme.TokenAuthenticationScheme;
import java.util.ArrayList;
import java.util.List;
import okhttp3.internal.http2.Settings;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
/* compiled from: LooperDispatchMonitor.java */
/* loaded from: classes.dex */
public final class g {

    /* renamed from: r  reason: collision with root package name */
    private static int f8801r = 2;

    /* renamed from: a  reason: collision with root package name */
    private c f8802a;

    /* renamed from: b  reason: collision with root package name */
    private int f8803b;

    /* renamed from: c  reason: collision with root package name */
    private volatile int f8804c;

    /* renamed from: d  reason: collision with root package name */
    private int f8805d;

    /* renamed from: e  reason: collision with root package name */
    private int f8806e;

    /* renamed from: f  reason: collision with root package name */
    private f f8807f;

    /* renamed from: g  reason: collision with root package name */
    private long f8808g;

    /* renamed from: h  reason: collision with root package name */
    private long f8809h;

    /* renamed from: i  reason: collision with root package name */
    private int f8810i;

    /* renamed from: j  reason: collision with root package name */
    private long f8811j;

    /* renamed from: k  reason: collision with root package name */
    private String f8812k;

    /* renamed from: l  reason: collision with root package name */
    private String f8813l;

    /* renamed from: m  reason: collision with root package name */
    private com.apm.insight.b.e f8814m;

    /* renamed from: n  reason: collision with root package name */
    private volatile boolean f8815n;

    /* renamed from: o  reason: collision with root package name */
    private boolean f8816o;

    /* renamed from: p  reason: collision with root package name */
    private final r f8817p;

    /* renamed from: q  reason: collision with root package name */
    private volatile boolean f8818q;

    /* renamed from: s  reason: collision with root package name */
    private Runnable f8819s;

    /* compiled from: LooperDispatchMonitor.java */
    /* loaded from: classes.dex */
    static class a {

        /* renamed from: a  reason: collision with root package name */
        long f8828a;

        /* renamed from: b  reason: collision with root package name */
        long f8829b;

        /* renamed from: c  reason: collision with root package name */
        long f8830c;

        /* renamed from: d  reason: collision with root package name */
        boolean f8831d;

        /* renamed from: e  reason: collision with root package name */
        int f8832e;

        /* renamed from: f  reason: collision with root package name */
        StackTraceElement[] f8833f;

        private a() {
        }

        /* synthetic */ a(byte b10) {
            this();
        }
    }

    /* compiled from: LooperDispatchMonitor.java */
    /* loaded from: classes.dex */
    static class b {

        /* renamed from: a  reason: collision with root package name */
        a f8834a;

        /* renamed from: b  reason: collision with root package name */
        private int f8835b;

        final void a(a aVar) {
            throw null;
        }
    }

    /* compiled from: LooperDispatchMonitor.java */
    /* loaded from: classes.dex */
    public interface c {
    }

    /* compiled from: LooperDispatchMonitor.java */
    /* loaded from: classes.dex */
    public static class d {
    }

    /* compiled from: LooperDispatchMonitor.java */
    /* loaded from: classes.dex */
    public static class e {

        /* renamed from: a  reason: collision with root package name */
        public long f8836a;

        /* renamed from: b  reason: collision with root package name */
        long f8837b;

        /* renamed from: c  reason: collision with root package name */
        long f8838c;

        /* renamed from: d  reason: collision with root package name */
        int f8839d;

        /* renamed from: e  reason: collision with root package name */
        int f8840e;

        /* renamed from: f  reason: collision with root package name */
        long f8841f;

        /* renamed from: g  reason: collision with root package name */
        long f8842g;

        /* renamed from: h  reason: collision with root package name */
        String f8843h;

        /* renamed from: i  reason: collision with root package name */
        public String f8844i;

        /* renamed from: j  reason: collision with root package name */
        private String f8845j;

        /* renamed from: k  reason: collision with root package name */
        private d f8846k;

        public final JSONObject a() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("msg", g.a(this.f8843h));
                jSONObject.put("cpuDuration", this.f8842g);
                jSONObject.put(IronSourceConstants.EVENTS_DURATION, this.f8841f);
                jSONObject.put("type", this.f8839d);
                jSONObject.put("count", this.f8840e);
                jSONObject.put("messageCount", this.f8840e);
                jSONObject.put("lastDuration", this.f8837b - this.f8838c);
                jSONObject.put("start", this.f8836a);
                jSONObject.put("end", this.f8837b);
                jSONObject.put("block_uuid", (Object) null);
                jSONObject.put("sblock_uuid", (Object) null);
                jSONObject.put("belong_frame", false);
            } catch (JSONException e10) {
                e10.printStackTrace();
            }
            return jSONObject;
        }

        final void b() {
            this.f8839d = -1;
            this.f8840e = -1;
            this.f8841f = -1L;
            this.f8843h = null;
            this.f8845j = null;
            this.f8846k = null;
            this.f8844i = null;
        }
    }

    public g() {
        this((byte) 0);
    }

    static /* synthetic */ b c() {
        return null;
    }

    static /* synthetic */ r e() {
        return null;
    }

    private g(byte b10) {
        this.f8803b = 0;
        this.f8804c = 0;
        this.f8805d = 100;
        this.f8806e = 200;
        this.f8808g = -1L;
        this.f8809h = -1L;
        this.f8810i = -1;
        this.f8811j = -1L;
        this.f8815n = false;
        this.f8816o = false;
        this.f8818q = false;
        this.f8819s = new Runnable() { // from class: com.apm.insight.b.g.2

            /* renamed from: b  reason: collision with root package name */
            private long f8822b;

            /* renamed from: a  reason: collision with root package name */
            private long f8821a = 0;

            /* renamed from: c  reason: collision with root package name */
            private int f8823c = -1;

            /* renamed from: d  reason: collision with root package name */
            private int f8824d = 0;

            /* renamed from: e  reason: collision with root package name */
            private int f8825e = 0;

            @Override // java.lang.Runnable
            public final void run() {
                long uptimeMillis = SystemClock.uptimeMillis();
                if (g.c().f8834a == null) {
                    a aVar = new a((byte) 0);
                    if (this.f8823c == g.this.f8804c) {
                        this.f8824d++;
                    } else {
                        this.f8824d = 0;
                        this.f8825e = 0;
                        this.f8822b = uptimeMillis;
                    }
                    this.f8823c = g.this.f8804c;
                    int i10 = this.f8824d;
                    if (i10 > 0 && i10 - this.f8825e >= g.f8801r && this.f8821a != 0 && uptimeMillis - this.f8822b > 700 && g.this.f8818q) {
                        aVar.f8833f = Looper.getMainLooper().getThread().getStackTrace();
                        this.f8825e = this.f8824d;
                    }
                    aVar.f8831d = g.this.f8818q;
                    aVar.f8830c = (uptimeMillis - this.f8821a) - 300;
                    aVar.f8828a = uptimeMillis;
                    long uptimeMillis2 = SystemClock.uptimeMillis();
                    this.f8821a = uptimeMillis2;
                    aVar.f8829b = uptimeMillis2 - uptimeMillis;
                    aVar.f8832e = g.this.f8804c;
                    g.e().a(g.this.f8819s, 300L);
                    g.c().a(aVar);
                    return;
                }
                throw null;
            }
        };
        this.f8802a = new c() { // from class: com.apm.insight.b.g.1
        };
        this.f8817p = null;
    }

    static /* synthetic */ int d(g gVar) {
        int i10 = gVar.f8803b;
        gVar.f8803b = i10 + 1;
        return i10;
    }

    public final JSONArray b() {
        JSONArray jSONArray = new JSONArray();
        try {
            int i10 = 0;
            for (e eVar : this.f8807f.a()) {
                if (eVar != null) {
                    i10++;
                    jSONArray.put(eVar.a().put("id", i10));
                }
            }
        } catch (Throwable unused) {
        }
        return jSONArray;
    }

    public final void a() {
        if (this.f8815n) {
            return;
        }
        this.f8815n = true;
        this.f8805d = 100;
        this.f8806e = 300;
        this.f8807f = new f(100);
        this.f8814m = new com.apm.insight.b.e() { // from class: com.apm.insight.b.g.3
            @Override // com.apm.insight.b.e
            public final boolean a() {
                return true;
            }

            @Override // com.apm.insight.b.e
            public final void b(String str) {
                super.b(str);
                g.d(g.this);
                g.a(g.this, false, com.apm.insight.b.e.f8795a);
                g gVar = g.this;
                gVar.f8812k = gVar.f8813l;
                g.this.f8813l = "no message running";
                g.this.f8818q = false;
            }

            @Override // com.apm.insight.b.e
            public final void a(String str) {
                g.this.f8818q = true;
                g.this.f8813l = str;
                super.a(str);
                g.a(g.this, true, com.apm.insight.b.e.f8795a);
            }
        };
        h.a();
        h.a(this.f8814m);
        j.a(j.a());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LooperDispatchMonitor.java */
    /* loaded from: classes.dex */
    public static class f {

        /* renamed from: a  reason: collision with root package name */
        private int f8847a;

        /* renamed from: b  reason: collision with root package name */
        private int f8848b;

        /* renamed from: c  reason: collision with root package name */
        private e f8849c;

        /* renamed from: d  reason: collision with root package name */
        private List<e> f8850d = new ArrayList();

        f(int i10) {
            this.f8847a = i10;
        }

        final e a(int i10) {
            e eVar = this.f8849c;
            if (eVar != null) {
                eVar.f8839d = i10;
                this.f8849c = null;
                return eVar;
            }
            e eVar2 = new e();
            eVar2.f8839d = i10;
            return eVar2;
        }

        final void a(e eVar) {
            int size = this.f8850d.size();
            int i10 = this.f8847a;
            if (size < i10) {
                this.f8850d.add(eVar);
                this.f8848b = this.f8850d.size();
                return;
            }
            int i11 = this.f8848b % i10;
            this.f8848b = i11;
            e eVar2 = this.f8850d.set(i11, eVar);
            eVar2.b();
            this.f8849c = eVar2;
            this.f8848b++;
        }

        final List<e> a() {
            ArrayList arrayList = new ArrayList();
            int i10 = 0;
            if (this.f8850d.size() == this.f8847a) {
                for (int i11 = this.f8848b; i11 < this.f8850d.size(); i11++) {
                    arrayList.add(this.f8850d.get(i11));
                }
                while (i10 < this.f8848b - 1) {
                    arrayList.add(this.f8850d.get(i10));
                    i10++;
                }
            } else {
                while (i10 < this.f8850d.size()) {
                    arrayList.add(this.f8850d.get(i10));
                    i10++;
                }
            }
            return arrayList;
        }
    }

    private void a(int i10, long j10, String str) {
        a(i10, j10, str, true);
    }

    private void a(int i10, long j10, String str, boolean z10) {
        this.f8816o = true;
        e a10 = this.f8807f.a(i10);
        a10.f8841f = j10 - this.f8808g;
        if (z10) {
            long currentThreadTimeMillis = SystemClock.currentThreadTimeMillis();
            a10.f8842g = currentThreadTimeMillis - this.f8811j;
            this.f8811j = currentThreadTimeMillis;
        } else {
            a10.f8842g = -1L;
        }
        a10.f8840e = this.f8803b;
        a10.f8843h = str;
        a10.f8844i = this.f8812k;
        a10.f8836a = this.f8808g;
        a10.f8837b = j10;
        a10.f8838c = this.f8809h;
        this.f8807f.a(a10);
        this.f8803b = 0;
        this.f8808g = j10;
    }

    public final e a(long j10) {
        e eVar = new e();
        eVar.f8843h = this.f8813l;
        eVar.f8844i = this.f8812k;
        eVar.f8841f = j10 - this.f8809h;
        eVar.f8842g = a(this.f8810i) - this.f8811j;
        eVar.f8840e = this.f8803b;
        return eVar;
    }

    public static String a(String str) {
        String str2;
        if (TextUtils.isEmpty(str)) {
            return "unknown message";
        }
        try {
            String[] split = str.split(":");
            String str3 = split.length == 2 ? split[1] : "";
            if (str.contains("{") && str.contains("}")) {
                str2 = str.split("\\{")[0];
                try {
                    str = str2 + str.split("\\}")[1];
                } catch (Throwable unused) {
                    return str2;
                }
            } else {
                str2 = str;
            }
            if (str.contains("@")) {
                String[] split2 = str.split("@");
                if (split2.length > 1) {
                    str = split2[0];
                }
            }
            if (str.contains("(") && str.contains(")") && !str.endsWith(" null")) {
                String[] split3 = str.split("\\(");
                if (split3.length > 1) {
                    str = split3[1];
                }
                str = str.replace(")", "");
            }
            if (str.startsWith(TokenAuthenticationScheme.SCHEME_DELIMITER)) {
                str = str.replace(TokenAuthenticationScheme.SCHEME_DELIMITER, "");
            }
            return str + str3;
        } catch (Throwable unused2) {
            return str;
        }
    }

    private static long a(int i10) {
        if (i10 < 0) {
            return 0L;
        }
        try {
            return com.apm.insight.runtime.f.a(i10);
        } catch (Throwable unused) {
            return 0L;
        }
    }

    static /* synthetic */ void a(g gVar, boolean z10, long j10) {
        int i10 = gVar.f8804c + 1;
        gVar.f8804c = i10;
        gVar.f8804c = i10 & Settings.DEFAULT_INITIAL_WINDOW_SIZE;
        gVar.f8816o = false;
        if (gVar.f8808g < 0) {
            gVar.f8808g = j10;
        }
        if (gVar.f8809h < 0) {
            gVar.f8809h = j10;
        }
        if (gVar.f8810i < 0) {
            gVar.f8810i = Process.myTid();
            gVar.f8811j = SystemClock.currentThreadTimeMillis();
        }
        int i11 = gVar.f8806e;
        if (j10 - gVar.f8808g > i11) {
            long j11 = gVar.f8809h;
            if (j10 - j11 <= i11) {
                gVar.a(9, j10, gVar.f8813l);
            } else if (z10) {
                if (gVar.f8803b == 0) {
                    gVar.a(1, j10, "no message running");
                } else {
                    gVar.a(9, j11, gVar.f8812k);
                    gVar.a(1, j10, "no message running", false);
                }
            } else if (gVar.f8803b == 0) {
                gVar.a(8, j10, gVar.f8813l, true);
            } else {
                gVar.a(9, j11, gVar.f8812k, false);
                gVar.a(8, j10, gVar.f8813l, true);
            }
        }
        gVar.f8809h = j10;
    }
}
