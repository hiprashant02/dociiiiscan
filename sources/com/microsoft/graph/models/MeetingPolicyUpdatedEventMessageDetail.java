package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class MeetingPolicyUpdatedEventMessageDetail extends EventMessageDetail {
    @a
    @c(alternate = {"Initiator"}, value = "initiator")

    /* renamed from: c  reason: collision with root package name */
    public IdentitySet f34927c;
    @a
    @c(alternate = {"MeetingChatEnabled"}, value = "meetingChatEnabled")

    /* renamed from: d  reason: collision with root package name */
    public Boolean f34928d;
    @a
    @c(alternate = {"MeetingChatId"}, value = "meetingChatId")

    /* renamed from: e  reason: collision with root package name */
    public String f34929e;

    @Override // com.microsoft.graph.models.EventMessageDetail, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
