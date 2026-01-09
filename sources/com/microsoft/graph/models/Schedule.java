package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.OfferShiftRequestCollectionPage;
import com.microsoft.graph.requests.OpenShiftChangeRequestCollectionPage;
import com.microsoft.graph.requests.OpenShiftCollectionPage;
import com.microsoft.graph.requests.SchedulingGroupCollectionPage;
import com.microsoft.graph.requests.ShiftCollectionPage;
import com.microsoft.graph.requests.SwapShiftsChangeRequestCollectionPage;
import com.microsoft.graph.requests.TimeOffCollectionPage;
import com.microsoft.graph.requests.TimeOffReasonCollectionPage;
import com.microsoft.graph.requests.TimeOffRequestCollectionPage;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class Schedule extends Entity {
    @a
    @c(alternate = {"Enabled"}, value = "enabled")

    /* renamed from: d  reason: collision with root package name */
    public Boolean f36628d;
    @a
    @c(alternate = {"OfferShiftRequestsEnabled"}, value = "offerShiftRequestsEnabled")

    /* renamed from: e  reason: collision with root package name */
    public Boolean f36629e;
    @a
    @c(alternate = {"OpenShiftsEnabled"}, value = "openShiftsEnabled")

    /* renamed from: f  reason: collision with root package name */
    public Boolean f36630f;
    @a
    @c(alternate = {"ProvisionStatus"}, value = "provisionStatus")

    /* renamed from: g  reason: collision with root package name */
    public OperationStatus f36631g;
    @a
    @c(alternate = {"ProvisionStatusCode"}, value = "provisionStatusCode")

    /* renamed from: h  reason: collision with root package name */
    public String f36632h;
    @a
    @c(alternate = {"SwapShiftsRequestsEnabled"}, value = "swapShiftsRequestsEnabled")

    /* renamed from: i  reason: collision with root package name */
    public Boolean f36633i;
    @a
    @c(alternate = {"TimeClockEnabled"}, value = "timeClockEnabled")

    /* renamed from: j  reason: collision with root package name */
    public Boolean f36634j;
    @a
    @c(alternate = {"TimeOffRequestsEnabled"}, value = "timeOffRequestsEnabled")

    /* renamed from: k  reason: collision with root package name */
    public Boolean f36635k;
    @a
    @c(alternate = {"TimeZone"}, value = "timeZone")

    /* renamed from: l  reason: collision with root package name */
    public String f36636l;
    @a
    @c(alternate = {"WorkforceIntegrationIds"}, value = "workforceIntegrationIds")

    /* renamed from: m  reason: collision with root package name */
    public java.util.List<String> f36637m;
    @a
    @c(alternate = {"OfferShiftRequests"}, value = "offerShiftRequests")

    /* renamed from: n  reason: collision with root package name */
    public OfferShiftRequestCollectionPage f36638n;
    @a
    @c(alternate = {"OpenShiftChangeRequests"}, value = "openShiftChangeRequests")

    /* renamed from: o  reason: collision with root package name */
    public OpenShiftChangeRequestCollectionPage f36639o;
    @a
    @c(alternate = {"OpenShifts"}, value = "openShifts")

    /* renamed from: p  reason: collision with root package name */
    public OpenShiftCollectionPage f36640p;
    @a
    @c(alternate = {"SchedulingGroups"}, value = "schedulingGroups")

    /* renamed from: q  reason: collision with root package name */
    public SchedulingGroupCollectionPage f36641q;
    @a
    @c(alternate = {"Shifts"}, value = "shifts")

    /* renamed from: r  reason: collision with root package name */
    public ShiftCollectionPage f36642r;
    @a
    @c(alternate = {"SwapShiftsChangeRequests"}, value = "swapShiftsChangeRequests")

    /* renamed from: s  reason: collision with root package name */
    public SwapShiftsChangeRequestCollectionPage f36643s;
    @a
    @c(alternate = {"TimeOffReasons"}, value = "timeOffReasons")

    /* renamed from: t  reason: collision with root package name */
    public TimeOffReasonCollectionPage f36644t;
    @a
    @c(alternate = {"TimeOffRequests"}, value = "timeOffRequests")

    /* renamed from: u  reason: collision with root package name */
    public TimeOffRequestCollectionPage f36645u;
    @a
    @c(alternate = {"TimesOff"}, value = "timesOff")

    /* renamed from: v  reason: collision with root package name */
    public TimeOffCollectionPage f36646v;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("offerShiftRequests")) {
            this.f36638n = (OfferShiftRequestCollectionPage) g0Var.b(kVar.s("offerShiftRequests"), OfferShiftRequestCollectionPage.class);
        }
        if (kVar.v("openShiftChangeRequests")) {
            this.f36639o = (OpenShiftChangeRequestCollectionPage) g0Var.b(kVar.s("openShiftChangeRequests"), OpenShiftChangeRequestCollectionPage.class);
        }
        if (kVar.v("openShifts")) {
            this.f36640p = (OpenShiftCollectionPage) g0Var.b(kVar.s("openShifts"), OpenShiftCollectionPage.class);
        }
        if (kVar.v("schedulingGroups")) {
            this.f36641q = (SchedulingGroupCollectionPage) g0Var.b(kVar.s("schedulingGroups"), SchedulingGroupCollectionPage.class);
        }
        if (kVar.v("shifts")) {
            this.f36642r = (ShiftCollectionPage) g0Var.b(kVar.s("shifts"), ShiftCollectionPage.class);
        }
        if (kVar.v("swapShiftsChangeRequests")) {
            this.f36643s = (SwapShiftsChangeRequestCollectionPage) g0Var.b(kVar.s("swapShiftsChangeRequests"), SwapShiftsChangeRequestCollectionPage.class);
        }
        if (kVar.v("timeOffReasons")) {
            this.f36644t = (TimeOffReasonCollectionPage) g0Var.b(kVar.s("timeOffReasons"), TimeOffReasonCollectionPage.class);
        }
        if (kVar.v("timeOffRequests")) {
            this.f36645u = (TimeOffRequestCollectionPage) g0Var.b(kVar.s("timeOffRequests"), TimeOffRequestCollectionPage.class);
        }
        if (kVar.v("timesOff")) {
            this.f36646v = (TimeOffCollectionPage) g0Var.b(kVar.s("timesOff"), TimeOffCollectionPage.class);
        }
    }
}
