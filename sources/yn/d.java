package yn;
/* loaded from: classes5.dex */
public class d implements org.bouncycastle.crypto.c {

    /* renamed from: e  reason: collision with root package name */
    public static final d f55419e = new d("lightsaberkem128r3", 2, 128);

    /* renamed from: f  reason: collision with root package name */
    public static final d f55420f = new d("saberkem128r3", 3, 128);

    /* renamed from: g  reason: collision with root package name */
    public static final d f55421g = new d("firesaberkem128r3", 4, 128);

    /* renamed from: h  reason: collision with root package name */
    public static final d f55422h = new d("lightsaberkem192r3", 2, 192);

    /* renamed from: i  reason: collision with root package name */
    public static final d f55423i = new d("saberkem192r3", 3, 192);

    /* renamed from: j  reason: collision with root package name */
    public static final d f55424j = new d("firesaberkem192r3", 4, 192);

    /* renamed from: k  reason: collision with root package name */
    public static final d f55425k = new d("lightsaberkem256r3", 2, 256);

    /* renamed from: l  reason: collision with root package name */
    public static final d f55426l = new d("saberkem256r3", 3, 256);

    /* renamed from: m  reason: collision with root package name */
    public static final d f55427m = new d("firesaberkem256r3", 4, 256);

    /* renamed from: a  reason: collision with root package name */
    private final String f55428a;

    /* renamed from: b  reason: collision with root package name */
    private final int f55429b;

    /* renamed from: c  reason: collision with root package name */
    private final int f55430c;

    /* renamed from: d  reason: collision with root package name */
    private final b f55431d;

    public d(String str, int i10, int i11) {
        this.f55428a = str;
        this.f55429b = i10;
        this.f55430c = i11;
        this.f55431d = new b(i10, i11);
    }
}
