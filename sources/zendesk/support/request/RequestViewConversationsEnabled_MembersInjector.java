package zendesk.support.request;

import com.squareup.picasso.Picasso;
import jj.a;
import zendesk.support.suas.Store;
/* loaded from: classes5.dex */
public final class RequestViewConversationsEnabled_MembersInjector implements a<RequestViewConversationsEnabled> {
    private final vj.a<ActionFactory> afProvider;
    private final vj.a<CellFactory> cellFactoryProvider;
    private final vj.a<Picasso> picassoProvider;
    private final vj.a<Store> storeProvider;

    public RequestViewConversationsEnabled_MembersInjector(vj.a<Store> aVar, vj.a<ActionFactory> aVar2, vj.a<CellFactory> aVar3, vj.a<Picasso> aVar4) {
        this.storeProvider = aVar;
        this.afProvider = aVar2;
        this.cellFactoryProvider = aVar3;
        this.picassoProvider = aVar4;
    }

    public static a<RequestViewConversationsEnabled> create(vj.a<Store> aVar, vj.a<ActionFactory> aVar2, vj.a<CellFactory> aVar3, vj.a<Picasso> aVar4) {
        return new RequestViewConversationsEnabled_MembersInjector(aVar, aVar2, aVar3, aVar4);
    }

    public static void injectAf(RequestViewConversationsEnabled requestViewConversationsEnabled, Object obj) {
        requestViewConversationsEnabled.f56723af = (ActionFactory) obj;
    }

    public static void injectCellFactory(RequestViewConversationsEnabled requestViewConversationsEnabled, Object obj) {
        requestViewConversationsEnabled.cellFactory = (CellFactory) obj;
    }

    public static void injectPicasso(RequestViewConversationsEnabled requestViewConversationsEnabled, Picasso picasso) {
        requestViewConversationsEnabled.picasso = picasso;
    }

    public static void injectStore(RequestViewConversationsEnabled requestViewConversationsEnabled, Store store) {
        requestViewConversationsEnabled.store = store;
    }

    public void injectMembers(RequestViewConversationsEnabled requestViewConversationsEnabled) {
        injectStore(requestViewConversationsEnabled, this.storeProvider.get());
        injectAf(requestViewConversationsEnabled, this.afProvider.get());
        injectCellFactory(requestViewConversationsEnabled, this.cellFactoryProvider.get());
        injectPicasso(requestViewConversationsEnabled, this.picassoProvider.get());
    }
}
