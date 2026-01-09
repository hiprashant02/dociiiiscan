package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class OpenShift extends ChangeTrackedEntity {
    @a
    @c(alternate = {"DraftOpenShift"}, value = "draftOpenShift")

    /* renamed from: g  reason: collision with root package name */
    public OpenShiftItem f35396g;
    @a
    @c(alternate = {"SchedulingGroupId"}, value = "schedulingGroupId")

    /* renamed from: h  reason: collision with root package name */
    public String f35397h;
    @a
    @c(alternate = {"SharedOpenShift"}, value = "sharedOpenShift")

    /* renamed from: i  reason: collision with root package name */
    public OpenShiftItem f35398i;

    @Override // com.microsoft.graph.models.ChangeTrackedEntity, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
