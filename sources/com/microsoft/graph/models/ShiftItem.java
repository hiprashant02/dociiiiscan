package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ShiftItem extends ScheduleEntity {
    @a
    @c(alternate = {"Activities"}, value = "activities")

    /* renamed from: f  reason: collision with root package name */
    public java.util.List<ShiftActivity> f37098f;
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: g  reason: collision with root package name */
    public String f37099g;
    @a
    @c(alternate = {"Notes"}, value = "notes")

    /* renamed from: h  reason: collision with root package name */
    public String f37100h;

    @Override // com.microsoft.graph.models.ScheduleEntity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
