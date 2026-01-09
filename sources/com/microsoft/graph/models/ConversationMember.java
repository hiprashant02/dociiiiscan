package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ConversationMember extends Entity {
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: d  reason: collision with root package name */
    public String f32561d;
    @a
    @c(alternate = {"Roles"}, value = "roles")

    /* renamed from: e  reason: collision with root package name */
    public java.util.List<String> f32562e;
    @a
    @c(alternate = {"VisibleHistoryStartDateTime"}, value = "visibleHistoryStartDateTime")

    /* renamed from: f  reason: collision with root package name */
    public OffsetDateTime f32563f;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
