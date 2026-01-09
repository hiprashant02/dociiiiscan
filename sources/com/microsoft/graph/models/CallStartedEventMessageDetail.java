package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class CallStartedEventMessageDetail extends EventMessageDetail {
    @a
    @c(alternate = {"CallEventType"}, value = "callEventType")

    /* renamed from: c  reason: collision with root package name */
    public TeamworkCallEventType f32065c;
    @a
    @c(alternate = {"CallId"}, value = "callId")

    /* renamed from: d  reason: collision with root package name */
    public String f32066d;
    @a
    @c(alternate = {"Initiator"}, value = "initiator")

    /* renamed from: e  reason: collision with root package name */
    public IdentitySet f32067e;

    @Override // com.microsoft.graph.models.EventMessageDetail, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
