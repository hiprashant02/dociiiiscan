package zendesk.support.request;

import android.content.Context;
import dagger.internal.b;
import dagger.internal.d;
import zendesk.belvedere.a;
/* loaded from: classes5.dex */
public final class RequestModule_ProvidesBelvedereFactory implements b<a> {
    private final vj.a<Context> contextProvider;

    public RequestModule_ProvidesBelvedereFactory(vj.a<Context> aVar) {
        this.contextProvider = aVar;
    }

    public static RequestModule_ProvidesBelvedereFactory create(vj.a<Context> aVar) {
        return new RequestModule_ProvidesBelvedereFactory(aVar);
    }

    public static a providesBelvedere(Context context) {
        return (a) d.e(RequestModule.providesBelvedere(context));
    }

    @Override // vj.a
    public a get() {
        return providesBelvedere(this.contextProvider.get());
    }
}
