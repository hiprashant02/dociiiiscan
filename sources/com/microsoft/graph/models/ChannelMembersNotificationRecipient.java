package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ChannelMembersNotificationRecipient extends TeamworkNotificationRecipient {
    @a
    @c(alternate = {"ChannelId"}, value = "channelId")

    /* renamed from: c  reason: collision with root package name */
    public String f32152c;
    @a
    @c(alternate = {"TeamId"}, value = "teamId")

    /* renamed from: d  reason: collision with root package name */
    public String f32153d;

    @Override // com.microsoft.graph.models.TeamworkNotificationRecipient, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
