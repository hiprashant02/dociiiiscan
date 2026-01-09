package jh;
/* compiled from: MiniDrawer.java */
/* loaded from: classes2.dex */
public class e {

    /* renamed from: a  reason: collision with root package name */
    protected sg.b<mh.a> f47227a;

    /* renamed from: b  reason: collision with root package name */
    private b f47228b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f47229c = false;

    /* renamed from: d  reason: collision with root package name */
    private boolean f47230d = false;

    /* renamed from: e  reason: collision with root package name */
    private boolean f47231e = false;

    /* renamed from: f  reason: collision with root package name */
    private boolean f47232f = false;

    /* renamed from: g  reason: collision with root package name */
    private boolean f47233g = true;

    public boolean a(mh.a aVar) {
        if (aVar.isSelectable()) {
            b(aVar.getIdentifier());
            return false;
        }
        return true;
    }

    public void b(long j10) {
        if (j10 == -1) {
            this.f47227a.v();
        }
        int itemCount = this.f47227a.getItemCount();
        for (int i10 = 0; i10 < itemCount; i10++) {
            mh.a G = this.f47227a.G(i10);
            if (G.getIdentifier() == j10 && !G.isSelected()) {
                this.f47227a.v();
                this.f47227a.i0(i10);
            }
        }
    }

    public e d(b bVar) {
        this.f47228b = bVar;
        return this;
    }

    public e c(a aVar) {
        return this;
    }
}
