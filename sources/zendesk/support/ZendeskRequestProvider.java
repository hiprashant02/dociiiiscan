package zendesk.support;

import aj.a;
import aj.b;
import aj.f;
import bj.g;
import com.zendesk.logger.Logger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import zendesk.core.AnonymousIdentity;
import zendesk.core.AuthenticationProvider;
import zendesk.core.AuthenticationType;
import zendesk.core.Identity;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes5.dex */
public final class ZendeskRequestProvider implements RequestProvider {
    private static final String ALL_REQUEST_STATUSES = "new,open,pending,hold,solved,closed";
    private static final String GET_REQUESTS_SIDE_LOAD = "public_updated_at,last_commenting_agents,last_comment,first_comment";
    private static final String LOG_TAG = "ZendeskRequestProvider";
    private static final int MAX_TICKET_FIELDS = 5;
    private final AuthenticationProvider authenticationProvider;
    private final SupportBlipsProvider blipsProvider;
    private final SupportSdkMetadata metadata;
    private final ZendeskRequestService requestService;
    private final RequestSessionCache requestSessionCache;
    private final RequestStorage requestStorage;
    private final SupportSettingsProvider settingsProvider;
    private final ZendeskTracker zendeskTracker;

    /* renamed from: zendesk.support.ZendeskRequestProvider$1  reason: invalid class name */
    /* loaded from: classes5.dex */
    class AnonymousClass1 extends ZendeskCallbackSuccess<SupportSdkSettings> {
        final /* synthetic */ f val$callback;
        final /* synthetic */ CreateRequest val$request;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(f fVar, CreateRequest createRequest, f fVar2) {
            super(fVar);
            this.val$request = createRequest;
            this.val$callback = fVar2;
        }

