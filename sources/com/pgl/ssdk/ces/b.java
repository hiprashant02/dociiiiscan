package com.pgl.ssdk.ces;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import android.view.MotionEvent;
import com.pgl.ssdk.a0;
import com.pgl.ssdk.b0;
import com.pgl.ssdk.b1;
import com.pgl.ssdk.c0;
import com.pgl.ssdk.ces.out.PglSSConfig;
import com.pgl.ssdk.d0;
import com.pgl.ssdk.e0;
import com.pgl.ssdk.f0;
import com.pgl.ssdk.g0;
import com.pgl.ssdk.h0;
import com.pgl.ssdk.i0;
import com.pgl.ssdk.j0;
import com.pgl.ssdk.l0;
import com.pgl.ssdk.n0;
import com.pgl.ssdk.o0;
import com.pgl.ssdk.s;
import com.pgl.ssdk.t;
import com.pgl.ssdk.t0;
import com.pgl.ssdk.u;
import com.pgl.ssdk.u0;
import com.pgl.ssdk.v;
import com.pgl.ssdk.v0;
import com.pgl.ssdk.w;
import com.pgl.ssdk.x;
import com.pgl.ssdk.y;
import com.pgl.ssdk.z;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import org.json.JSONObject;
/* loaded from: classes3.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    public static boolean f40469a = false;

    /* renamed from: b  reason: collision with root package name */
    private static volatile b f40470b = null;

    /* renamed from: c  reason: collision with root package name */
    private static boolean f40471c = false;

    /* renamed from: d  reason: collision with root package name */
    private static Map<String, Object> f40472d = null;

    /* renamed from: e  reason: collision with root package name */
    private static int f40473e = 1;

    /* renamed from: f  reason: collision with root package name */
    private static t0.a f40474f;

    /* renamed from: h  reason: collision with root package name */
    public Context f40476h;

    /* renamed from: i  reason: collision with root package name */
    private String f40477i;

    /* renamed from: j  reason: collision with root package name */
    private int f40478j;

    /* renamed from: k  reason: collision with root package name */
    private String f40479k;

    /* renamed from: p  reason: collision with root package name */
    private String f40484p;

    /* renamed from: g  reason: collision with root package name */
    public boolean f40475g = false;

    /* renamed from: l  reason: collision with root package name */
    private String f40480l = null;

    /* renamed from: m  reason: collision with root package name */
    private String f40481m = null;

    /* renamed from: n  reason: collision with root package name */
    private String f40482n = null;

    /* renamed from: o  reason: collision with root package name */
    private String f40483o = null;

    /* renamed from: q  reason: collision with root package name */
    private boolean f40485q = false;

    /* loaded from: classes3.dex */
    static class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            x.b(x.b());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.pgl.ssdk.ces.b$b  reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    public class RunnableC0454b implements Runnable {
        RunnableC0454b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            j0.a(b.this.f40476h).a();
            i0.a(b.this.f40476h).a();
        }
    }

    /* loaded from: classes3.dex */
    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            z.b(b.this.f40476h);
        }
    }

    private b(Context context, String str) {
        this.f40476h = context;
        this.f40477i = str;
    }

    public static b a(Context context, String str, int i10, int i11, String str2) {
        if (f40470b == null) {
            synchronized (b.class) {
                if (f40470b == null) {
                    if (context == null) {
                        context = z.a().getApplicationContext();
                    }
                    if (context == null) {
                        f40473e = 4;
                        return null;
                    }
                    a(i10);
                    t0.a b10 = t0.b(context, "nms");
                    if (b10 != null) {
                        f40473e = b10.f40575a;
                        f40474f = b10;
                        return null;
                    }
                    b bVar = new b(context, str);
                    f40470b = bVar;
                    bVar.f40478j = i11;
                    f40470b.f40479k = str2;
                    f40470b.b(context);
                    f40470b.c(a(context));
                    x.c(context);
                    f40473e = 0;
                    o0.b(new a());
                }
            }
        }
        return f40470b;
    }

    private void c(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f40484p = str;
        com.pgl.ssdk.ces.a.meta(104, null, str);
    }

    public static String d() {
        if (h() != null) {
            return h().f40477i;
        }
        return null;
    }

    public static String e() {
        if (h() != null) {
            return h().f40480l;
        }
        return null;
    }

    public static int g() {
        return f40473e;
    }

    public static b h() {
        return f40470b;
    }

    public static t0.a i() {
        return f40474f;
    }

    private void l() {
        b1.a(this.f40476h, this.f40477i);
    }

    public void b() {
        Map<String, Object> map = f40472d;
        if (map != null) {
            Object obj = map.get(PglSSConfig.CUSTOMINFO_KEY_CHECKCLAZZ);
            if (obj instanceof String) {
                String a10 = g0.a((String) obj);
                if (TextUtils.isEmpty(a10)) {
                    return;
                }
                com.pgl.ssdk.ces.a.meta(159, null, a10);
            }
        }
    }

    public long f() {
        return x.a(this.f40476h);
    }

    public String j() {
        return x.c();
    }

    public String k() {
        return b1.b();
    }

    public void m() {
        this.f40485q = true;
        n0.b();
        l();
        a("CZL-L1st", (Map<String, Object>) null);
    }

    public synchronized void d(String str) {
        if (!TextUtils.isEmpty(str) && !str.equals(this.f40482n)) {
            com.pgl.ssdk.ces.a.meta(112, null, str);
            this.f40482n = str;
            b1.c();
        }
    }

    public void c() {
        o0.b(new c());
    }

    private void b(Context context) {
        if (context == null || f40471c) {
            return;
        }
        try {
            com.pgl.ssdk.ces.a.meta(101, null, "1");
            com.pgl.ssdk.ces.a.meta(102, null, this.f40477i);
            com.pgl.ssdk.ces.a.meta(114, null, Integer.valueOf(this.f40478j));
            StringBuilder sb2 = new StringBuilder();
            sb2.append(z.g(context));
            com.pgl.ssdk.ces.a.meta(105, null, sb2.toString());
            com.pgl.ssdk.ces.a.meta(106, null, z.e(context));
            com.pgl.ssdk.ces.a.meta(107, null, z.d(context));
            com.pgl.ssdk.ces.a.meta(108, null, z.c(context));
            com.pgl.ssdk.ces.a.meta(109, null, z.c());
            com.pgl.ssdk.ces.a.meta(110, null, z.b());
            com.pgl.ssdk.ces.a.meta(115, null, this.f40479k);
            f40471c = true;
        } catch (Throwable unused) {
        }
    }

    public synchronized void b(String str) {
        if (!TextUtils.isEmpty(str) && !str.equals(this.f40483o)) {
            com.pgl.ssdk.ces.a.meta(111, null, str);
            this.f40483o = str;
            b1.c();
        }
    }

    private static String a(Context context) {
        String a10 = u0.a(context, "iid");
        if (TextUtils.isEmpty(a10)) {
            String uuid = UUID.randomUUID().toString();
            u0.b(context, "iid", uuid);
            return uuid;
        }
        return a10;
    }

    public static void a(int i10) {
        l0.a(i10);
    }

    public synchronized void a(String str) {
        if (!TextUtils.isEmpty(str) && !str.equals(this.f40480l)) {
            com.pgl.ssdk.ces.a.meta(103, null, str);
            b1.c();
            this.f40480l = str;
        }
    }

    public void a(String str, String str2, String str3, String str4) {
        this.f40480l = str2;
        this.f40482n = str3;
        this.f40481m = str;
        com.pgl.ssdk.ces.a.meta(113, null, str);
        com.pgl.ssdk.ces.a.meta(112, null, str3);
        com.pgl.ssdk.ces.a.meta(103, null, str2);
        com.pgl.ssdk.ces.a.meta(111, null, str4);
        try {
            m();
        } catch (Throwable unused) {
        }
    }

    public Map<String, String> a(String str, byte[] bArr) {
        HashMap hashMap = new HashMap();
        Object[] objArr = new Object[2];
        if (str == null) {
            str = "";
        }
        objArr[0] = str;
        if (bArr == null) {
            bArr = new byte[0];
        }
        objArr[1] = bArr;
        String str2 = (String) com.pgl.ssdk.ces.a.meta(224, this.f40476h, objArr);
        if (!TextUtils.isEmpty(str2)) {
            hashMap.put("X-Armors", str2);
        }
        return hashMap;
    }

    public void a(String str, Map<String, Object> map) {
        try {
            long j10 = "CZL-L1st".equals(str) ? 10000L : 0L;
            Handler b10 = o0.b();
            if (b10 != null) {
                b10.postDelayed(new com.pgl.ssdk.ces.c(this.f40476h, str, map), j10);
            }
            a();
            x.a();
        } catch (Throwable unused) {
        }
    }

    public Object a(int i10, Object obj) {
        if (i10 == 123) {
            return d0.a(this.f40476h);
        }
        if (i10 == 121) {
            return b0.a();
        }
        if (i10 == 122) {
            return b0.b();
        }
        if (i10 == 126) {
            return b0.b(this.f40476h);
        }
        if (i10 == 128) {
            return b0.c(this.f40476h);
        }
        if (i10 == 120) {
            return a0.c();
        }
        if (i10 == 124) {
            return e0.c(this.f40476h);
        }
        if (i10 == 130) {
            return e0.a(this.f40476h);
        }
        if (i10 == 145) {
            return f0.b(this.f40476h);
        }
        if (i10 == 125) {
            return e0.b(this.f40476h);
        }
        if (i10 == 129) {
            return c0.e(this.f40476h);
        }
        if (i10 == 141) {
            return c0.d(this.f40476h);
        }
        if (i10 == 131) {
            return b1.a();
        }
        if (i10 == 134) {
            return j0.a(this.f40476h).b();
        }
        if (i10 == 140) {
            return i0.a(this.f40476h).e();
        }
        if (i10 == 144) {
            return i0.a(this.f40476h).d();
        }
        String str = null;
        if (i10 == 133) {
            try {
                JSONObject jSONObject = new JSONObject();
                for (Map.Entry<String, Object> entry : f40472d.entrySet()) {
                    if (entry.getValue() == null) {
                        jSONObject.put(entry.getKey(), "");
                    } else {
                        jSONObject.put(entry.getKey(), entry.getValue());
                    }
                }
                str = jSONObject.toString();
            } catch (Throwable unused) {
            }
            return str == null ? "{}" : str.trim();
        } else if (i10 == 135) {
            return t.f();
        } else {
            if (i10 == 201) {
                return b0.a(this.f40476h);
            }
            if (i10 == 202) {
                return b0.c();
            }
            if (i10 == 236) {
                return v0.a((String) obj);
            }
            if (i10 == 142) {
                return z.f(this.f40476h);
            }
            if (i10 == 143) {
                return f0.a(this.f40476h);
            }
            if (i10 == 146) {
                try {
                    return t.b();
                } catch (Throwable unused2) {
                    return null;
                }
            } else if (i10 == 147) {
                return Boolean.valueOf(z.h(this.f40476h));
            } else {
                if (i10 == 148) {
                    return s.b(this.f40476h);
                }
                if (i10 == 149) {
                    return u.a(this.f40476h);
                }
                if (i10 == 150) {
                    return Integer.valueOf(v.a());
                }
                if (i10 == 151) {
                    return u.c();
                }
                if (i10 == 161) {
                    return Boolean.valueOf(t.g());
                }
                if (i10 == 163) {
                    return h0.a();
                }
                if (i10 == 164) {
                    return Boolean.valueOf(y.b(this.f40476h));
                }
                if (i10 == 165) {
                    return Integer.valueOf(w.b((String) obj));
                }
                return null;
            }
        }
    }

    public void a(MotionEvent motionEvent) {
        w.a(motionEvent, this.f40476h);
    }

    public void a(Map<String, Object> map) {
        if (map != null) {
            f40472d = map;
        }
    }

    public void a() {
        o0.b(new RunnableC0454b());
    }
}
