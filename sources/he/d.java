package he;

import java.util.List;
/* compiled from: DecoderResult.java */
/* loaded from: classes2.dex */
public final class d {

    /* renamed from: a  reason: collision with root package name */
    private final byte[] f44483a;

    /* renamed from: b  reason: collision with root package name */
    private int f44484b;

    /* renamed from: c  reason: collision with root package name */
    private final String f44485c;

    /* renamed from: d  reason: collision with root package name */
    private final List<byte[]> f44486d;

    /* renamed from: e  reason: collision with root package name */
    private final String f44487e;

    /* renamed from: f  reason: collision with root package name */
    private Integer f44488f;

    /* renamed from: g  reason: collision with root package name */
    private Integer f44489g;

    /* renamed from: h  reason: collision with root package name */
    private Object f44490h;

    /* renamed from: i  reason: collision with root package name */
    private final int f44491i;

    /* renamed from: j  reason: collision with root package name */
    private final int f44492j;

    public d(byte[] bArr, String str, List<byte[]> list, String str2) {
        this(bArr, str, list, str2, -1, -1);
    }

    public List<byte[]> a() {
        return this.f44486d;
    }

    public String b() {
        return this.f44487e;
    }

    public int c() {
        return this.f44484b;
    }

    public Object d() {
        return this.f44490h;
    }

    public byte[] e() {
        return this.f44483a;
    }

    public int f() {
        return this.f44491i;
    }

    public int g() {
        return this.f44492j;
    }

    public String h() {
        return this.f44485c;
    }

    public boolean i() {
        if (this.f44491i >= 0 && this.f44492j >= 0) {
            return true;
        }
        return false;
    }

    public void j(Integer num) {
        this.f44489g = num;
    }

    public void k(Integer num) {
        this.f44488f = num;
    }

    public void l(int i10) {
        this.f44484b = i10;
    }

    public void m(Object obj) {
        this.f44490h = obj;
    }

    public d(byte[] bArr, String str, List<byte[]> list, String str2, int i10, int i11) {
        this.f44483a = bArr;
        this.f44484b = bArr == null ? 0 : bArr.length * 8;
        this.f44485c = str;
        this.f44486d = list;
        this.f44487e = str2;
        this.f44491i = i11;
        this.f44492j = i10;
    }
}
