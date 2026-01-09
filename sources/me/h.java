package me;

import com.google.zxing.datamatrix.encoder.SymbolShapeHint;
import com.inmobi.commons.core.configs.AdConfig;
import java.nio.charset.StandardCharsets;
/* compiled from: EncoderContext.java */
/* loaded from: classes2.dex */
final class h {

    /* renamed from: a  reason: collision with root package name */
    private final String f48844a;

    /* renamed from: b  reason: collision with root package name */
    private SymbolShapeHint f48845b;

    /* renamed from: c  reason: collision with root package name */
    private com.google.zxing.c f48846c;

    /* renamed from: d  reason: collision with root package name */
    private com.google.zxing.c f48847d;

    /* renamed from: e  reason: collision with root package name */
    private final StringBuilder f48848e;

    /* renamed from: f  reason: collision with root package name */
    int f48849f;

    /* renamed from: g  reason: collision with root package name */
    private int f48850g;

    /* renamed from: h  reason: collision with root package name */
    private k f48851h;

    /* renamed from: i  reason: collision with root package name */
    private int f48852i;

    /* JADX INFO: Access modifiers changed from: package-private */
    public h(String str) {
        byte[] bytes = str.getBytes(StandardCharsets.ISO_8859_1);
        StringBuilder sb2 = new StringBuilder(bytes.length);
        int length = bytes.length;
        for (int i10 = 0; i10 < length; i10++) {
            char c10 = (char) (bytes[i10] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
            if (c10 == '?' && str.charAt(i10) != '?') {
                throw new IllegalArgumentException("Message contains characters outside ISO-8859-1 encoding.");
            }
            sb2.append(c10);
        }
        this.f48844a = sb2.toString();
        this.f48845b = SymbolShapeHint.FORCE_NONE;
        this.f48848e = new StringBuilder(str.length());
        this.f48850g = -1;
    }

    private int h() {
        return this.f48844a.length() - this.f48852i;
    }

    public int a() {
        return this.f48848e.length();
    }

    public StringBuilder b() {
        return this.f48848e;
    }

    public char c() {
        return this.f48844a.charAt(this.f48849f);
    }

    public String d() {
        return this.f48844a;
    }

    public int e() {
        return this.f48850g;
    }

    public int f() {
        return h() - this.f48849f;
    }

    public k g() {
        return this.f48851h;
    }

    public boolean i() {
        if (this.f48849f < h()) {
            return true;
        }
        return false;
    }

    public void j() {
        this.f48850g = -1;
    }

    public void k() {
        this.f48851h = null;
    }

    public void l(com.google.zxing.c cVar, com.google.zxing.c cVar2) {
        this.f48846c = cVar;
        this.f48847d = cVar2;
    }

    public void m(int i10) {
        this.f48852i = i10;
    }

    public void n(SymbolShapeHint symbolShapeHint) {
        this.f48845b = symbolShapeHint;
    }

    public void o(int i10) {
        this.f48850g = i10;
    }

    public void p() {
        q(a());
    }

    public void q(int i10) {
        k kVar = this.f48851h;
        if (kVar == null || i10 > kVar.a()) {
            this.f48851h = k.l(i10, this.f48845b, this.f48846c, this.f48847d, true);
        }
    }

    public void r(char c10) {
        this.f48848e.append(c10);
    }

    public void s(String str) {
        this.f48848e.append(str);
    }
}
