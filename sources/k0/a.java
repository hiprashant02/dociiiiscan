package k0;
/* compiled from: AutoValue_Version.java */
/* loaded from: classes.dex */
final class a extends e {

    /* renamed from: g  reason: collision with root package name */
    private final int f47325g;

    /* renamed from: h  reason: collision with root package name */
    private final int f47326h;

    /* renamed from: i  reason: collision with root package name */
    private final int f47327i;

    /* renamed from: j  reason: collision with root package name */
    private final String f47328j;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(int i10, int i11, int i12, String str) {
        this.f47325g = i10;
        this.f47326h = i11;
        this.f47327i = i12;
        if (str != null) {
            this.f47328j = str;
            return;
        }
        throw new NullPointerException("Null description");
    }

    @Override // k0.e
    String e() {
        return this.f47328j;
    }

    @Override // k0.e
    public int f() {
        return this.f47325g;
    }

    @Override // k0.e
    int g() {
        return this.f47326h;
    }

    @Override // k0.e
    int h() {
        return this.f47327i;
    }
}
