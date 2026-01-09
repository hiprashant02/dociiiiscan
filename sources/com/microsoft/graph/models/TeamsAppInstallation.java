package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class TeamsAppInstallation extends Entity {
    @a
    @c(alternate = {"ConsentedPermissionSet"}, value = "consentedPermissionSet")

    /* renamed from: d  reason: collision with root package name */
    public TeamsAppPermissionSet f37608d;
    @a
    @c(alternate = {"TeamsApp"}, value = "teamsApp")

    /* renamed from: e  reason: collision with root package name */
    public TeamsApp f37609e;
    @a
    @c(alternate = {"TeamsAppDefinition"}, value = "teamsAppDefinition")

    /* renamed from: f  reason: collision with root package name */
    public TeamsAppDefinition f37610f;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