        @Override // zendesk.support.ZendeskCallbackSuccess, aj.f
        public void onSuccess(SupportSdkSettings supportSdkSettings) {
            this.val$request.setMetadata(ZendeskRequestProvider.this.metadata.getDeviceInfoAsMapForMetaData());
            ZendeskRequestProvider.this.addServerTags(this.val$request, supportSdkSettings);
            ZendeskRequestProvider.this.internalCreateRequest(this.val$request, supportSdkSettings.getAuthenticationType(), ZendeskRequestProvider.this.authenticationProvider.getIdentity(), this.val$callback);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: zendesk.support.ZendeskRequestProvider$10  reason: invalid class name */
    /* loaded from: classes5.dex */
    public class AnonymousClass10 extends ZendeskCallbackSuccess<SupportSdkSettings> {
        final /* synthetic */ f val$callback;
        final /* synthetic */ List val$ticketFieldIds;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: zendesk.support.ZendeskRequestProvider$10$1  reason: invalid class name */
        /* loaded from: classes5.dex */
        public class AnonymousClass1 extends ZendeskCallbackSuccess<RawTicketFormResponse> {
            AnonymousClass1(f fVar) {
                super(fVar);
            }

            @Override // zendesk.support.ZendeskCallbackSuccess, aj.f
            public void onSuccess(RawTicketFormResponse rawTicketFormResponse) {
                List<TicketForm> convertTicketFormResponse = ZendeskRequestProvider.convertTicketFormResponse(rawTicketFormResponse.getTicketForms(), rawTicketFormResponse.getTicketFields());
                ZendeskRequestProvider.this.requestSessionCache.updateTicketFormCache(convertTicketFormResponse);
                f fVar = AnonymousClass10.this.val$callback;
                if (fVar != null) {
                    fVar.onSuccess(convertTicketFormResponse);
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass10(f fVar, List list, f fVar2) {
            super(fVar);
            this.val$ticketFieldIds = list;
            this.val$callback = fVar2;
        }

        @Override // zendesk.support.ZendeskCallbackSuccess, aj.f
        public void onSuccess(SupportSdkSettings supportSdkSettings) {
            if (supportSdkSettings.isTicketFormSupportAvailable()) {
                ZendeskRequestProvider.this.requestService.getTicketFormsById(g.h(this.val$ticketFieldIds), new AnonymousClass1(this.val$callback));
                return;
            }
            f fVar = this.val$callback;
            if (fVar != null) {
                fVar.onError(new b("Ticket form support disabled."));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: zendesk.support.ZendeskRequestProvider$11  reason: invalid class name */
    /* loaded from: classes5.dex */
    public class AnonymousClass11 extends f<SupportSdkSettings> {
        final /* synthetic */ f val$callback;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: zendesk.support.ZendeskRequestProvider$11$1  reason: invalid class name */
        /* loaded from: classes5.dex */
        public class AnonymousClass1 extends ZendeskCallbackSuccess<List<Request>> {
            AnonymousClass1(f fVar) {
                super(fVar);
            }

            @Override // zendesk.support.ZendeskCallbackSuccess, aj.f
            public void onSuccess(List<Request> list) {
                AnonymousClass11.this.val$callback.onSuccess(ZendeskRequestProvider.calcRequestUpdates(ZendeskRequestProvider.this.requestStorage.getRequestData()));
            }
        }

        AnonymousClass11(f fVar) {
            this.val$callback = fVar;
        }

        @Override // aj.f
        public void onError(a aVar) {
            this.val$callback.onError(aVar);
        }

        @Override // aj.f
        public void onSuccess(SupportSdkSettings supportSdkSettings) {
            if (!supportSdkSettings.isConversationsEnabled()) {
                ZendeskRequestProvider.answerCallbackOnConversationsDisabled(this.val$callback);
            } else {
                ZendeskRequestProvider.this.getAllRequestsInternal(null, supportSdkSettings.getAuthenticationType(), new AnonymousClass1(this.val$callback));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: zendesk.support.ZendeskRequestProvider$2  reason: invalid class name */
    /* loaded from: classes5.dex */
    public class AnonymousClass2 extends ZendeskCallbackSuccess<Request> {
        final /* synthetic */ f val$callback;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(f fVar, f fVar2) {
            super(fVar);
            this.val$callback = fVar2;
        }

        @Override // zendesk.support.ZendeskCallbackSuccess, aj.f
        public void onSuccess(Request request) {
            if (request != null && request.getId() != null) {
                ZendeskRequestProvider.this.zendeskTracker.requestCreated();
                ZendeskRequestProvider.this.blipsProvider.requestCreated(request.getId());
                ZendeskRequestProvider.this.requestStorage.updateRequestData(Collections.singletonList(request));
                f fVar = this.val$callback;
                if (fVar != null) {
                    fVar.onSuccess(request);
                    return;
                }
                return;
            }
            onError(new b("The request was created, but the ID is unknown."));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: zendesk.support.ZendeskRequestProvider$3  reason: invalid class name */
    /* loaded from: classes5.dex */
    public class AnonymousClass3 extends ZendeskCallbackSuccess<List<Request>> {
        final /* synthetic */ f val$callback;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(f fVar, f fVar2) {
            super(fVar);
            this.val$callback = fVar2;
        }

        @Override // zendesk.support.ZendeskCallbackSuccess, aj.f
        public void onSuccess(List<Request> list) {
            ZendeskRequestProvider.this.requestStorage.updateRequestData(list);
            f fVar = this.val$callback;
            if (fVar != null) {
                fVar.onSuccess(list);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: zendesk.support.ZendeskRequestProvider$4  reason: invalid class name */
    /* loaded from: classes5.dex */
    public class AnonymousClass4 extends ZendeskCallbackSuccess<SupportSdkSettings> {
        final /* synthetic */ f val$callback;
        final /* synthetic */ String val$status;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass4(f fVar, String str, f fVar2) {
            super(fVar);
            this.val$status = str;
            this.val$callback = fVar2;
        }

        @Override // zendesk.support.ZendeskCallbackSuccess, aj.f
        public void onSuccess(SupportSdkSettings supportSdkSettings) {
            if (ZendeskRequestProvider.areConversationsEnabled(supportSdkSettings)) {
                ZendeskRequestProvider.this.getAllRequestsInternal(this.val$status, supportSdkSettings.getAuthenticationType(), this.val$callback);
            } else {
                ZendeskRequestProvider.answerCallbackOnConversationsDisabled(this.val$callback);
            }
        }
    }

    /* renamed from: zendesk.support.ZendeskRequestProvider$5  reason: invalid class name */
    /* loaded from: classes5.dex */
    class AnonymousClass5 extends ZendeskCallbackSuccess<SupportSdkSettings> {
        final /* synthetic */ f val$callback;
        final /* synthetic */ String val$requestId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass5(f fVar, String str, f fVar2) {
            super(fVar);
            this.val$requestId = str;
            this.val$callback = fVar2;
        }

        @Override // zendesk.support.ZendeskCallbackSuccess, aj.f
        public void onSuccess(SupportSdkSettings supportSdkSettings) {
            if (ZendeskRequestProvider.areConversationsEnabled(supportSdkSettings)) {
                ZendeskRequestProvider.this.requestService.getComments(this.val$requestId, this.val$callback);
            } else {
                ZendeskRequestProvider.answerCallbackOnConversationsDisabled(this.val$callback);
            }
        }
    }

    /* renamed from: zendesk.support.ZendeskRequestProvider$6  reason: invalid class name */
    /* loaded from: classes5.dex */
    class AnonymousClass6 extends ZendeskCallbackSuccess<SupportSdkSettings> {
        final /* synthetic */ f val$callback;
        final /* synthetic */ boolean val$onlyAgent;
        final /* synthetic */ String val$requestId;
        final /* synthetic */ Date val$since;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass6(f fVar, String str, Date date, boolean z10, f fVar2) {
            super(fVar);
            this.val$requestId = str;
            this.val$since = date;
            this.val$onlyAgent = z10;
            this.val$callback = fVar2;
        }

        @Override // zendesk.support.ZendeskCallbackSuccess, aj.f
        public void onSuccess(SupportSdkSettings supportSdkSettings) {
            if (ZendeskRequestProvider.areConversationsEnabled(supportSdkSettings)) {
                ZendeskRequestProvider.this.requestService.getCommentsSince(this.val$requestId, this.val$since, this.val$onlyAgent, this.val$callback);
            } else {
                ZendeskRequestProvider.answerCallbackOnConversationsDisabled(this.val$callback);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: zendesk.support.ZendeskRequestProvider$7  reason: invalid class name */
    /* loaded from: classes5.dex */
    public class AnonymousClass7 extends ZendeskCallbackSuccess<Request> {
        final /* synthetic */ f val$callback;
        final /* synthetic */ String val$requestId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass7(f fVar, String str, f fVar2) {
            super(fVar);
            this.val$requestId = str;
            this.val$callback = fVar2;
        }

        @Override // zendesk.support.ZendeskCallbackSuccess, aj.f
        public void onSuccess(Request request) {
            ZendeskRequestProvider.this.zendeskTracker.requestUpdated();
            ZendeskRequestProvider.this.blipsProvider.requestUpdated(this.val$requestId);
            if (request.getId() != null && request.getCommentCount() != null) {
                ZendeskRequestProvider.this.requestStorage.updateRequestData(Collections.singletonList(request));
            } else {
                Logger.k(ZendeskRequestProvider.LOG_TAG, "The ID and / or comment count was missing. Cannot store comment totalUpdates.", new Object[0]);
            }
            f fVar = this.val$callback;
            if (fVar != null) {
                fVar.onSuccess(request.getLastComment());
            }
        }
    }

    /* renamed from: zendesk.support.ZendeskRequestProvider$8  reason: invalid class name */
    /* loaded from: classes5.dex */
    class AnonymousClass8 extends ZendeskCallbackSuccess<SupportSdkSettings> {
        final /* synthetic */ f val$callback;
        final /* synthetic */ EndUserComment val$endUserComment;
        final /* synthetic */ String val$requestId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass8(f fVar, String str, EndUserComment endUserComment, f fVar2) {
            super(fVar);
            this.val$requestId = str;
            this.val$endUserComment = endUserComment;
            this.val$callback = fVar2;
        }

        @Override // zendesk.support.ZendeskCallbackSuccess, aj.f
        public void onSuccess(SupportSdkSettings supportSdkSettings) {
            if (ZendeskRequestProvider.areConversationsEnabled(supportSdkSettings)) {
                ZendeskRequestProvider.this.addCommentInternal(this.val$requestId, this.val$endUserComment, this.val$callback);
            } else {
                ZendeskRequestProvider.answerCallbackOnConversationsDisabled(this.val$callback);
            }
        }
    }

    /* renamed from: zendesk.support.ZendeskRequestProvider$9  reason: invalid class name */
    /* loaded from: classes5.dex */
    class AnonymousClass9 extends ZendeskCallbackSuccess<SupportSdkSettings> {
        final /* synthetic */ f val$callback;
        final /* synthetic */ String val$requestId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass9(f fVar, String str, f fVar2) {
            super(fVar);
            this.val$requestId = str;
            this.val$callback = fVar2;
        }

        @Override // zendesk.support.ZendeskCallbackSuccess, aj.f
        public void onSuccess(SupportSdkSettings supportSdkSettings) {
            if (ZendeskRequestProvider.areConversationsEnabled(supportSdkSettings)) {
                ZendeskRequestProvider.this.requestService.getRequest(this.val$requestId, ZendeskRequestProvider.GET_REQUESTS_SIDE_LOAD, this.val$callback);
            } else {
                ZendeskRequestProvider.answerCallbackOnConversationsDisabled(this.val$callback);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ZendeskRequestProvider(SupportSettingsProvider supportSettingsProvider, ZendeskRequestService zendeskRequestService, AuthenticationProvider authenticationProvider, RequestStorage requestStorage, RequestSessionCache requestSessionCache, ZendeskTracker zendeskTracker, SupportSdkMetadata supportSdkMetadata, SupportBlipsProvider supportBlipsProvider) {
        this.settingsProvider = supportSettingsProvider;
        this.requestService = zendeskRequestService;
        this.authenticationProvider = authenticationProvider;
        this.requestStorage = requestStorage;
        this.requestSessionCache = requestSessionCache;
        this.zendeskTracker = zendeskTracker;
        this.metadata = supportSdkMetadata;
        this.blipsProvider = supportBlipsProvider;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addCommentInternal(String str, EndUserComment endUserComment, f<Comment> fVar) {
        this.requestService.addComment(str, endUserComment, new AnonymousClass7(fVar, str, fVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addServerTags(CreateRequest createRequest, SupportSdkSettings supportSdkSettings) {
        List<String> b10 = bj.a.b(createRequest.getTags(), supportSdkSettings.getContactZendeskTags());
        if (bj.a.i(b10)) {
            Logger.b(LOG_TAG, "Adding tags to feedback...", new Object[0]);
            createRequest.setTags(b10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void answerCallbackOnConversationsDisabled(f fVar) {
        Logger.b(LOG_TAG, "Conversations disabled, this feature is not available on your plan or was disabled.", new Object[0]);
        if (fVar != null) {
            fVar.onError(new b("Access Denied"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean areConversationsEnabled(SupportSdkSettings supportSdkSettings) {
        if (supportSdkSettings == null) {
            return false;
        }
        return supportSdkSettings.isConversationsEnabled();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static RequestUpdates calcRequestUpdates(List<RequestData> list) {
        HashMap hashMap = new HashMap(list.size());
        for (RequestData requestData : list) {
            int unreadComments = requestData.unreadComments();
            if (unreadComments != 0) {
                hashMap.put(requestData.getId(), Integer.valueOf(unreadComments));
            }
        }
        return new RequestUpdates(hashMap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static List<TicketForm> convertTicketFormResponse(List<RawTicketForm> list, List<RawTicketField> list2) {
        ArrayList arrayList = new ArrayList();
        Map<Long, TicketField> createTicketFieldMap = createTicketFieldMap(list2);
        for (RawTicketForm rawTicketForm : list) {
            arrayList.add(createTicketFormFromResponse(rawTicketForm, createTicketFieldMap));
        }
        return arrayList;
    }

    private static Map<Long, TicketField> createTicketFieldMap(List<RawTicketField> list) {
        HashMap hashMap = new HashMap(list.size());
        for (RawTicketField rawTicketField : list) {
            hashMap.put(Long.valueOf(rawTicketField.getId()), TicketField.create(rawTicketField));
        }
        return hashMap;
    }

    private static TicketForm createTicketFormFromResponse(RawTicketForm rawTicketForm, Map<Long, TicketField> map) {
        ArrayList arrayList = new ArrayList();
        for (Long l10 : rawTicketForm.getTicketFieldIds()) {
            if (l10 != null && map.get(l10) != null) {
                arrayList.add(map.get(l10));
            }
        }
        return RawTicketForm.create(rawTicketForm, arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getAllRequestsInternal(String str, AuthenticationType authenticationType, f<List<Request>> fVar) {
        if (g.d(str)) {
            str = ALL_REQUEST_STATUSES;
        }
        AnonymousClass3 anonymousClass3 = new AnonymousClass3(fVar, fVar);
        if (authenticationType == AuthenticationType.ANONYMOUS) {
            List<RequestData> requestData = this.requestStorage.getRequestData();
            ArrayList arrayList = new ArrayList(requestData.size());
            for (RequestData requestData2 : requestData) {
                arrayList.add(requestData2.getId());
            }
            if (bj.a.g(arrayList)) {
                Logger.k(LOG_TAG, "getAllRequestsInternal: There are no requests to fetch", new Object[0]);
                if (fVar != null) {
                    fVar.onSuccess(new ArrayList());
                    return;
                }
                return;
            }
            this.requestService.getAllRequests(g.f(arrayList), str, GET_REQUESTS_SIDE_LOAD, anonymousClass3);
            return;
        }
        this.requestService.getAllRequests(str, GET_REQUESTS_SIDE_LOAD, anonymousClass3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void internalCreateRequest(CreateRequest createRequest, AuthenticationType authenticationType, Identity identity, f<Request> fVar) {
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(fVar, fVar);
        if (authenticationType == AuthenticationType.ANONYMOUS && identity != null && (identity instanceof AnonymousIdentity)) {
            this.requestService.createRequest(((AnonymousIdentity) identity).getSdkGuid(), createRequest, anonymousClass2);
            return;
        }
        this.requestService.createRequest(null, createRequest, anonymousClass2);
    }

    @Override // zendesk.support.RequestProvider
    public void addComment(String str, EndUserComment endUserComment, f<Comment> fVar) {
        this.settingsProvider.getSettings(new AnonymousClass8(fVar, str, endUserComment, fVar));
    }

    @Override // zendesk.support.RequestProvider
    public void createRequest(CreateRequest createRequest, f<Request> fVar) {
        boolean z10;
        if (createRequest == null) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (!z10) {
            Logger.e(LOG_TAG, "configuration is invalid: request null", new Object[0]);
            if (fVar != null) {
                fVar.onError(new b("configuration is invalid: request null"));
                return;
            }
            return;
        }
        this.settingsProvider.getSettings(new AnonymousClass1(fVar, createRequest, fVar));
    }

    @Override // zendesk.support.RequestProvider
    public void getAllRequests(f<List<Request>> fVar) {
        getRequests(null, fVar);
    }

    @Override // zendesk.support.RequestProvider
    public void getComments(String str, f<CommentsResponse> fVar) {
        this.settingsProvider.getSettings(new AnonymousClass5(fVar, str, fVar));
    }

    @Override // zendesk.support.RequestProvider
    public void getCommentsSince(String str, Date date, boolean z10, f<CommentsResponse> fVar) {
        this.settingsProvider.getSettings(new AnonymousClass6(fVar, str, date, z10, fVar));
    }

    @Override // zendesk.support.RequestProvider
    public void getRequest(String str, f<Request> fVar) {
        this.settingsProvider.getSettings(new AnonymousClass9(fVar, str, fVar));
    }

    @Override // zendesk.support.RequestProvider
    public void getRequests(String str, f<List<Request>> fVar) {
        this.settingsProvider.getSettings(new AnonymousClass4(fVar, str, fVar));
    }

    @Override // zendesk.support.RequestProvider
    public void getTicketFormsById(List<Long> list, f<List<TicketForm>> fVar) {
        if (bj.a.g(list)) {
            if (fVar != null) {
                fVar.onError(new b("Ticket forms must at least contain 1 Id"));
                return;
            }
            return;
        }
        ArrayList arrayList = new ArrayList();
        if (list.size() > 5) {
            arrayList.addAll(list.subList(0, 5));
            Logger.b(LOG_TAG, "Maximum number of allowed ticket fields: %d.", 5);
        } else {
            arrayList.addAll(list);
        }
        if (this.requestSessionCache.containsAllTicketForms(arrayList)) {
            if (fVar != null) {
                fVar.onSuccess(this.requestSessionCache.getTicketFormsById(arrayList));
                return;
            }
            return;
        }
        this.settingsProvider.getSettings(new AnonymousClass10(fVar, arrayList, fVar));
    }

    @Override // zendesk.support.RequestProvider
    public void getUpdatesForDevice(f<RequestUpdates> fVar) {
        if (!this.requestStorage.isRequestDataExpired()) {
            fVar.onSuccess(calcRequestUpdates(this.requestStorage.getRequestData()));
        } else {
            this.settingsProvider.getSettings(new AnonymousClass11(fVar));
        }
    }

    @Override // zendesk.support.RequestProvider
    public void markRequestAsRead(String str, int i10) {
        this.requestStorage.markRequestAsRead(str, i10);
    }

    @Override // zendesk.support.RequestProvider
    public void markRequestAsUnread(String str) {
        this.requestStorage.markRequestAsUnread(str);
    }
}
