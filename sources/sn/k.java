package sn;

import java.util.HashMap;
import java.util.Map;
import org.bouncycastle.asn1.q;
/* loaded from: classes5.dex */
public class k {

    /* renamed from: e  reason: collision with root package name */
    public static final k f52722e;

    /* renamed from: f  reason: collision with root package name */
    public static final k f52723f;

    /* renamed from: g  reason: collision with root package name */
    public static final k f52724g;

    /* renamed from: h  reason: collision with root package name */
    public static final k f52725h;

    /* renamed from: i  reason: collision with root package name */
    public static final k f52726i;

    /* renamed from: j  reason: collision with root package name */
    private static Map<Object, k> f52727j;

    /* renamed from: a  reason: collision with root package name */
    private final int f52728a;

    /* renamed from: b  reason: collision with root package name */
    private final int f52729b;

    /* renamed from: c  reason: collision with root package name */
    private final int f52730c;

    /* renamed from: d  reason: collision with root package name */
    private final q f52731d;

    /* loaded from: classes5.dex */
    static class a extends HashMap<Object, k> {
        a() {
            k kVar = k.f52722e;
            put(Integer.valueOf(kVar.f52728a), kVar);
            k kVar2 = k.f52723f;
            put(Integer.valueOf(kVar2.f52728a), kVar2);
            k kVar3 = k.f52724g;
            put(Integer.valueOf(kVar3.f52728a), kVar3);
            k kVar4 = k.f52725h;
            put(Integer.valueOf(kVar4.f52728a), kVar4);
            k kVar5 = k.f52726i;
            put(Integer.valueOf(kVar5.f52728a), kVar5);
        }
    }

    static {
        q qVar = bm.a.f7733c;
        f52722e = new k(5, 32, 5, qVar);
        f52723f = new k(6, 32, 10, qVar);
        f52724g = new k(7, 32, 15, qVar);
        f52725h = new k(8, 32, 20, qVar);
        f52726i = new k(9, 32, 25, qVar);
        f52727j = new a();
    }

    protected k(int i10, int i11, int i12, q qVar) {
        this.f52728a = i10;
        this.f52729b = i11;
        this.f52730c = i12;
        this.f52731d = qVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static k e(int i10) {
        return f52727j.get(Integer.valueOf(i10));
    }

    public q b() {
        return this.f52731d;
    }

    public int c() {
        return this.f52730c;
    }

    public int d() {
        return this.f52729b;
    }

    public int f() {
        return this.f52728a;
    }
}
