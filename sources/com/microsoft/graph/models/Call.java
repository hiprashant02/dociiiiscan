package com.microsoft.graph.models;

import com.box.androidsdk.content.models.BoxEvent;
import com.box.androidsdk.content.models.BoxOrder;
import com.google.gson.k;
import com.microsoft.graph.requests.AudioRoutingGroupCollectionPage;
import com.microsoft.graph.requests.CommsOperationCollectionPage;
import com.microsoft.graph.requests.ContentSharingSessionCollectionPage;
import com.microsoft.graph.requests.ParticipantCollectionPage;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class Call extends Entity {
    @a
    @c(alternate = {"Participants"}, value = "participants")
    public ParticipantCollectionPage A;
    @a
    @c(alternate = {"CallbackUri"}, value = "callbackUri")

    /* renamed from: d  reason: collision with root package name */
    public String f32011d;
    @a
    @c(alternate = {"CallChainId"}, value = "callChainId")

    /* renamed from: e  reason: collision with root package name */
    public String f32012e;
    @a
    @c(alternate = {"CallOptions"}, value = "callOptions")

    /* renamed from: f  reason: collision with root package name */
    public CallOptions f32013f;
    @a
    @c(alternate = {"CallRoutes"}, value = "callRoutes")

    /* renamed from: g  reason: collision with root package name */
    public java.util.List<CallRoute> f32014g;
    @a
    @c(alternate = {"ChatInfo"}, value = "chatInfo")

    /* renamed from: h  reason: collision with root package name */
    public ChatInfo f32015h;
    @a
    @c(alternate = {"Direction"}, value = BoxOrder.FIELD_DIRECTION)

    /* renamed from: i  reason: collision with root package name */
    public CallDirection f32016i;
    @a
    @c(alternate = {"IncomingContext"}, value = "incomingContext")

    /* renamed from: j  reason: collision with root package name */
    public IncomingContext f32017j;
    @a
    @c(alternate = {"MediaConfig"}, value = "mediaConfig")

    /* renamed from: k  reason: collision with root package name */
    public MediaConfig f32018k;
    @a
    @c(alternate = {"MediaState"}, value = "mediaState")

    /* renamed from: l  reason: collision with root package name */
    public CallMediaState f32019l;
    @a
    @c(alternate = {"MeetingInfo"}, value = "meetingInfo")

    /* renamed from: m  reason: collision with root package name */
    public MeetingInfo f32020m;
    @a
    @c(alternate = {"MyParticipantId"}, value = "myParticipantId")

    /* renamed from: n  reason: collision with root package name */
    public String f32021n;
    @a
    @c(alternate = {"RequestedModalities"}, value = "requestedModalities")

    /* renamed from: o  reason: collision with root package name */
    public java.util.List<Modality> f32022o;
    @a
    @c(alternate = {"ResultInfo"}, value = "resultInfo")

    /* renamed from: p  reason: collision with root package name */
    public ResultInfo f32023p;
    @a
    @c(alternate = {"Source"}, value = BoxEvent.FIELD_SOURCE)

    /* renamed from: q  reason: collision with root package name */
    public ParticipantInfo f32024q;
    @a
    @c(alternate = {"State"}, value = "state")

    /* renamed from: r  reason: collision with root package name */
    public CallState f32025r;
    @a
    @c(alternate = {"Subject"}, value = "subject")

    /* renamed from: s  reason: collision with root package name */
    public String f32026s;
    @a
    @c(alternate = {"Targets"}, value = "targets")

    /* renamed from: t  reason: collision with root package name */
    public java.util.List<InvitationParticipantInfo> f32027t;
    @a
    @c(alternate = {"TenantId"}, value = "tenantId")

    /* renamed from: u  reason: collision with root package name */
    public String f32028u;
    @a
    @c(alternate = {"ToneInfo"}, value = "toneInfo")

    /* renamed from: v  reason: collision with root package name */
    public ToneInfo f32029v;
    @a
    @c(alternate = {"Transcription"}, value = "transcription")

    /* renamed from: w  reason: collision with root package name */
    public CallTranscriptionInfo f32030w;
    @a
    @c(alternate = {"AudioRoutingGroups"}, value = "audioRoutingGroups")

    /* renamed from: x  reason: collision with root package name */
    public AudioRoutingGroupCollectionPage f32031x;
    @a
    @c(alternate = {"ContentSharingSessions"}, value = "contentSharingSessions")

    /* renamed from: y  reason: collision with root package name */
    public ContentSharingSessionCollectionPage f32032y;
    @a
    @c(alternate = {"Operations"}, value = "operations")

    /* renamed from: z  reason: collision with root package name */
    public CommsOperationCollectionPage f32033z;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("audioRoutingGroups")) {
            this.f32031x = (AudioRoutingGroupCollectionPage) g0Var.b(kVar.s("audioRoutingGroups"), AudioRoutingGroupCollectionPage.class);
        }
        if (kVar.v("contentSharingSessions")) {
            this.f32032y = (ContentSharingSessionCollectionPage) g0Var.b(kVar.s("contentSharingSessions"), ContentSharingSessionCollectionPage.class);
        }
        if (kVar.v("operations")) {
            this.f32033z = (CommsOperationCollectionPage) g0Var.b(kVar.s("operations"), CommsOperationCollectionPage.class);
        }
        if (kVar.v("participants")) {
            this.A = (ParticipantCollectionPage) g0Var.b(kVar.s("participants"), ParticipantCollectionPage.class);
        }
    }
}
