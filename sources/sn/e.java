package sn;

import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.util.HashMap;
import java.util.Map;
import org.bouncycastle.asn1.q;
/* loaded from: classes5.dex */
public class e {

    /* renamed from: h  reason: collision with root package name */
    public static final e f52686h;

    /* renamed from: i  reason: collision with root package name */
    public static final e f52687i;

    /* renamed from: j  reason: collision with root package name */
    public static final e f52688j;

    /* renamed from: k  reason: collision with root package name */
    public static final e f52689k;

    /* renamed from: l  reason: collision with root package name */
    private static final Map<Object, e> f52690l;

    /* renamed from: a  reason: collision with root package name */
    private final int f52691a;

    /* renamed from: b  reason: collision with root package name */
    private final int f52692b;

    /* renamed from: c  reason: collision with root package name */
    private final int f52693c;

    /* renamed from: d  reason: collision with root package name */
    private final int f52694d;

    /* renamed from: e  reason: collision with root package name */
    private final int f52695e;

    /* renamed from: f  reason: collision with root package name */
    private final int f52696f;

    /* renamed from: g  reason: collision with root package name */
    private final q f52697g;

    /* loaded from: classes5.dex */
    static class a extends HashMap<Object, e> {
        a() {
            e eVar = e.f52686h;
            put(Integer.valueOf(eVar.f52691a), eVar);
            e eVar2 = e.f52687i;
            put(Integer.valueOf(eVar2.f52691a), eVar2);
            e eVar3 = e.f52688j;
            put(Integer.valueOf(eVar3.f52691a), eVar3);
            e eVar4 = e.f52689k;
            put(Integer.valueOf(eVar4.f52691a), eVar4);
        }
    }

    static {
        q qVar = bm.a.f7733c;
        f52686h = new e(1, 32, 1, 265, 7, 8516, qVar);
        f52687i = new e(2, 32, 2, Sdk$SDKError.Reason.OMSDK_JS_WRITE_FAILED_VALUE, 6, 4292, qVar);
        f52688j = new e(3, 32, 4, 67, 4, 2180, qVar);
        f52689k = new e(4, 32, 8, 34, 0, 1124, qVar);
        f52690l = new a();
    }

    protected e(int i10, int i11, int i12, int i13, int i14, int i15, q qVar) {
        this.f52691a = i10;
        this.f52692b = i11;
        this.f52693c = i12;
        this.f52694d = i13;
        this.f52695e = i14;
        this.f52696f = i15;
        this.f52697g = qVar;
    }

    public static e e(int i10) {
        return f52690l.get(Integer.valueOf(i10));
    }

    public q b() {
        return this.f52697g;
    }

    public int c() {
        return this.f52692b;
    }

    public int d() {
        return this.f52694d;
    }

    public int f() {
        return this.f52691a;
    }

    public int g() {
        return this.f52693c;
    }
}
