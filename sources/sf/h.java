package sf;
/* compiled from: ParsedTextImpl.java */
/* loaded from: classes4.dex */
public abstract class h implements p {

    /* renamed from: a  reason: collision with root package name */
    private final String f52418a;

    /* renamed from: b  reason: collision with root package name */
    private float f52419b;

    /* renamed from: c  reason: collision with root package name */
    private float f52420c;

    /* renamed from: d  reason: collision with root package name */
    private q f52421d;

    /* renamed from: e  reason: collision with root package name */
    private q f52422e;

    /* renamed from: f  reason: collision with root package name */
    private float f52423f;

    /* renamed from: g  reason: collision with root package name */
    private q f52424g;

    /* JADX INFO: Access modifiers changed from: package-private */
    public h(String str, q qVar, q qVar2, q qVar3, float f10, float f11, float f12) {
        this.f52424g = qVar3;
        this.f52418a = str;
        this.f52421d = qVar;
        this.f52422e = qVar2;
        this.f52419b = f10;
        this.f52420c = f11;
        this.f52423f = f12;
    }

    public abstract boolean d();

    public float e() {
        return this.f52419b;
    }

    public q f() {
        return this.f52424g;
    }

    public float g() {
        return this.f52420c;
    }

    @Override // sf.p
    public String getText() {
        return this.f52418a;
    }

    public q h() {
        return this.f52422e;
    }

    public float i() {
        return this.f52423f;
    }

    public q j() {
        return this.f52421d;
    }

    public float k() {
        return h().f(j()).d();
    }

    public abstract boolean l();
}
