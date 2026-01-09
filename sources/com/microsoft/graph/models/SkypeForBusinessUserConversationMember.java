package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class SkypeForBusinessUserConversationMember extends ConversationMember {
    @a
    @c(alternate = {"TenantId"}, value = "tenantId")

    /* renamed from: g  reason: collision with root package name */
    public String f37232g;
    @a
    @c(alternate = {"UserId"}, value = "userId")

    /* renamed from: h  reason: collision with root package name */
    public String f37233h;

    @Override // com.microsoft.graph.models.ConversationMember, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
