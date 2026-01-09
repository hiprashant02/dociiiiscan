package zendesk.support;

import aj.d;
import aj.f;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes5.dex */
public class ZendeskRequestService {
    private static final String LOG_TAG = "ZendeskRequestService";
    private static final String ROLE_AGENT = "agent";
    private static final String ROLE_USER = "end_user";
    private static final String TICKET_FIELDS_INCLUDE = "ticket_fields";
    private final DateFormat iso8601;
    private final d.b<RequestResponse, Request> requestExtractor;
    private final RequestService requestService;
    private final d.b<RequestsResponse, List<Request>> requestsExtractor;

    /* renamed from: zendesk.support.ZendeskRequestService$1  reason: invalid class name */
    /* loaded from: classes5.dex */
    class AnonymousClass1 implements d.b<RequestResponse, Request> {
        AnonymousClass1() {
        }

        @Override // aj.d.b
        public Request extract(RequestResponse requestResponse) {
            return requestResponse.getRequest();
        }
    }

    /* renamed from: zendesk.support.ZendeskRequestService$2  reason: invalid class name */
    /* loaded from: classes5.dex */
    class AnonymousClass2 implements d.b<RequestResponse, Request> {
        AnonymousClass2() {
        }

        @Override // aj.d.b
        public Request extract(RequestResponse requestResponse) {
            return requestResponse.getRequest();
        }
    }

    /* renamed from: zendesk.support.ZendeskRequestService$3  reason: invalid class name */
    /* loaded from: classes5.dex */
    class AnonymousClass3 implements d.b<RequestsResponse, List<Request>> {
        AnonymousClass3() {
        }

        @Override // aj.d.b
        public List<Request> extract(RequestsResponse requestsResponse) {
            Map agentMap = ZendeskRequestService.getAgentMap(requestsResponse.getLastCommentingAgents());
            ArrayList arrayList = new ArrayList();
            for (Request request : requestsResponse.getRequests()) {
                arrayList.add(ZendeskRequestService.updateLastCommentingAgents(request, agentMap));
            }
            return arrayList;
        }
    }

    /* renamed from: zendesk.support.ZendeskRequestService$4  reason: invalid class name */
    /* loaded from: classes5.dex */
    class AnonymousClass4 implements d.b<RequestResponse, Request> {
        AnonymousClass4() {
        }

        @Override // aj.d.b
        public Request extract(RequestResponse requestResponse) {
            return ZendeskRequestService.updateLastCommentingAgents(requestResponse.getRequest(), ZendeskRequestService.getAgentMap(requestResponse.getLastCommentingAgents()));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ZendeskRequestService(RequestService requestService) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", Locale.US);
        this.iso8601 = simpleDateFormat;
        this.requestsExtractor = new AnonymousClass3();
        this.requestExtractor = new AnonymousClass4();
        this.requestService = requestService;
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Map<Long, User> getAgentMap(List<User> list) {
        HashMap hashMap = new HashMap(list.size());
        for (User user : list) {
            hashMap.put(user.getId(), new User(user.getId(), user.getName(), user.getPhoto(), true, -1L, null, null));
        }
        return hashMap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Request updateLastCommentingAgents(Request request, Map<Long, User> map) {
        ArrayList arrayList = new ArrayList(request.getLastCommentingAgentsIds().size());
        for (Long l10 : request.getLastCommentingAgentsIds()) {
            arrayList.add(map.get(l10));
        }
        request.setLastCommentingAgents(arrayList);
        return request;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void addComment(String str, EndUserComment endUserComment, f<Request> fVar) {
        UpdateRequestWrapper updateRequestWrapper = new UpdateRequestWrapper();
        Request request = new Request();
        request.setComment(endUserComment);
        updateRequestWrapper.setRequest(request);
        this.requestService.addComment(str, updateRequestWrapper).f(new d(fVar, new AnonymousClass2()));
    }

    public void createRequest(String str, CreateRequest createRequest, f<Request> fVar) {
        this.requestService.createRequest(str, new CreateRequestWrapper(createRequest)).f(new d(fVar, new AnonymousClass1()));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void getAllRequests(String str, String str2, f<List<Request>> fVar) {
        this.requestService.getAllRequests(str, str2).f(new d(fVar, this.requestsExtractor));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void getComments(String str, f<CommentsResponse> fVar) {
        this.requestService.getComments(str).f(new d(fVar));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void getCommentsSince(String str, Date date, boolean z10, f<CommentsResponse> fVar) {
        String str2;
        String format = this.iso8601.format(date);
        if (z10) {
            str2 = ROLE_AGENT;
        } else {
            str2 = null;
        }
        this.requestService.getCommentsSince(str, format, str2).f(new d(fVar));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void getRequest(String str, String str2, f<Request> fVar) {
        this.requestService.getRequest(str, str2).f(new d(fVar, this.requestExtractor));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void getTicketFormsById(String str, f<RawTicketFormResponse> fVar) {
        this.requestService.getTicketFormsById(str, TICKET_FIELDS_INCLUDE).f(new d(fVar));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void getAllRequests(String str, String str2, String str3, f<List<Request>> fVar) {
        this.requestService.getManyRequests(str, str2, str3).f(new d(fVar, this.requestsExtractor));
    }
}
