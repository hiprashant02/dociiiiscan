package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.ParticipantCollectionPage;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class DeltaParticipants extends Entity {
    @a
    @c(alternate = {"SequenceNumber"}, value = "sequenceNumber")

    /* renamed from: d  reason: collision with root package name */
    public Long f32805d;
    @a
    @c(alternate = {"Participants"}, value = "participants")

    /* renamed from: e  reason: collision with root package name */
    public ParticipantCollectionPage f32806e;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("participants")) {
            this.f32806e = (ParticipantCollectionPage) g0Var.b(kVar.s("participants"), ParticipantCollectionPage.class);
        }
    }
}
