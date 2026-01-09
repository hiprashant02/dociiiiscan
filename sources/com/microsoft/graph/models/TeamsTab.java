package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class TeamsTab extends Entity {
    @a
    @c(alternate = {"Configuration"}, value = "configuration")

    /* renamed from: d  reason: collision with root package name */
    public TeamsTabConfiguration f37637d;
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: e  reason: collision with root package name */
    public String f37638e;
    @a
    @c(alternate = {"WebUrl"}, value = "webUrl")

    /* renamed from: f  reason: collision with root package name */
    public String f37639f;
    @a
    @c(alternate = {"TeamsApp"}, value = "teamsApp")

    /* renamed from: g  reason: collision with root package name */
    public TeamsApp f37640g;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
