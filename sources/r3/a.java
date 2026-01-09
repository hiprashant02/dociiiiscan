package r3;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.DataSource;
import r3.f;
/* compiled from: BitmapContainerTransitionFactory.java */
/* loaded from: classes.dex */
public abstract class a<R> implements g<R> {

    /* renamed from: a  reason: collision with root package name */
    private final g<Drawable> f51315a;

    /* compiled from: BitmapContainerTransitionFactory.java */
    /* renamed from: r3.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    private final class C0685a implements f<R> {

        /* renamed from: a  reason: collision with root package name */
        private final f<Drawable> f51316a;

        C0685a(f<Drawable> fVar) {
            this.f51316a = fVar;
        }

        @Override // r3.f
        public boolean a(R r10, f.a aVar) {
            return this.f51316a.a(new BitmapDrawable(aVar.getView().getResources(), a.this.b(r10)), aVar);
        }
    }

    public a(g<Drawable> gVar) {
        this.f51315a = gVar;
    }

    @Override // r3.g
    public f<R> a(DataSource dataSource, boolean z10) {
        return new C0685a(this.f51315a.a(dataSource, z10));
    }

    protected abstract Bitmap b(R r10);
}
