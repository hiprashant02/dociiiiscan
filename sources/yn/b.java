package yn;

import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.vungle.ads.internal.protos.Sdk$SDKError;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes5.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    private final int f55399a;

    /* renamed from: b  reason: collision with root package name */
    private final int f55400b;

    /* renamed from: c  reason: collision with root package name */
    private final int f55401c;

    /* renamed from: d  reason: collision with root package name */
    private final int f55402d;

    /* renamed from: e  reason: collision with root package name */
    private final int f55403e;

    /* renamed from: f  reason: collision with root package name */
    private final int f55404f;

    /* renamed from: g  reason: collision with root package name */
    private final int f55405g;

    /* renamed from: h  reason: collision with root package name */
    private final int f55406h;

    /* renamed from: i  reason: collision with root package name */
    private final int f55407i;

    /* renamed from: j  reason: collision with root package name */
    private final int f55408j;

    /* renamed from: k  reason: collision with root package name */
    private final int f55409k;

    /* renamed from: l  reason: collision with root package name */
    private final int f55410l;

    /* renamed from: m  reason: collision with root package name */
    private final int f55411m;

    /* renamed from: n  reason: collision with root package name */
    private final int f55412n;

    /* renamed from: o  reason: collision with root package name */
    private final int f55413o;

    /* renamed from: p  reason: collision with root package name */
    private final int f55414p;

    /* renamed from: q  reason: collision with root package name */
    private final int f55415q;

    /* renamed from: r  reason: collision with root package name */
    private final g f55416r;

    /* renamed from: s  reason: collision with root package name */
    private final a f55417s;

    public b(int i10, int i11) {
        this.f55413o = i11;
        this.f55399a = i10;
        if (i10 == 2) {
            this.f55400b = 10;
            this.f55401c = 3;
        } else if (i10 == 3) {
            this.f55400b = 8;
            this.f55401c = 4;
        } else {
            this.f55400b = 6;
            this.f55401c = 6;
        }
        this.f55402d = (this.f55400b * 256) / 8;
        this.f55403e = TTAdConstant.PACKAGE_NAME_CODE;
        int i12 = i10 * TTAdConstant.PACKAGE_NAME_CODE;
        this.f55404f = i12;
        this.f55405g = Sdk$SDKError.Reason.WEBVIEW_ERROR_VALUE;
        int i13 = i10 * Sdk$SDKError.Reason.WEBVIEW_ERROR_VALUE;
        this.f55406h = i13;
        int i14 = this.f55401c;
        int i15 = (i14 * 256) / 8;
        this.f55407i = i15;
        int i16 = i13 + 32;
        this.f55408j = i16;
        this.f55409k = i12;
        this.f55410l = i16;
        this.f55411m = i12 + i16 + 32 + 32;
        this.f55412n = i13 + i15;
        this.f55414p = 4;
        this.f55415q = (256 - (1 << ((10 - i14) - 1))) + 4;
        this.f55416r = new g(this);
        this.f55417s = new a(this);
    }

    public int a() {
        return 10;
    }

    public int b() {
        return this.f55401c;
    }

    public int c() {
        return 32;
    }

    public int d() {
        return this.f55399a;
    }

    public int e() {
        return 256;
    }

    public int f() {
        return this.f55403e;
    }

    public g g() {
        return this.f55416r;
    }
}
