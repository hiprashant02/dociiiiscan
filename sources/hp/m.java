package hp;

import android.content.Context;
/* compiled from: MessagingModule_BelvedereFactory.java */
/* loaded from: classes5.dex */
public final class m implements dagger.internal.b<zendesk.belvedere.a> {

    /* renamed from: a  reason: collision with root package name */
    private final vj.a<Context> f44704a;

    public m(vj.a<Context> aVar) {
        this.f44704a = aVar;
    }

    public static zendesk.belvedere.a a(Context context) {
        return (zendesk.belvedere.a) dagger.internal.d.e(l.a(context));
    }

    public static m b(vj.a<Context> aVar) {
        return new m(aVar);
    }

    @Override // vj.a
    /* renamed from: c */
    public zendesk.belvedere.a get() {
        return a(this.f44704a.get());
    }
}
