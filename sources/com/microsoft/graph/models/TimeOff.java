package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class TimeOff extends ChangeTrackedEntity {
    @a
    @c(alternate = {"DraftTimeOff"}, value = "draftTimeOff")

    /* renamed from: g  reason: collision with root package name */
    public TimeOffItem f37811g;
    @a
    @c(alternate = {"SharedTimeOff"}, value = "sharedTimeOff")

    /* renamed from: h  reason: collision with root package name */
    public TimeOffItem f37812h;
    @a
    @c(alternate = {"UserId"}, value = "userId")

    /* renamed from: i  reason: collision with root package name */
    public String f37813i;

    @Override // com.microsoft.graph.models.ChangeTrackedEntity, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
