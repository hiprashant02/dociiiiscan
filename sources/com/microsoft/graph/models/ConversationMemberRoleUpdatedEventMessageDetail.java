package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ConversationMemberRoleUpdatedEventMessageDetail extends EventMessageDetail {
    @a
    @c(alternate = {"ConversationMemberRoles"}, value = "conversationMemberRoles")

    /* renamed from: c  reason: collision with root package name */
    public java.util.List<String> f32564c;
    @a
    @c(alternate = {"ConversationMemberUser"}, value = "conversationMemberUser")

    /* renamed from: d  reason: collision with root package name */
    public TeamworkUserIdentity f32565d;
    @a
    @c(alternate = {"Initiator"}, value = "initiator")

    /* renamed from: e  reason: collision with root package name */
    public IdentitySet f32566e;

    @Override // com.microsoft.graph.models.EventMessageDetail, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
