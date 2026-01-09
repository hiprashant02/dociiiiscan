package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class CallTranscriptEventMessageDetail extends EventMessageDetail {
    @a
    @c(alternate = {"CallId"}, value = "callId")

    /* renamed from: c  reason: collision with root package name */
    public String f32072c;
    @a
    @c(alternate = {"CallTranscriptICalUid"}, value = "callTranscriptICalUid")

    /* renamed from: d  reason: collision with root package name */
    public String f32073d;
    @a
    @c(alternate = {"MeetingOrganizer"}, value = "meetingOrganizer")

    /* renamed from: e  reason: collision with root package name */
    public IdentitySet f32074e;

    @Override // com.microsoft.graph.models.EventMessageDetail, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
