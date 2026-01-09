package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class CallTranscript extends Entity {
    @a
    @c(alternate = {"CreatedDateTime"}, value = "createdDateTime")

    /* renamed from: d  reason: collision with root package name */
    public OffsetDateTime f32068d;
    @a
    @c(alternate = {"MeetingId"}, value = "meetingId")

    /* renamed from: e  reason: collision with root package name */
    public String f32069e;
    @a
    @c(alternate = {"MeetingOrganizer"}, value = "meetingOrganizer")

    /* renamed from: f  reason: collision with root package name */
    public IdentitySet f32070f;
    @a
    @c(alternate = {"TranscriptContentUrl"}, value = "transcriptContentUrl")

    /* renamed from: g  reason: collision with root package name */
    public String f32071g;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
