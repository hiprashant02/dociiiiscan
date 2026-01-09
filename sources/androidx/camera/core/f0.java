package androidx.camera.core;

import android.graphics.Rect;
import android.media.Image;
import androidx.camera.core.i1;
import java.util.HashSet;
import java.util.Set;
/* compiled from: ForwardingImageProxy.java */
/* loaded from: classes.dex */
public abstract class f0 implements i1 {

    /* renamed from: b  reason: collision with root package name */
    protected final i1 f2789b;

    /* renamed from: a  reason: collision with root package name */
    private final Object f2788a = new Object();

    /* renamed from: c  reason: collision with root package name */
    private final Set<a> f2790c = new HashSet();

    /* compiled from: ForwardingImageProxy.java */
    /* loaded from: classes.dex */
    public interface a {
        void b(i1 i1Var);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public f0(i1 i1Var) {
        this.f2789b = i1Var;
    }

    @Override // androidx.camera.core.i1
    public e1 Q0() {
        return this.f2789b.Q0();
    }

    @Override // androidx.camera.core.i1
    public Image V0() {
        return this.f2789b.V0();
    }

    public void b(a aVar) {
        synchronized (this.f2788a) {
            this.f2790c.add(aVar);
        }
    }

    protected void c() {
        HashSet<a> hashSet;
        synchronized (this.f2788a) {
            hashSet = new HashSet(this.f2790c);
        }
        for (a aVar : hashSet) {
            aVar.b(this);
        }
    }

    @Override // androidx.camera.core.i1, java.lang.AutoCloseable
    public void close() {
        this.f2789b.close();
        c();
    }

    @Override // androidx.camera.core.i1
    public int getFormat() {
        return this.f2789b.getFormat();
    }

    @Override // androidx.camera.core.i1
    public int getHeight() {
        return this.f2789b.getHeight();
    }

    @Override // androidx.camera.core.i1
    public int getWidth() {
        return this.f2789b.getWidth();
    }

    @Override // androidx.camera.core.i1
    public i1.a[] j0() {
        return this.f2789b.j0();
    }

    @Override // androidx.camera.core.i1
    public void p(Rect rect) {
        this.f2789b.p(rect);
    }
}
