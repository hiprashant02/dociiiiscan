package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class MeetingTimeSuggestion implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f34930a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f34931b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"AttendeeAvailability"}, value = "attendeeAvailability")

    /* renamed from: c  reason: collision with root package name */
    public java.util.List<AttendeeAvailability> f34932c;
    @a
    @c(alternate = {"Confidence"}, value = "confidence")

    /* renamed from: d  reason: collision with root package name */
    public Double f34933d;
    @a
    @c(alternate = {"Locations"}, value = "locations")

    /* renamed from: e  reason: collision with root package name */
    public java.util.List<Location> f34934e;
    @a
    @c(alternate = {"MeetingTimeSlot"}, value = "meetingTimeSlot")

    /* renamed from: f  reason: collision with root package name */
    public TimeSlot f34935f;
    @a
    @c(alternate = {"Order"}, value = "order")

    /* renamed from: g  reason: collision with root package name */
    public Integer f34936g;
    @a
    @c(alternate = {"OrganizerAvailability"}, value = "organizerAvailability")

    /* renamed from: h  reason: collision with root package name */
    public FreeBusyStatus f34937h;
    @a
    @c(alternate = {"SuggestionReason"}, value = "suggestionReason")

    /* renamed from: i  reason: collision with root package name */
    public String f34938i;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f34931b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
