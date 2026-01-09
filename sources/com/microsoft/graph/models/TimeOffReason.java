package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class TimeOffReason extends ChangeTrackedEntity {
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: g  reason: collision with root package name */
    public String f37815g;
    @a
    @c(alternate = {"IconType"}, value = "iconType")

    /* renamed from: h  reason: collision with root package name */
    public TimeOffReasonIconType f37816h;
    @a
    @c(alternate = {"IsActive"}, value = "isActive")

    /* renamed from: i  reason: collision with root package name */
    public Boolean f37817i;

    @Override // com.microsoft.graph.models.ChangeTrackedEntity, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
