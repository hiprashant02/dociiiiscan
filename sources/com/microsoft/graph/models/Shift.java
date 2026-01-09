package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class Shift extends ChangeTrackedEntity {
    @a
    @c(alternate = {"DraftShift"}, value = "draftShift")

    /* renamed from: g  reason: collision with root package name */
    public ShiftItem f37081g;
    @a
    @c(alternate = {"SchedulingGroupId"}, value = "schedulingGroupId")

    /* renamed from: h  reason: collision with root package name */
    public String f37082h;
    @a
    @c(alternate = {"SharedShift"}, value = "sharedShift")

    /* renamed from: i  reason: collision with root package name */
    public ShiftItem f37083i;
    @a
    @c(alternate = {"UserId"}, value = "userId")

    /* renamed from: j  reason: collision with root package name */
    public String f37084j;

    @Override // com.microsoft.graph.models.ChangeTrackedEntity, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
