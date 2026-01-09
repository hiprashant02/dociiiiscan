package com.microsoft.graph.models;

import com.google.gson.k;
import com.ironsource.b9;
import com.microsoft.graph.requests.CalendarPermissionCollectionPage;
import com.microsoft.graph.requests.EventCollectionPage;
import com.microsoft.graph.requests.MultiValueLegacyExtendedPropertyCollectionPage;
import com.microsoft.graph.requests.SingleValueLegacyExtendedPropertyCollectionPage;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class Calendar extends Entity {
    @a
    @c(alternate = {"AllowedOnlineMeetingProviders"}, value = "allowedOnlineMeetingProviders")

    /* renamed from: d  reason: collision with root package name */
    public java.util.List<OnlineMeetingProviderType> f31979d;
    @a
    @c(alternate = {"CanEdit"}, value = "canEdit")

    /* renamed from: e  reason: collision with root package name */
    public Boolean f31980e;
    @a
    @c(alternate = {"CanShare"}, value = "canShare")

    /* renamed from: f  reason: collision with root package name */
    public Boolean f31981f;
    @a
    @c(alternate = {"CanViewPrivateItems"}, value = "canViewPrivateItems")

    /* renamed from: g  reason: collision with root package name */
    public Boolean f31982g;
    @a
    @c(alternate = {"ChangeKey"}, value = "changeKey")

    /* renamed from: h  reason: collision with root package name */
    public String f31983h;
    @a
    @c(alternate = {"Color"}, value = b9.h.S)

    /* renamed from: i  reason: collision with root package name */
    public CalendarColor f31984i;
    @a
    @c(alternate = {"DefaultOnlineMeetingProvider"}, value = "defaultOnlineMeetingProvider")

    /* renamed from: j  reason: collision with root package name */
    public OnlineMeetingProviderType f31985j;
    @a
    @c(alternate = {"HexColor"}, value = "hexColor")

    /* renamed from: k  reason: collision with root package name */
    public String f31986k;
    @a
    @c(alternate = {"IsDefaultCalendar"}, value = "isDefaultCalendar")

    /* renamed from: l  reason: collision with root package name */
    public Boolean f31987l;
    @a
    @c(alternate = {"IsRemovable"}, value = "isRemovable")

    /* renamed from: m  reason: collision with root package name */
    public Boolean f31988m;
    @a
    @c(alternate = {"IsTallyingResponses"}, value = "isTallyingResponses")

    /* renamed from: n  reason: collision with root package name */
    public Boolean f31989n;
    @a
    @c(alternate = {"Name"}, value = "name")

    /* renamed from: o  reason: collision with root package name */
    public String f31990o;
    @a
    @c(alternate = {"Owner"}, value = "owner")

    /* renamed from: p  reason: collision with root package name */
    public EmailAddress f31991p;
    @a
    @c(alternate = {"CalendarPermissions"}, value = "calendarPermissions")

    /* renamed from: q  reason: collision with root package name */
    public CalendarPermissionCollectionPage f31992q;
    @a
    @c(alternate = {"CalendarView"}, value = "calendarView")

    /* renamed from: r  reason: collision with root package name */
    public EventCollectionPage f31993r;
    @a
    @c(alternate = {"Events"}, value = "events")

    /* renamed from: s  reason: collision with root package name */
    public EventCollectionPage f31994s;
    @a
    @c(alternate = {"MultiValueExtendedProperties"}, value = "multiValueExtendedProperties")

    /* renamed from: t  reason: collision with root package name */
    public MultiValueLegacyExtendedPropertyCollectionPage f31995t;
    @a
    @c(alternate = {"SingleValueExtendedProperties"}, value = "singleValueExtendedProperties")

    /* renamed from: u  reason: collision with root package name */
    public SingleValueLegacyExtendedPropertyCollectionPage f31996u;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("calendarPermissions")) {
            this.f31992q = (CalendarPermissionCollectionPage) g0Var.b(kVar.s("calendarPermissions"), CalendarPermissionCollectionPage.class);
        }
        if (kVar.v("calendarView")) {
            this.f31993r = (EventCollectionPage) g0Var.b(kVar.s("calendarView"), EventCollectionPage.class);
        }
        if (kVar.v("events")) {
            this.f31994s = (EventCollectionPage) g0Var.b(kVar.s("events"), EventCollectionPage.class);
        }
        if (kVar.v("multiValueExtendedProperties")) {
            this.f31995t = (MultiValueLegacyExtendedPropertyCollectionPage) g0Var.b(kVar.s("multiValueExtendedProperties"), MultiValueLegacyExtendedPropertyCollectionPage.class);
        }
        if (kVar.v("singleValueExtendedProperties")) {
            this.f31996u = (SingleValueLegacyExtendedPropertyCollectionPage) g0Var.b(kVar.s("singleValueExtendedProperties"), SingleValueLegacyExtendedPropertyCollectionPage.class);
        }
    }
}
