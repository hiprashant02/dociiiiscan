package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class MeetingParticipants implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f34923a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f34924b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"Attendees"}, value = "attendees")

    /* renamed from: c  reason: collision with root package name */
    public java.util.List<MeetingParticipantInfo> f34925c;
    @a
    @c(alternate = {"Organizer"}, value = "organizer")

    /* renamed from: d  reason: collision with root package name */
    public MeetingParticipantInfo f34926d;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f34924b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
