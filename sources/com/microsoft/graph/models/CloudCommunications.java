package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.callrecords.requests.CallRecordCollectionPage;
import com.microsoft.graph.requests.CallCollectionPage;
import com.microsoft.graph.requests.OnlineMeetingCollectionPage;
import com.microsoft.graph.requests.PresenceCollectionPage;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class CloudCommunications implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f32277a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f32278b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"CallRecords"}, value = "callRecords")

    /* renamed from: c  reason: collision with root package name */
    public CallRecordCollectionPage f32279c;
    @a
    @c(alternate = {"Calls"}, value = "calls")

    /* renamed from: d  reason: collision with root package name */
    public CallCollectionPage f32280d;
    @a
    @c(alternate = {"OnlineMeetings"}, value = "onlineMeetings")

    /* renamed from: e  reason: collision with root package name */
    public OnlineMeetingCollectionPage f32281e;
    @a
    @c(alternate = {"Presences"}, value = "presences")

    /* renamed from: f  reason: collision with root package name */
    public PresenceCollectionPage f32282f;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f32278b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("callRecords")) {
            this.f32279c = (CallRecordCollectionPage) g0Var.b(kVar.s("callRecords"), CallRecordCollectionPage.class);
        }
        if (kVar.v("calls")) {
            this.f32280d = (CallCollectionPage) g0Var.b(kVar.s("calls"), CallCollectionPage.class);
        }
        if (kVar.v("onlineMeetings")) {
            this.f32281e = (OnlineMeetingCollectionPage) g0Var.b(kVar.s("onlineMeetings"), OnlineMeetingCollectionPage.class);
        }
        if (kVar.v("presences")) {
            this.f32282f = (PresenceCollectionPage) g0Var.b(kVar.s("presences"), PresenceCollectionPage.class);
        }
    }
}
