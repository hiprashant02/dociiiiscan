package zendesk.support.request;

import com.squareup.picasso.Picasso;
import jj.a;
import zendesk.support.suas.Store;
/* loaded from: classes5.dex */
public final class RequestViewConversationsDisabled_MembersInjector implements a<RequestViewConversationsDisabled> {
    private final vj.a<ActionFactory> afProvider;
    private final vj.a<Picasso> picassoProvider;
    private final vj.a<Store> storeProvider;

    public RequestViewConversationsDisabled_MembersInjector(vj.a<Store> aVar, vj.a<ActionFactory> aVar2, vj.a<Picasso> aVar3) {
        this.storeProvider = aVar;
        this.afProvider = aVar2;
        this.picassoProvider = aVar3;
    }

    public static a<RequestViewConversationsDisabled> create(vj.a<Store> aVar, vj.a<ActionFactory> aVar2, vj.a<Picasso> aVar3) {
        return new RequestViewConversationsDisabled_MembersInjector(aVar, aVar2, aVar3);
    }

    public static void injectAf(RequestViewConversationsDisabled requestViewConversationsDisabled, Object obj) {
        requestViewConversationsDisabled.f56722af = (ActionFactory) obj;
    }

    public static void injectPicasso(RequestViewConversationsDisabled requestViewConversationsDisabled, Picasso picasso) {
        requestViewConversationsDisabled.picasso = picasso;
    }

    public static void injectStore(RequestViewConversationsDisabled requestViewConversationsDisabled, Store store) {
        requestViewConversationsDisabled.store = store;
    }

    public void injectMembers(RequestViewConversationsDisabled requestViewConversationsDisabled) {
        injectStore(requestViewConversationsDisabled, this.storeProvider.get());
        injectAf(requestViewConversationsDisabled, this.afProvider.get());
        injectPicasso(requestViewConversationsDisabled, this.picassoProvider.get());
    }
}
