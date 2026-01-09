package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class CalendarSharingMessageAction implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f32006a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f32007b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"Action"}, value = "action")

    /* renamed from: c  reason: collision with root package name */
    public CalendarSharingAction f32008c;
    @a
    @c(alternate = {"ActionType"}, value = "actionType")

    /* renamed from: d  reason: collision with root package name */
    public CalendarSharingActionType f32009d;
    @a
    @c(alternate = {"Importance"}, value = "importance")

    /* renamed from: e  reason: collision with root package name */
    public CalendarSharingActionImportance f32010e;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f32007b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
