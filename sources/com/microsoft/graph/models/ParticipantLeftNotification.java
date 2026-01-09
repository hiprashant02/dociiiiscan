package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ParticipantLeftNotification extends Entity {
    @a
    @c(alternate = {"ParticipantId"}, value = "participantId")

    /* renamed from: d  reason: collision with root package name */
    public String f35542d;
    @a
    @c(alternate = {"Call"}, value = "call")

    /* renamed from: e  reason: collision with root package name */
    public Call f35543e;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
