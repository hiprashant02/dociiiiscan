package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import javax.xml.datatype.Duration;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class CallEndedEventMessageDetail extends EventMessageDetail {
    @a
    @c(alternate = {"CallDuration"}, value = "callDuration")

    /* renamed from: c  reason: collision with root package name */
    public Duration f32034c;
    @a
    @c(alternate = {"CallEventType"}, value = "callEventType")

    /* renamed from: d  reason: collision with root package name */
    public TeamworkCallEventType f32035d;
    @a
    @c(alternate = {"CallId"}, value = "callId")

    /* renamed from: e  reason: collision with root package name */
    public String f32036e;
    @a
    @c(alternate = {"CallParticipants"}, value = "callParticipants")

    /* renamed from: f  reason: collision with root package name */
    public java.util.List<CallParticipantInfo> f32037f;
    @a
    @c(alternate = {"Initiator"}, value = "initiator")

    /* renamed from: g  reason: collision with root package name */
    public IdentitySet f32038g;

    @Override // com.microsoft.graph.models.EventMessageDetail, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
