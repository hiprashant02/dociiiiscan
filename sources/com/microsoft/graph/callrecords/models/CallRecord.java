package com.microsoft.graph.callrecords.models;

import com.google.gson.k;
import com.microsoft.graph.callrecords.requests.SessionCollectionPage;
import com.microsoft.graph.models.Entity;
import com.microsoft.graph.models.IdentitySet;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import java.util.List;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class CallRecord extends Entity {
    @a
    @c(alternate = {"EndDateTime"}, value = "endDateTime")

    /* renamed from: d  reason: collision with root package name */
    public OffsetDateTime f30280d;
    @a
    @c(alternate = {"JoinWebUrl"}, value = "joinWebUrl")

    /* renamed from: e  reason: collision with root package name */
    public String f30281e;
    @a
    @c(alternate = {"LastModifiedDateTime"}, value = "lastModifiedDateTime")

    /* renamed from: f  reason: collision with root package name */
    public OffsetDateTime f30282f;
    @a
    @c(alternate = {"Modalities"}, value = "modalities")

    /* renamed from: g  reason: collision with root package name */
    public List<Modality> f30283g;
    @a
    @c(alternate = {"Organizer"}, value = "organizer")

    /* renamed from: h  reason: collision with root package name */
    public IdentitySet f30284h;
    @a
    @c(alternate = {"Participants"}, value = "participants")

    /* renamed from: i  reason: collision with root package name */
    public List<IdentitySet> f30285i;
    @a
    @c(alternate = {"StartDateTime"}, value = "startDateTime")

    /* renamed from: j  reason: collision with root package name */
    public OffsetDateTime f30286j;
    @a
    @c(alternate = {"Type"}, value = "type")

    /* renamed from: k  reason: collision with root package name */
    public CallType f30287k;
    @a
    @c(alternate = {"Version"}, value = "version")

    /* renamed from: l  reason: collision with root package name */
    public Long f30288l;
    @a
    @c(alternate = {"Sessions"}, value = "sessions")

    /* renamed from: m  reason: collision with root package name */
    public SessionCollectionPage f30289m;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("sessions")) {
            this.f30289m = (SessionCollectionPage) g0Var.b(kVar.s("sessions"), SessionCollectionPage.class);
        }
    }
}
