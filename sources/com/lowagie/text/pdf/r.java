package com.lowagie.text.pdf;

import com.inmobi.commons.core.configs.AdConfig;
import com.lowagie.text.ExceptionConverter;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import org.opencv.android.LoaderCallbackInterface;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: FontDetails.java */
/* loaded from: classes4.dex */
public class r {

    /* renamed from: a  reason: collision with root package name */
    u1 f29898a;

    /* renamed from: b  reason: collision with root package name */
    a2 f29899b;

    /* renamed from: c  reason: collision with root package name */
    c f29900c;

    /* renamed from: d  reason: collision with root package name */
    b4 f29901d;

    /* renamed from: e  reason: collision with root package name */
    h f29902e;

    /* renamed from: f  reason: collision with root package name */
    byte[] f29903f;

    /* renamed from: g  reason: collision with root package name */
    HashMap<Integer, int[]> f29904g;

    /* renamed from: h  reason: collision with root package name */
    x f29905h;

    /* renamed from: i  reason: collision with root package name */
    int f29906i;

    /* renamed from: j  reason: collision with root package name */
    boolean f29907j;

    /* renamed from: k  reason: collision with root package name */
    protected boolean f29908k = true;

    /* JADX INFO: Access modifiers changed from: package-private */
    public r(a2 a2Var, u1 u1Var, c cVar) {
        this.f29899b = a2Var;
        this.f29898a = u1Var;
        this.f29900c = cVar;
        int u10 = cVar.u();
        this.f29906i = u10;
        if (u10 != 0 && u10 != 1) {
            if (u10 != 2) {
                if (u10 == 3) {
                    this.f29904g = new HashMap<>();
                    this.f29901d = (b4) cVar;
                    this.f29907j = cVar.J();
                    return;
                }
                return;
            }
            this.f29905h = new x();
            this.f29902e = (h) cVar;
            return;
        }
        this.f29903f = new byte[256];
    }

    private byte[] b(String str) {
        int charAt;
        int length = str.length();
        char[] cArr = new char[length];
        int i10 = 0;
        int i11 = 0;
        while (i10 < length) {
            if (com.lowagie.text.n0.g(str, i10)) {
                charAt = com.lowagie.text.n0.c(str, i10);
                i10++;
            } else {
                charAt = str.charAt(i10);
            }
            int[] X = this.f29901d.X(charAt);
            if (X != null) {
                int i12 = X[0];
                Integer valueOf = Integer.valueOf(i12);
                if (!this.f29904g.containsKey(valueOf)) {
                    this.f29904g.put(valueOf, new int[]{i12, X[1], charAt});
                }
                cArr[i11] = (char) i12;
                i11++;
            }
            i10++;
        }
        return new String(cArr, 0, i11).getBytes("UnicodeBigUnmarked");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public byte[] a(String str, String str2) {
        int i10 = this.f29906i;
        if (i10 != 0 && i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    if (i10 != 4) {
                        if (i10 != 5) {
                            return null;
                        }
                        return this.f29900c.c(str);
                    }
                    return this.f29900c.c(str);
                }
                try {
                    char[] cArr = new char[str.length()];
                    if (this.f29907j) {
                        byte[] c10 = h1.c(str, "symboltt");
                        int length = c10.length;
                        int i11 = 0;
                        for (int i12 = 0; i12 < length; i12++) {
                            int[] X = this.f29901d.X(c10[i12] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
                            if (X != null) {
                                this.f29904g.put(Integer.valueOf(X[0]), new int[]{X[0], X[1], this.f29901d.C(c10[i12] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED)});
                                cArr[i11] = (char) X[0];
                                i11++;
                            }
                        }
                        return new String(cArr, 0, i11).getBytes("UnicodeBigUnmarked");
                    }
                    String str3 = ((b4) c()).f30143z;
                    if (t.b() && str3 != null && str3.length() > 0 && (str3.contains(".ttf") || str3.contains(".TTF"))) {
                        return t.a(this.f29901d, str, str3, this.f29904g, str2);
                    }
                    return b(str);
                } catch (UnsupportedEncodingException e10) {
                    throw new ExceptionConverter(e10);
                }
            }
            int length2 = str.length();
            for (int i13 = 0; i13 < length2; i13++) {
                this.f29905h.g(this.f29902e.S(str.charAt(i13)), 0);
            }
            return this.f29900c.c(str);
        }
        byte[] c11 = this.f29900c.c(str);
        int length3 = c11.length;
        for (byte b10 : c11) {
            this.f29903f[b10 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED] = 1;
        }
        return c11;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public c c() {
        return this.f29900c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a2 d() {
        return this.f29899b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public u1 e() {
        return this.f29898a;
    }

    public void f(boolean z10) {
        this.f29908k = z10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void g(q3 q3Var) {
        try {
            int i10 = this.f29906i;
            if (i10 != 0 && i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        if (i10 == 5) {
                            this.f29900c.M(q3Var, this.f29898a, null);
                            return;
                        }
                        return;
                    }
                    this.f29900c.M(q3Var, this.f29898a, new Object[]{this.f29904g, Boolean.valueOf(this.f29908k)});
                    return;
                }
                this.f29900c.M(q3Var, this.f29898a, new Object[]{this.f29905h});
                return;
            }
            int i11 = 0;
            while (i11 < 256 && this.f29903f[i11] == 0) {
                i11++;
            }
            int i12 = LoaderCallbackInterface.INIT_FAILED;
            int i13 = 255;
            while (i13 >= i11 && this.f29903f[i13] == 0) {
                i13--;
            }
            if (i11 > 255) {
                i11 = 255;
            } else {
                i12 = i13;
            }
            this.f29900c.M(q3Var, this.f29898a, new Object[]{Integer.valueOf(i11), Integer.valueOf(i12), this.f29903f, Boolean.valueOf(this.f29908k)});
        } catch (Exception e10) {
            throw new ExceptionConverter(e10);
        }
    }
}
