package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class TeamCreatedEventMessageDetail extends EventMessageDetail {
    @a
    @c(alternate = {"Initiator"}, value = "initiator")

    /* renamed from: c  reason: collision with root package name */
    public IdentitySet f37541c;
    @a
    @c(alternate = {"TeamDescription"}, value = "teamDescription")

    /* renamed from: d  reason: collision with root package name */
    public String f37542d;
    @a
    @c(alternate = {"TeamDisplayName"}, value = "teamDisplayName")

    /* renamed from: e  reason: collision with root package name */
    public String f37543e;
    @a
    @c(alternate = {"TeamId"}, value = "teamId")

    /* renamed from: f  reason: collision with root package name */
    public String f37544f;

    @Override // com.microsoft.graph.models.EventMessageDetail, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
