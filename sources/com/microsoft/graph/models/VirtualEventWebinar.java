package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.VirtualEventRegistrationCollectionPage;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class VirtualEventWebinar extends VirtualEvent {
    @a
    @c(alternate = {"Audience"}, value = "audience")

    /* renamed from: k  reason: collision with root package name */
    public MeetingAudience f38568k;
    @a
    @c(alternate = {"CoOrganizers"}, value = "coOrganizers")

    /* renamed from: l  reason: collision with root package name */
    public java.util.List<CommunicationsUserIdentity> f38569l;
    @a
    @c(alternate = {"Registrations"}, value = "registrations")

    /* renamed from: m  reason: collision with root package name */
    public VirtualEventRegistrationCollectionPage f38570m;

    @Override // com.microsoft.graph.models.VirtualEvent, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("registrations")) {
            this.f38570m = (VirtualEventRegistrationCollectionPage) g0Var.b(kVar.s("registrations"), VirtualEventRegistrationCollectionPage.class);
        }
    }
}
