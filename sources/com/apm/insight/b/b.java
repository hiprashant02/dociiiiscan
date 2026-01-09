package com.apm.insight.b;

import android.content.Context;
import android.os.SystemClock;
import com.apm.insight.CrashType;
import com.apm.insight.ICrashCallback;
import com.apm.insight.Npth;
import com.apm.insight.nativecrash.NativeImpl;
import com.apm.insight.runtime.k;
import com.apm.insight.runtime.m;
import com.apm.insight.runtime.p;
import com.box.androidsdk.content.models.BoxUser;
import java.io.File;
import java.io.IOException;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
/* compiled from: ANRManager.java */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: z  reason: collision with root package name */
    private static volatile boolean f8754z = true;

    /* renamed from: a  reason: collision with root package name */
    private c f8755a;

    /* renamed from: b  reason: collision with root package name */
    private final Context f8756b;

    /* renamed from: c  reason: collision with root package name */
    private volatile boolean f8757c;

    /* renamed from: g  reason: collision with root package name */
    private JSONObject f8761g;

    /* renamed from: h  reason: collision with root package name */
    private JSONObject f8762h;

    /* renamed from: m  reason: collision with root package name */
    private JSONArray f8767m;

    /* renamed from: n  reason: collision with root package name */
    private JSONObject f8768n;

    /* renamed from: q  reason: collision with root package name */
    private JSONArray f8771q;

    /* renamed from: r  reason: collision with root package name */
    private JSONArray f8772r;

    /* renamed from: s  reason: collision with root package name */
    private JSONObject f8773s;

    /* renamed from: t  reason: collision with root package name */
    private boolean f8774t;

    /* renamed from: v  reason: collision with root package name */
    private volatile boolean f8776v;

    /* renamed from: d  reason: collision with root package name */
    private long f8758d = -1;

    /* renamed from: e  reason: collision with root package name */
    private File f8759e = null;

    /* renamed from: f  reason: collision with root package name */
    private boolean f8760f = true;

    /* renamed from: i  reason: collision with root package name */
    private String f8763i = "unknown";

    /* renamed from: j  reason: collision with root package name */
    private String f8764j = "unknown";

    /* renamed from: k  reason: collision with root package name */
    private String f8765k = "unknown";

    /* renamed from: l  reason: collision with root package name */
    private String f8766l = "npth_inner_default";

    /* renamed from: o  reason: collision with root package name */
    private int f8769o = 0;

    /* renamed from: p  reason: collision with root package name */
    private long f8770p = -1;

    /* renamed from: u  reason: collision with root package name */
    private final Object f8775u = new Object();

    /* renamed from: w  reason: collision with root package name */
    private long f8777w = -1;

    /* renamed from: x  reason: collision with root package name */
    private long f8778x = 0;

    /* renamed from: y  reason: collision with root package name */
    private final Runnable f8779y = new Runnable() { // from class: com.apm.insight.b.b.1
        @Override // java.lang.Runnable
        public final void run() {
            try {
                b.this.g();
            } catch (Throwable th2) {
                com.apm.insight.c.a();
                k.a(th2, "NPTH_CATCH");
            }
        }
    };
    private int A = 0;
    private List<Pattern> B = null;
    private Pattern C = null;
    private File D = null;

    public b(Context context) {
        this.f8756b = context;
    }

    private static String a(float f10) {
        return f10 <= 0.0f ? "0%" : f10 <= 0.1f ? "0% - 10%" : f10 <= 0.3f ? "10% - 30%" : f10 <= 0.6f ? "30% - 60%" : f10 <= 0.9f ? "60% - 90%" : "90% - 100%";
    }

    private boolean h() {
        boolean z10 = !com.apm.insight.l.a.a(this.f8756b);
        if (z10 && com.apm.insight.runtime.a.b.d().e() <= 2000) {
            return false;
        }
        return z10;
    }

    private File i() {
        if (this.D == null) {
            File filesDir = this.f8756b.getFilesDir();
            this.D = new File(filesDir, "has_anr_signal_" + com.apm.insight.l.a.d(this.f8756b).replaceAll(":", "_"));
        }
        return this.D;
    }

    public final void b() {
        if (this.f8757c) {
            this.f8757c = false;
            c cVar = this.f8755a;
            if (cVar != null) {
                cVar.b();
            }
            this.f8755a = null;
        }
    }

    public final void c() {
        c cVar = this.f8755a;
        if (cVar != null) {
            cVar.a();
        }
    }

    public final void d() {
        synchronized (this.f8775u) {
        }
        this.f8779y.run();
    }

    public final void e() {
        if (NativeImpl.h()) {
            try {
                com.apm.insight.l.f.a(i(), String.valueOf(this.A + 1), false);
            } catch (Throwable th2) {
                com.apm.insight.c.a();
                k.a(th2, "NPTH_CATCH");
            }
        }
        this.f8777w = SystemClock.uptimeMillis();
        this.f8776v = true;
    }

    public final void f() {
        File i10 = i();
        try {
            int intValue = Integer.decode(com.apm.insight.l.f.a(i10.getAbsolutePath(), "\n")).intValue();
            this.A = intValue;
            if (intValue >= 2) {
                NativeImpl.a(false);
            } else {
                NativeImpl.a(true);
            }
        } catch (IOException unused) {
            NativeImpl.a(true);
        } catch (Throwable unused2) {
            com.apm.insight.l.f.a(i10);
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(27:41|42|(0)|45|(23:47|50|51|(0)(0)|54|(0)(0)|57|(0)(0)|60|(0)(0)|63|(0)(0)|66|(0)|69|70|71|72|(0)|76|77|(0)|81)|116|51|(0)(0)|54|(0)(0)|57|(0)(0)|60|(0)(0)|63|(0)(0)|66|(0)|69|70|71|72|(0)|76|77|(0)|81) */
    /* JADX WARN: Removed duplicated region for block: B:101:0x035d  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x035f  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0378  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x037b  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x03ac A[Catch: all -> 0x03c4, TRY_LEAVE, TryCatch #2 {all -> 0x03c4, blocks: (B:71:0x0234, B:73:0x023b, B:95:0x02a7, B:99:0x0354, B:103:0x0360, B:107:0x037d, B:109:0x03ac, B:110:0x03b5), top: B:136:0x0234 }] */
    /* JADX WARN: Removed duplicated region for block: B:121:0x03dc A[Catch: all -> 0x03e3, TRY_LEAVE, TryCatch #1 {all -> 0x03e3, blocks: (B:119:0x03ce, B:121:0x03dc), top: B:134:0x03ce }] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x040a A[Catch: all -> 0x0415, TRY_LEAVE, TryCatch #3 {all -> 0x0415, blocks: (B:122:0x03e3, B:124:0x040a), top: B:138:0x03e3 }] */
    /* JADX WARN: Removed duplicated region for block: B:140:0x022f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01c1 A[Catch: all -> 0x0431, TryCatch #10 {all -> 0x0431, blocks: (B:58:0x0146, B:60:0x01c1, B:61:0x01c6, B:63:0x01cc, B:66:0x01d3, B:68:0x01db, B:118:0x03c6, B:125:0x0415, B:67:0x01d6), top: B:150:0x0146 }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x034f  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0352  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    final boolean g() {
        /*
            Method dump skipped, instructions count: 1083
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apm.insight.b.b.g():boolean");
    }

    private JSONObject c(JSONArray jSONArray) {
        JSONObject jSONObject = new JSONObject();
        JSONArray b10 = com.apm.insight.a.b(jSONArray);
        if (b10.length() != jSONArray.length()) {
            this.f8769o++;
        }
        try {
            jSONObject.put("thread_number", 1);
            StringBuilder sb2 = new StringBuilder();
            for (int i10 = 0; i10 < b10.length(); i10++) {
                sb2.append(b10.getString(i10));
                sb2.append('\n');
            }
            jSONObject.put("mainStackFromTrace", sb2.toString());
            return jSONObject;
        } catch (JSONException unused) {
            return null;
        }
    }

    public final void a() {
        if (this.f8757c) {
            return;
        }
        this.f8755a = new c(this);
        this.f8758d = com.apm.insight.e.j();
        this.f8757c = true;
    }

    private void b(long j10) {
        if (this.f8778x != this.f8777w) {
            try {
                this.f8770p = System.currentTimeMillis();
                this.f8772r = f.b().b();
                this.f8771q = j.a(j10);
                this.f8762h = f.b().a(j10).a();
                JSONObject jSONObject = new JSONObject();
                this.f8773s = jSONObject;
                com.apm.insight.l.a.a(this.f8756b, jSONObject);
                this.f8774t = h();
                this.f8760f = !Npth.hasCrash();
            } catch (Throwable unused) {
            }
            try {
                this.f8758d = this.f8770p;
                String b10 = com.apm.insight.l.j.b();
                File file = new File(com.apm.insight.l.j.f(this.f8756b), b10);
                File file2 = new File(file, "trace_" + com.apm.insight.l.a.d(this.f8756b).replace(':', '_') + ".txt");
                file2.getParentFile().mkdirs();
                com.apm.insight.l.f.a(file2, com.apm.insight.l.b.a().format(new Date(System.currentTimeMillis())) + "\n", false);
                p.a("anr_trace", b10);
                NativeImpl.i(file2.getAbsolutePath());
                try {
                    JSONArray a10 = com.apm.insight.l.f.a(file2.getAbsolutePath());
                    this.f8767m = a10;
                    a(a10);
                } catch (IOException unused2) {
                } catch (Throwable th2) {
                    com.apm.insight.c.a();
                    k.a(th2, "NPTH_CATCH");
                }
                if (this.f8761g == null) {
                    this.f8761g = d.a();
                }
            } catch (Throwable th3) {
                com.apm.insight.c.a();
                k.a(th3, "NPTH_CATCH");
            }
            com.apm.insight.a.d();
        } else {
            try {
                this.f8758d = this.f8770p;
                String b11 = com.apm.insight.l.j.b();
                File file3 = new File(com.apm.insight.l.j.f(this.f8756b), b11);
                File file4 = new File(file3, "trace" + com.apm.insight.l.a.d(this.f8756b).replace(':', '_') + ".txt");
                file4.getParentFile().mkdirs();
                com.apm.insight.l.f.a(file4, com.apm.insight.l.b.a().format(new Date(System.currentTimeMillis())) + "\n", false);
                p.a("anr_trace", b11);
                NativeImpl.i(file4.getAbsolutePath());
                try {
                    JSONArray a11 = com.apm.insight.l.f.a(file4.getAbsolutePath());
                    this.f8767m = a11;
                    a(a11);
                } catch (IOException unused3) {
                }
                if (this.f8761g == null) {
                    this.f8761g = d.a();
                }
            } catch (Throwable th4) {
                com.apm.insight.c.a();
                k.a(th4, "NPTH_CATCH");
            }
        }
        long j11 = this.f8777w;
        this.f8778x = j11;
        this.f8777w = -1L;
        if (j11 == -1) {
            this.f8778x = (-1) - 1;
        }
    }

    private boolean a(long j10) {
        if (this.f8776v) {
            this.f8776v = false;
            b(j10);
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0177  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void a(org.json.JSONArray r17) {
        /*
            Method dump skipped, instructions count: 478
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apm.insight.b.b.a(org.json.JSONArray):void");
    }

    private int[] b(JSONArray jSONArray) {
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            String optString = jSONArray.optString(i10);
            int indexOf = (optString == null || optString.isEmpty()) ? -1 : optString.indexOf("utm=");
            if (indexOf > 0) {
                if (this.C == null) {
                    this.C = Pattern.compile("[^0-9]+");
                }
                String[] split = this.C.split(optString.substring(indexOf));
                if (split == null || split.length < 2) {
                    return null;
                }
                int intValue = Integer.decode(split[1]).intValue();
                int intValue2 = Integer.decode(split[2]).intValue();
                return new int[]{intValue, intValue2, intValue + intValue2};
            }
        }
        return null;
    }

    private static String b(float f10) {
        return a(f10 / 100.0f);
    }

    private static void b(String str, JSONArray jSONArray) {
        for (ICrashCallback iCrashCallback : m.a().e()) {
            try {
                if (iCrashCallback instanceof com.apm.insight.b) {
                    ((com.apm.insight.b) iCrashCallback).a(CrashType.ANR, str, (Thread) null, jSONArray);
                } else {
                    iCrashCallback.onCrash(CrashType.ANR, str, null);
                }
            } catch (Throwable th2) {
                com.apm.insight.c.a();
                k.a(th2, "NPTH_CATCH");
            }
        }
    }

    private boolean a(String str) {
        if (this.B == null) {
            JSONArray b10 = com.apm.insight.runtime.a.b();
            if (b10 != null) {
                this.B = new LinkedList();
                this.f8766l = b10.optString(0);
                for (int i10 = 1; i10 < b10.length(); i10++) {
                    try {
                        this.B.add(Pattern.compile(b10.optString(i10)));
                    } catch (Throwable unused) {
                    }
                }
            }
            if (this.B == null) {
                LinkedList linkedList = new LinkedList();
                this.B = linkedList;
                linkedList.add(Pattern.compile("^main$"));
                this.B.add(Pattern.compile("^default_npth_thread$"));
                this.B.add(Pattern.compile("^RenderThread$"));
                this.B.add(Pattern.compile("^Jit thread pool worker thread.*$"));
            }
        }
        for (Pattern pattern : this.B) {
            if (pattern.matcher(str).matches()) {
                return true;
            }
        }
        return false;
    }

    private JSONObject a(String str, JSONArray jSONArray) {
        JSONObject jSONObject = new JSONObject();
        JSONArray b10 = com.apm.insight.a.b(jSONArray);
        if (b10.length() != jSONArray.length()) {
            this.f8769o++;
        }
        try {
            jSONObject.put("thread_name", str);
            jSONObject.put("thread_stack", b10);
            return jSONObject;
        } catch (JSONException unused) {
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:111:0x01f6, code lost:
        if (r8 != 5) goto L131;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x02b3 A[LOOP:2: B:98:0x01e0->B:154:0x02b3, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0351  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0362  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x03ec A[EDGE_INSN: B:237:0x03ec->B:206:0x03ec ?: BREAK  , SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:239:0x03d5 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:240:0x038a A[EDGE_INSN: B:240:0x038a->B:192:0x038a ?: BREAK  , SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void a(java.lang.String r30, org.json.JSONObject r31) {
        /*
            Method dump skipped, instructions count: 1130
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apm.insight.b.b.a(java.lang.String, org.json.JSONObject):void");
    }

    private static void a(HashMap<String, Float> hashMap, JSONObject jSONObject, String str) {
        String concat = "npth_anr_".concat(String.valueOf(str));
        if (hashMap.isEmpty()) {
            jSONObject.put(concat + "_total", "not found");
            return;
        }
        float f10 = 0.0f;
        float f11 = 0.0f;
        float f12 = 0.0f;
        float f13 = 0.0f;
        float f14 = 0.0f;
        for (Map.Entry<String, Float> entry : hashMap.entrySet()) {
            String key = entry.getKey();
            if (key.endsWith(BoxUser.TYPE)) {
                f10 += entry.getValue().floatValue();
            } else if (key.endsWith("kernel")) {
                f11 += entry.getValue().floatValue();
            } else if (key.endsWith("iowait")) {
                f12 += entry.getValue().floatValue();
            } else if (key.endsWith("irq")) {
                f13 += entry.getValue().floatValue();
            } else if (key.endsWith("softirq")) {
                f14 += entry.getValue().floatValue();
            }
        }
        float f15 = f10 + f11 + f12 + f13 + f14;
        jSONObject.put(concat + "_total", b(f15));
        jSONObject.put(concat + "_kernel_user_ratio", a(f11, f15));
        jSONObject.put(concat + "_iowait_user_ratio", a(f12, f15));
    }

    private static String a(float f10, float f11) {
        if (f11 > 0.0f) {
            return a(f10 / f11);
        }
        return f10 > 0.0f ? "100%" : "0%";
    }
}
