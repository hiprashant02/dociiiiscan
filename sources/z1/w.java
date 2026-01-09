package z1;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewGroupOverlay;
/* compiled from: ViewGroupOverlayApi18.java */
/* loaded from: classes.dex */
class w implements x {

    /* renamed from: a  reason: collision with root package name */
    private final ViewGroupOverlay f55644a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public w(ViewGroup viewGroup) {
        this.f55644a = viewGroup.getOverlay();
    }

    @Override // z1.b0
    public void a(Drawable drawable) {
        this.f55644a.add(drawable);
    }

    @Override // z1.b0
    public void b(Drawable drawable) {
        this.f55644a.remove(drawable);
    }

    @Override // z1.x
    public void c(View view) {
        this.f55644a.add(view);
    }

    @Override // z1.x
    public void d(View view) {
        this.f55644a.remove(view);
    }
}
