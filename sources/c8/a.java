package c8;
/* compiled from: Point.java */
/* loaded from: classes2.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public final float f7971a;

    /* renamed from: b  reason: collision with root package name */
    public final float f7972b;

    /* renamed from: c  reason: collision with root package name */
    public final long f7973c;

    public a(float f10, float f11, long j10) {
        this.f7971a = f10;
        this.f7972b = f11;
        this.f7973c = j10;
    }

    private float a(a aVar) {
        return (float) Math.sqrt(Math.pow(this.f7971a - aVar.f7971a, 2.0d) + Math.pow(this.f7972b - aVar.f7972b, 2.0d));
    }

    public float b(a aVar) {
        return a(aVar) / ((float) (this.f7973c - aVar.f7973c));
    }
}
