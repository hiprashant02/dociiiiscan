package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.AttendanceRecordCollectionPage;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class MeetingAttendanceReport extends Entity {
    @a
    @c(alternate = {"MeetingEndDateTime"}, value = "meetingEndDateTime")

    /* renamed from: d  reason: collision with root package name */
    public OffsetDateTime f34912d;
    @a
    @c(alternate = {"MeetingStartDateTime"}, value = "meetingStartDateTime")

    /* renamed from: e  reason: collision with root package name */
    public OffsetDateTime f34913e;
    @a
    @c(alternate = {"TotalParticipantCount"}, value = "totalParticipantCount")

    /* renamed from: f  reason: collision with root package name */
    public Integer f34914f;
    @a
    @c(alternate = {"AttendanceRecords"}, value = "attendanceRecords")

    /* renamed from: g  reason: collision with root package name */
    public AttendanceRecordCollectionPage f34915g;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("attendanceRecords")) {
            this.f34915g = (AttendanceRecordCollectionPage) g0Var.b(kVar.s("attendanceRecords"), AttendanceRecordCollectionPage.class);
        }
    }
}
