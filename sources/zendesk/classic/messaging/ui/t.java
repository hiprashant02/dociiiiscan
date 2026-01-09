package zendesk.classic.messaging.ui;

import android.content.res.Resources;
/* compiled from: MessagingCellPropsFactory_Factory.java */
/* loaded from: classes5.dex */
public final class t implements dagger.internal.b<MessagingCellPropsFactory> {

    /* renamed from: a  reason: collision with root package name */
    private final vj.a<Resources> f56550a;

    public t(vj.a<Resources> aVar) {
        this.f56550a = aVar;
    }

    public static t a(vj.a<Resources> aVar) {
        return new t(aVar);
    }

    public static MessagingCellPropsFactory c(Resources resources) {
        return new MessagingCellPropsFactory(resources);
    }

    @Override // vj.a
    /* renamed from: b */
    public MessagingCellPropsFactory get() {
        return c(this.f56550a.get());
    }
}
