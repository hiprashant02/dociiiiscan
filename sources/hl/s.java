package hl;
/* compiled from: Composers.kt */
/* loaded from: classes5.dex */
public final class s extends k {

    /* renamed from: c  reason: collision with root package name */
    private final kotlinx.serialization.json.a f44634c;

    /* renamed from: d  reason: collision with root package name */
    private int f44635d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(m0 writer, kotlinx.serialization.json.a json) {
        super(writer);
        kotlin.jvm.internal.r.g(writer, "writer");
        kotlin.jvm.internal.r.g(json, "json");
        this.f44634c = json;
    }

    @Override // hl.k
    public void b() {
        n(true);
        this.f44635d++;
    }

    @Override // hl.k
    public void c() {
        n(false);
        j("\n");
        int i10 = this.f44635d;
        for (int i11 = 0; i11 < i10; i11++) {
            j(this.f44634c.e().i());
        }
    }

    @Override // hl.k
    public void o() {
        e(' ');
    }

    @Override // hl.k
    public void p() {
        this.f44635d--;
    }
}
