package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class CallRecording extends Entity {
    @a
    @c(alternate = {"CreatedDateTime"}, value = "createdDateTime")

    /* renamed from: d  reason: collision with root package name */
    public OffsetDateTime f32049d;
    @a
    @c(alternate = {"MeetingId"}, value = "meetingId")

    /* renamed from: e  reason: collision with root package name */
    public String f32050e;
    @a
    @c(alternate = {"MeetingOrganizer"}, value = "meetingOrganizer")

    /* renamed from: f  reason: collision with root package name */
    public IdentitySet f32051f;
    @a
    @c(alternate = {"RecordingContentUrl"}, value = "recordingContentUrl")

    /* renamed from: g  reason: collision with root package name */
    public String f32052g;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
