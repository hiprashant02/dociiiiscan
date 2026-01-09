package zendesk.support;

import dp.b;
import fp.a;
import fp.f;
import fp.i;
import fp.o;
import fp.p;
import fp.s;
import fp.t;
/* loaded from: classes5.dex */
interface RequestService {
    @p("/api/mobile/requests/{id}.json?include=last_comment")
    b<RequestResponse> addComment(@s("id") String str, @a UpdateRequestWrapper updateRequestWrapper);

    @o("/api/mobile/requests.json?include=last_comment")
    b<RequestResponse> createRequest(@i("Mobile-Sdk-Identity") String str, @a CreateRequestWrapper createRequestWrapper);

    @f("/api/mobile/requests.json?sort_by=updated_at&sort_order=desc")
    b<RequestsResponse> getAllRequests(@t("status") String str, @t("include") String str2);

    @f("/api/mobile/requests/{id}/comments.json?sort_order=desc")
    b<CommentsResponse> getComments(@s("id") String str);

    @f("/api/mobile/requests/{id}/comments.json?sort_order=desc")
    b<CommentsResponse> getCommentsSince(@s("id") String str, @t("since") String str2, @t("role") String str3);

    @f("/api/mobile/requests/show_many.json?sort_order=desc")
    b<RequestsResponse> getManyRequests(@t("tokens") String str, @t("status") String str2, @t("include") String str3);

    @f("/api/mobile/requests/{id}.json")
    b<RequestResponse> getRequest(@s("id") String str, @t("include") String str2);

    @f("/api/v2/ticket_forms/show_many.json?active=true")
    b<RawTicketFormResponse> getTicketFormsById(@t("ids") String str, @t("include") String str2);
}
