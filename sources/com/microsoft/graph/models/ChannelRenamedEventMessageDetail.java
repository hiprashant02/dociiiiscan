package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ChannelRenamedEventMessageDetail extends EventMessageDetail {
    @a
    @c(alternate = {"ChannelDisplayName"}, value = "channelDisplayName")

    /* renamed from: c  reason: collision with root package name */
    public String f32154c;
    @a
    @c(alternate = {"ChannelId"}, value = "channelId")

    /* renamed from: d  reason: collision with root package name */
    public String f32155d;
    @a
    @c(alternate = {"Initiator"}, value = "initiator")

    /* renamed from: e  reason: collision with root package name */
    public IdentitySet f32156e;

    @Override // com.microsoft.graph.models.EventMessageDetail, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
