package qn;

import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
/* loaded from: classes5.dex */
public class f implements org.bouncycastle.crypto.c {

    /* renamed from: i  reason: collision with root package name */
    private static int[] f51217i;

    /* renamed from: n  reason: collision with root package name */
    public static final f f51222n;

    /* renamed from: o  reason: collision with root package name */
    public static final f f51223o;

    /* renamed from: a  reason: collision with root package name */
    private final String f51232a;

    /* renamed from: b  reason: collision with root package name */
    private final int f51233b;

    /* renamed from: c  reason: collision with root package name */
    private final int f51234c;

    /* renamed from: d  reason: collision with root package name */
    private final int f51235d;

    /* renamed from: e  reason: collision with root package name */
    private final int[] f51236e;

    /* renamed from: f  reason: collision with root package name */
    private final boolean f51237f;

    /* renamed from: g  reason: collision with root package name */
    private final int f51238g;

    /* renamed from: h  reason: collision with root package name */
    private final d f51239h;

    /* renamed from: j  reason: collision with root package name */
    private static int[] f51218j = {10, 9, 6, 0};

    /* renamed from: k  reason: collision with root package name */
    private static int[] f51219k = {7, 2, 1, 0};

    /* renamed from: l  reason: collision with root package name */
    private static int[] f51220l = {8, 0};

    /* renamed from: m  reason: collision with root package name */
    private static int[] f51221m = {7, 2, 1, 0};

    /* renamed from: p  reason: collision with root package name */
    public static final f f51224p = new f("mceliece460896", 13, 4608, 96, f51218j, false, 192);

    /* renamed from: q  reason: collision with root package name */
    public static final f f51225q = new f("mceliece460896f", 13, 4608, 96, f51218j, true, 192);

    /* renamed from: r  reason: collision with root package name */
    public static final f f51226r = new f("mceliece6688128", 13, 6688, 128, f51219k, false, 256);

    /* renamed from: s  reason: collision with root package name */
    public static final f f51227s = new f("mceliece6688128f", 13, 6688, 128, f51219k, true, 256);

    /* renamed from: t  reason: collision with root package name */
    public static final f f51228t = new f("mceliece6960119", 13, 6960, 119, f51220l, false, 256);

    /* renamed from: u  reason: collision with root package name */
    public static final f f51229u = new f("mceliece6960119f", 13, 6960, 119, f51220l, true, 256);

    /* renamed from: v  reason: collision with root package name */
    public static final f f51230v = new f("mceliece8192128", 13, UserMetadata.MAX_INTERNAL_KEY_SIZE, 128, f51221m, false, 256);

    /* renamed from: w  reason: collision with root package name */
    public static final f f51231w = new f("mceliece8192128f", 13, UserMetadata.MAX_INTERNAL_KEY_SIZE, 128, f51221m, true, 256);

    static {
        int[] iArr = {3, 1, 0};
        f51217i = iArr;
        f51222n = new f("mceliece348864", 12, 3488, 64, iArr, false, 128);
        f51223o = new f("mceliece348864f", 12, 3488, 64, f51217i, true, 128);
    }

    private f(String str, int i10, int i11, int i12, int[] iArr, boolean z10, int i13) {
        this.f51232a = str;
        this.f51233b = i10;
        this.f51234c = i11;
        this.f51235d = i12;
        this.f51236e = iArr;
        this.f51237f = z10;
        this.f51238g = i13;
        this.f51239h = new d(i10, i11, i12, iArr, z10, i13);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public d a() {
        return this.f51239h;
    }

    public int b() {
        return this.f51235d;
    }
}
