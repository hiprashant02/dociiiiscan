package m3;
/* compiled from: GifDrawableResource.java */
/* loaded from: classes.dex */
public class e extends k3.j<c> {
    public e(c cVar) {
        super(cVar);
    }

    @Override // k3.j, com.bumptech.glide.load.engine.p
    public void a() {
        ((c) this.f47364a).e().prepareToDraw();
    }

    @Override // com.bumptech.glide.load.engine.t
    public Class<c> b() {
        return c.class;
    }

    @Override // com.bumptech.glide.load.engine.t
    public int getSize() {
        return ((c) this.f47364a).i();
    }

    @Override // com.bumptech.glide.load.engine.t
    public void recycle() {
        ((c) this.f47364a).stop();
        ((c) this.f47364a).k();
    }
}
