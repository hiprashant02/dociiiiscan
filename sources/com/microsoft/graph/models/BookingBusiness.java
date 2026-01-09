package com.microsoft.graph.models;

import com.box.androidsdk.content.models.BoxUser;
import com.google.gson.k;
import com.microsoft.graph.requests.BookingAppointmentCollectionPage;
import com.microsoft.graph.requests.BookingCustomQuestionCollectionPage;
import com.microsoft.graph.requests.BookingCustomerBaseCollectionPage;
import com.microsoft.graph.requests.BookingServiceCollectionPage;
import com.microsoft.graph.requests.BookingStaffMemberBaseCollectionPage;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class BookingBusiness extends Entity {
    @a
    @c(alternate = {"Address"}, value = "address")

    /* renamed from: d  reason: collision with root package name */
    public PhysicalAddress f31792d;
    @a
    @c(alternate = {"BusinessHours"}, value = "businessHours")

    /* renamed from: e  reason: collision with root package name */
    public java.util.List<BookingWorkHours> f31793e;
    @a
    @c(alternate = {"BusinessType"}, value = "businessType")

    /* renamed from: f  reason: collision with root package name */
    public String f31794f;
    @a
    @c(alternate = {"DefaultCurrencyIso"}, value = "defaultCurrencyIso")

    /* renamed from: g  reason: collision with root package name */
    public String f31795g;
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: h  reason: collision with root package name */
    public String f31796h;
    @a
    @c(alternate = {"Email"}, value = "email")

    /* renamed from: i  reason: collision with root package name */
    public String f31797i;
    @a
    @c(alternate = {"IsPublished"}, value = "isPublished")

    /* renamed from: j  reason: collision with root package name */
    public Boolean f31798j;
    @a
    @c(alternate = {"LanguageTag"}, value = "languageTag")

    /* renamed from: k  reason: collision with root package name */
    public String f31799k;
    @a
    @c(alternate = {"Phone"}, value = BoxUser.FIELD_PHONE)

    /* renamed from: l  reason: collision with root package name */
    public String f31800l;
    @a
    @c(alternate = {"PublicUrl"}, value = "publicUrl")

    /* renamed from: m  reason: collision with root package name */
    public String f31801m;
    @a
    @c(alternate = {"SchedulingPolicy"}, value = "schedulingPolicy")

    /* renamed from: n  reason: collision with root package name */
    public BookingSchedulingPolicy f31802n;
    @a
    @c(alternate = {"WebSiteUrl"}, value = "webSiteUrl")

    /* renamed from: o  reason: collision with root package name */
    public String f31803o;
    @a
    @c(alternate = {"Appointments"}, value = "appointments")

    /* renamed from: p  reason: collision with root package name */
    public BookingAppointmentCollectionPage f31804p;
    @a
    @c(alternate = {"CalendarView"}, value = "calendarView")

    /* renamed from: q  reason: collision with root package name */
    public BookingAppointmentCollectionPage f31805q;
    @a
    @c(alternate = {"Customers"}, value = "customers")

    /* renamed from: r  reason: collision with root package name */
    public BookingCustomerBaseCollectionPage f31806r;
    @a
    @c(alternate = {"CustomQuestions"}, value = "customQuestions")

    /* renamed from: s  reason: collision with root package name */
    public BookingCustomQuestionCollectionPage f31807s;
    @a
    @c(alternate = {"Services"}, value = "services")

    /* renamed from: t  reason: collision with root package name */
    public BookingServiceCollectionPage f31808t;
    @a
    @c(alternate = {"StaffMembers"}, value = "staffMembers")

    /* renamed from: u  reason: collision with root package name */
    public BookingStaffMemberBaseCollectionPage f31809u;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("appointments")) {
            this.f31804p = (BookingAppointmentCollectionPage) g0Var.b(kVar.s("appointments"), BookingAppointmentCollectionPage.class);
        }
        if (kVar.v("calendarView")) {
            this.f31805q = (BookingAppointmentCollectionPage) g0Var.b(kVar.s("calendarView"), BookingAppointmentCollectionPage.class);
        }
        if (kVar.v("customers")) {
            this.f31806r = (BookingCustomerBaseCollectionPage) g0Var.b(kVar.s("customers"), BookingCustomerBaseCollectionPage.class);
        }
        if (kVar.v("customQuestions")) {
            this.f31807s = (BookingCustomQuestionCollectionPage) g0Var.b(kVar.s("customQuestions"), BookingCustomQuestionCollectionPage.class);
        }
        if (kVar.v("services")) {
            this.f31808t = (BookingServiceCollectionPage) g0Var.b(kVar.s("services"), BookingServiceCollectionPage.class);
        }
        if (kVar.v("staffMembers")) {
            this.f31809u = (BookingStaffMemberBaseCollectionPage) g0Var.b(kVar.s("staffMembers"), BookingStaffMemberBaseCollectionPage.class);
        }
    }
}
