package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class BookingStaffMember extends BookingStaffMemberBase {
    @a
    @c(alternate = {"AvailabilityIsAffectedByPersonalCalendar"}, value = "availabilityIsAffectedByPersonalCalendar")

    /* renamed from: d  reason: collision with root package name */
    public Boolean f31874d;
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: e  reason: collision with root package name */
    public String f31875e;
    @a
    @c(alternate = {"EmailAddress"}, value = "emailAddress")

    /* renamed from: f  reason: collision with root package name */
    public String f31876f;
    @a
    @c(alternate = {"IsEmailNotificationEnabled"}, value = "isEmailNotificationEnabled")

    /* renamed from: g  reason: collision with root package name */
    public Boolean f31877g;
    @a
    @c(alternate = {"Role"}, value = "role")

    /* renamed from: h  reason: collision with root package name */
    public BookingStaffRole f31878h;
    @a
    @c(alternate = {"TimeZone"}, value = "timeZone")

    /* renamed from: i  reason: collision with root package name */
    public String f31879i;
    @a
    @c(alternate = {"UseBusinessHours"}, value = "useBusinessHours")

    /* renamed from: j  reason: collision with root package name */
    public Boolean f31880j;
    @a
    @c(alternate = {"WorkingHours"}, value = "workingHours")

    /* renamed from: k  reason: collision with root package name */
    public java.util.List<BookingWorkHours> f31881k;

    @Override // com.microsoft.graph.models.BookingStaffMemberBase, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
