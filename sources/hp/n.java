package hp;

import android.content.Context;
import com.squareup.picasso.Picasso;
/* compiled from: MessagingModule_PicassoFactory.java */
/* loaded from: classes5.dex */
public final class n implements dagger.internal.b<Picasso> {

    /* renamed from: a  reason: collision with root package name */
    private final vj.a<Context> f44705a;

    public n(vj.a<Context> aVar) {
        this.f44705a = aVar;
    }

    public static n a(vj.a<Context> aVar) {
        return new n(aVar);
    }

    public static Picasso c(Context context) {
        return (Picasso) dagger.internal.d.e(l.b(context));
    }

    @Override // vj.a
    /* renamed from: b */
    public Picasso get() {
        return c(this.f44705a.get());
    }
}
