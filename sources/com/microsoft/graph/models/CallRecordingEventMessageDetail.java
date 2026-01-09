package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import javax.xml.datatype.Duration;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class CallRecordingEventMessageDetail extends EventMessageDetail {
    @a
    @c(alternate = {"CallId"}, value = "callId")

    /* renamed from: c  reason: collision with root package name */
    public String f32053c;
    @a
    @c(alternate = {"CallRecordingDisplayName"}, value = "callRecordingDisplayName")

    /* renamed from: d  reason: collision with root package name */
    public String f32054d;
    @a
    @c(alternate = {"CallRecordingDuration"}, value = "callRecordingDuration")

    /* renamed from: e  reason: collision with root package name */
    public Duration f32055e;
    @a
    @c(alternate = {"CallRecordingStatus"}, value = "callRecordingStatus")

    /* renamed from: f  reason: collision with root package name */
    public CallRecordingStatus f32056f;
    @a
    @c(alternate = {"CallRecordingUrl"}, value = "callRecordingUrl")

    /* renamed from: g  reason: collision with root package name */
    public String f32057g;
    @a
    @c(alternate = {"Initiator"}, value = "initiator")

    /* renamed from: h  reason: collision with root package name */
    public IdentitySet f32058h;
    @a
    @c(alternate = {"MeetingOrganizer"}, value = "meetingOrganizer")

    /* renamed from: i  reason: collision with root package name */
    public IdentitySet f32059i;

    @Override // com.microsoft.graph.models.EventMessageDetail, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
