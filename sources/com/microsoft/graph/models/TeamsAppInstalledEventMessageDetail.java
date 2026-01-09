package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class TeamsAppInstalledEventMessageDetail extends EventMessageDetail {
    @a
    @c(alternate = {"Initiator"}, value = "initiator")

    /* renamed from: c  reason: collision with root package name */
    public IdentitySet f37611c;
    @a
    @c(alternate = {"TeamsAppDisplayName"}, value = "teamsAppDisplayName")

    /* renamed from: d  reason: collision with root package name */
    public String f37612d;
    @a
    @c(alternate = {"TeamsAppId"}, value = "teamsAppId")

    /* renamed from: e  reason: collision with root package name */
    public String f37613e;

    @Override // com.microsoft.graph.models.EventMessageDetail, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
