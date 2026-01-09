package com.microsoft.graph.models;

import com.box.androidsdk.content.models.BoxUser;
import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class AadUserConversationMember extends ConversationMember {
    @a
    @c(alternate = {"Email"}, value = "email")

    /* renamed from: g  reason: collision with root package name */
    public String f30718g;
    @a
    @c(alternate = {"TenantId"}, value = "tenantId")

    /* renamed from: h  reason: collision with root package name */
    public String f30719h;
    @a
    @c(alternate = {"UserId"}, value = "userId")

    /* renamed from: i  reason: collision with root package name */
    public String f30720i;
    @a
    @c(alternate = {"User"}, value = BoxUser.TYPE)

    /* renamed from: j  reason: collision with root package name */
    public User f30721j;

    @Override // com.microsoft.graph.models.ConversationMember, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
