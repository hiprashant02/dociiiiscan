package com.microsoft.graph.models;

import com.google.gson.k;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.microsoft.graph.serializer.g0;
import javax.xml.datatype.Duration;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class BookingAppointment extends Entity {
    @a
    @c(alternate = {"StartDateTime"}, value = "startDateTime")
    public DateTimeTimeZone A;
    @a
    @c(alternate = {"AdditionalInformation"}, value = "additionalInformation")

    /* renamed from: d  reason: collision with root package name */
    public String f31769d;
    @a
    @c(alternate = {"AnonymousJoinWebUrl"}, value = "anonymousJoinWebUrl")

    /* renamed from: e  reason: collision with root package name */
    public String f31770e;
    @a
    @c(alternate = {"Customers"}, value = "customers")

    /* renamed from: f  reason: collision with root package name */
    public java.util.List<BookingCustomerInformationBase> f31771f;
    @a
    @c(alternate = {"CustomerTimeZone"}, value = "customerTimeZone")

    /* renamed from: g  reason: collision with root package name */
    public String f31772g;
    @a
    @c(alternate = {"Duration"}, value = IronSourceConstants.EVENTS_DURATION)

    /* renamed from: h  reason: collision with root package name */
    public Duration f31773h;
    @a
    @c(alternate = {"EndDateTime"}, value = "endDateTime")

    /* renamed from: i  reason: collision with root package name */
    public DateTimeTimeZone f31774i;
    @a
    @c(alternate = {"FilledAttendeesCount"}, value = "filledAttendeesCount")

    /* renamed from: j  reason: collision with root package name */
    public Integer f31775j;
    @a
    @c(alternate = {"IsLocationOnline"}, value = "isLocationOnline")

    /* renamed from: k  reason: collision with root package name */
    public Boolean f31776k;
    @a
    @c(alternate = {"JoinWebUrl"}, value = "joinWebUrl")

    /* renamed from: l  reason: collision with root package name */
    public String f31777l;
    @a
    @c(alternate = {"MaximumAttendeesCount"}, value = "maximumAttendeesCount")

    /* renamed from: m  reason: collision with root package name */
    public Integer f31778m;
    @a
    @c(alternate = {"OptOutOfCustomerEmail"}, value = "optOutOfCustomerEmail")

    /* renamed from: n  reason: collision with root package name */
    public Boolean f31779n;
    @a
    @c(alternate = {"PostBuffer"}, value = "postBuffer")

    /* renamed from: o  reason: collision with root package name */
    public Duration f31780o;
    @a
    @c(alternate = {"PreBuffer"}, value = "preBuffer")

    /* renamed from: p  reason: collision with root package name */
    public Duration f31781p;
    @a
    @c(alternate = {"Price"}, value = "price")

    /* renamed from: q  reason: collision with root package name */
    public Double f31782q;
    @a
    @c(alternate = {"PriceType"}, value = "priceType")

    /* renamed from: r  reason: collision with root package name */
    public BookingPriceType f31783r;
    @a
    @c(alternate = {"Reminders"}, value = "reminders")

    /* renamed from: s  reason: collision with root package name */
    public java.util.List<BookingReminder> f31784s;
    @a
    @c(alternate = {"SelfServiceAppointmentId"}, value = "selfServiceAppointmentId")

    /* renamed from: t  reason: collision with root package name */
    public String f31785t;
    @a
    @c(alternate = {"ServiceId"}, value = "serviceId")

    /* renamed from: u  reason: collision with root package name */
    public String f31786u;
    @a
    @c(alternate = {"ServiceLocation"}, value = "serviceLocation")

    /* renamed from: v  reason: collision with root package name */
    public Location f31787v;
    @a
    @c(alternate = {"ServiceName"}, value = "serviceName")

    /* renamed from: w  reason: collision with root package name */
    public String f31788w;
    @a
    @c(alternate = {"ServiceNotes"}, value = "serviceNotes")

    /* renamed from: x  reason: collision with root package name */
    public String f31789x;
    @a
    @c(alternate = {"SmsNotificationsEnabled"}, value = "smsNotificationsEnabled")

    /* renamed from: y  reason: collision with root package name */
    public Boolean f31790y;
    @a
    @c(alternate = {"StaffMemberIds"}, value = "staffMemberIds")

    /* renamed from: z  reason: collision with root package name */
    public java.util.List<String> f31791z;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
