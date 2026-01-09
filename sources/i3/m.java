package i3;

import com.bumptech.glide.load.engine.t;
/* compiled from: SimpleResource.java */
/* loaded from: classes.dex */
public class m<T> implements t<T> {

    /* renamed from: a  reason: collision with root package name */
    protected final T f44880a;

    public m(T t10) {
        this.f44880a = (T) t3.k.d(t10);
    }

    @Override // com.bumptech.glide.load.engine.t
    public Class<T> b() {
        return (Class<T>) this.f44880a.getClass();
    }

    @Override // com.bumptech.glide.load.engine.t
    public final T get() {
        return this.f44880a;
    }

    @Override // com.bumptech.glide.load.engine.t
    public final int getSize() {
        return 1;
    }

    @Override // com.bumptech.glide.load.engine.t
    public void recycle() {
    }
}
