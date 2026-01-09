package zendesk.support.request;

import dagger.internal.b;
import dagger.internal.d;
import java.util.List;
import zendesk.support.suas.Reducer;
/* loaded from: classes5.dex */
public final class RequestModule_ProvidesReducerFactory implements b<List<Reducer>> {

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes5.dex */
    public static final class InstanceHolder {
        private static final RequestModule_ProvidesReducerFactory INSTANCE = new RequestModule_ProvidesReducerFactory();

        private InstanceHolder() {
        }
    }

    public static RequestModule_ProvidesReducerFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static List<Reducer> providesReducer() {
        return (List) d.e(RequestModule.providesReducer());
    }

    @Override // vj.a
    public List<Reducer> get() {
        return providesReducer();
    }
}
