package zendesk.classic.messaging.ui;

import com.squareup.picasso.Picasso;
/* compiled from: AvatarStateRenderer_Factory.java */
/* loaded from: classes5.dex */
public final class e implements dagger.internal.b<d> {

    /* renamed from: a  reason: collision with root package name */
    private final vj.a<Picasso> f56460a;

    public e(vj.a<Picasso> aVar) {
        this.f56460a = aVar;
    }

    public static e a(vj.a<Picasso> aVar) {
        return new e(aVar);
    }

    public static d c(Picasso picasso) {
        return new d(picasso);
    }

    @Override // vj.a
    /* renamed from: b */
    public d get() {
        return c(this.f56460a.get());
    }
}
