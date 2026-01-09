package com.microsoft.graph.models;

import com.google.gson.k;
import com.ironsource.b9;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ChatMessageInfo extends Entity {
    @a
    @c(alternate = {"Body"}, value = b9.h.E0)

    /* renamed from: d  reason: collision with root package name */
    public ItemBody f32225d;
    @a
    @c(alternate = {"CreatedDateTime"}, value = "createdDateTime")

    /* renamed from: e  reason: collision with root package name */
    public OffsetDateTime f32226e;
    @a
    @c(alternate = {"EventDetail"}, value = "eventDetail")

    /* renamed from: f  reason: collision with root package name */
    public EventMessageDetail f32227f;
    @a
    @c(alternate = {"From"}, value = "from")

    /* renamed from: g  reason: collision with root package name */
    public ChatMessageFromIdentitySet f32228g;
    @a
    @c(alternate = {"IsDeleted"}, value = "isDeleted")

    /* renamed from: h  reason: collision with root package name */
    public Boolean f32229h;
    @a
    @c(alternate = {"MessageType"}, value = "messageType")

    /* renamed from: i  reason: collision with root package name */
    public ChatMessageType f32230i;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
