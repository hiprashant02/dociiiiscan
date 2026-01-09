package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ChannelDeletedEventMessageDetail extends EventMessageDetail {
    @a
    @c(alternate = {"ChannelDisplayName"}, value = "channelDisplayName")

    /* renamed from: c  reason: collision with root package name */
    public String f32142c;
    @a
    @c(alternate = {"ChannelId"}, value = "channelId")

    /* renamed from: d  reason: collision with root package name */
    public String f32143d;
    @a
    @c(alternate = {"Initiator"}, value = "initiator")

    /* renamed from: e  reason: collision with root package name */
    public IdentitySet f32144e;

    @Override // com.microsoft.graph.models.EventMessageDetail, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
