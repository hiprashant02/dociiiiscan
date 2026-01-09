package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class MessagePinnedEventMessageDetail extends EventMessageDetail {
    @a
    @c(alternate = {"EventDateTime"}, value = "eventDateTime")

    /* renamed from: c  reason: collision with root package name */
    public OffsetDateTime f34981c;
    @a
    @c(alternate = {"Initiator"}, value = "initiator")

    /* renamed from: d  reason: collision with root package name */
    public IdentitySet f34982d;

    @Override // com.microsoft.graph.models.EventMessageDetail, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
