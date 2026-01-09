package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class BroadcastMeetingSettings implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f31897a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f31898b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"AllowedAudience"}, value = "allowedAudience")

    /* renamed from: c  reason: collision with root package name */
    public BroadcastMeetingAudience f31899c;
    @a
    @c(alternate = {"Captions"}, value = "captions")

    /* renamed from: d  reason: collision with root package name */
    public BroadcastMeetingCaptionSettings f31900d;
    @a
    @c(alternate = {"IsAttendeeReportEnabled"}, value = "isAttendeeReportEnabled")

    /* renamed from: e  reason: collision with root package name */
    public Boolean f31901e;
    @a
    @c(alternate = {"IsQuestionAndAnswerEnabled"}, value = "isQuestionAndAnswerEnabled")

    /* renamed from: f  reason: collision with root package name */
    public Boolean f31902f;
    @a
    @c(alternate = {"IsRecordingEnabled"}, value = "isRecordingEnabled")

    /* renamed from: g  reason: collision with root package name */
    public Boolean f31903g;
    @a
    @c(alternate = {"IsVideoOnDemandEnabled"}, value = "isVideoOnDemandEnabled")

    /* renamed from: h  reason: collision with root package name */
    public Boolean f31904h;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f31898b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
