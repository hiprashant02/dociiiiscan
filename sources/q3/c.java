package q3;

import android.graphics.drawable.Drawable;
import t3.l;
/* compiled from: CustomTarget.java */
/* loaded from: classes.dex */
public abstract class c<T> implements h<T> {

    /* renamed from: a  reason: collision with root package name */
    private final int f50900a;

    /* renamed from: b  reason: collision with root package name */
    private final int f50901b;

    /* renamed from: c  reason: collision with root package name */
    private com.bumptech.glide.request.e f50902c;

    public c() {
        this(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    @Override // q3.h
    public final com.bumptech.glide.request.e e() {
        return this.f50902c;
    }

    @Override // q3.h
    public final void h(com.bumptech.glide.request.e eVar) {
        this.f50902c = eVar;
    }

    @Override // q3.h
    public final void j(g gVar) {
        gVar.e(this.f50900a, this.f50901b);
    }

    public c(int i10, int i11) {
        if (l.u(i10, i11)) {
            this.f50900a = i10;
            this.f50901b = i11;
            return;
        }
        throw new IllegalArgumentException("Width and height must both be > 0 or Target#SIZE_ORIGINAL, but given width: " + i10 + " and height: " + i11);
    }

    @Override // com.bumptech.glide.manager.k
    public void onDestroy() {
    }

    @Override // com.bumptech.glide.manager.k
    public void onStart() {
    }

    @Override // com.bumptech.glide.manager.k
    public void onStop() {
    }

    @Override // q3.h
    public void d(Drawable drawable) {
    }

    @Override // q3.h
    public final void g(g gVar) {
    }

    @Override // q3.h
    public void i(Drawable drawable) {
    }
}
