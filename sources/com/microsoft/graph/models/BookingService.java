package com.microsoft.graph.models;

import com.box.androidsdk.content.models.BoxItem;
import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import javax.xml.datatype.Duration;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class BookingService extends Entity {
    @a
    @c(alternate = {"AdditionalInformation"}, value = "additionalInformation")

    /* renamed from: d  reason: collision with root package name */
    public String f31853d;
    @a
    @c(alternate = {"CustomQuestions"}, value = "customQuestions")

    /* renamed from: e  reason: collision with root package name */
    public java.util.List<BookingQuestionAssignment> f31854e;
    @a
    @c(alternate = {"DefaultDuration"}, value = "defaultDuration")

    /* renamed from: f  reason: collision with root package name */
    public Duration f31855f;
    @a
    @c(alternate = {"DefaultLocation"}, value = "defaultLocation")

    /* renamed from: g  reason: collision with root package name */
    public Location f31856g;
    @a
    @c(alternate = {"DefaultPrice"}, value = "defaultPrice")

    /* renamed from: h  reason: collision with root package name */
    public Double f31857h;
    @a
    @c(alternate = {"DefaultPriceType"}, value = "defaultPriceType")

    /* renamed from: i  reason: collision with root package name */
    public BookingPriceType f31858i;
    @a
    @c(alternate = {"DefaultReminders"}, value = "defaultReminders")

    /* renamed from: j  reason: collision with root package name */
    public java.util.List<BookingReminder> f31859j;
    @a
    @c(alternate = {"Description"}, value = BoxItem.FIELD_DESCRIPTION)

    /* renamed from: k  reason: collision with root package name */
    public String f31860k;
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: l  reason: collision with root package name */
    public String f31861l;
    @a
    @c(alternate = {"IsAnonymousJoinEnabled"}, value = "isAnonymousJoinEnabled")

    /* renamed from: m  reason: collision with root package name */
    public Boolean f31862m;
    @a
    @c(alternate = {"IsHiddenFromCustomers"}, value = "isHiddenFromCustomers")

    /* renamed from: n  reason: collision with root package name */
    public Boolean f31863n;
    @a
    @c(alternate = {"IsLocationOnline"}, value = "isLocationOnline")

    /* renamed from: o  reason: collision with root package name */
    public Boolean f31864o;
    @a
    @c(alternate = {"LanguageTag"}, value = "languageTag")

    /* renamed from: p  reason: collision with root package name */
    public String f31865p;
    @a
    @c(alternate = {"MaximumAttendeesCount"}, value = "maximumAttendeesCount")

    /* renamed from: q  reason: collision with root package name */
    public Integer f31866q;
    @a
    @c(alternate = {"Notes"}, value = "notes")

    /* renamed from: r  reason: collision with root package name */
    public String f31867r;
    @a
    @c(alternate = {"PostBuffer"}, value = "postBuffer")

    /* renamed from: s  reason: collision with root package name */
    public Duration f31868s;
    @a
    @c(alternate = {"PreBuffer"}, value = "preBuffer")

    /* renamed from: t  reason: collision with root package name */
    public Duration f31869t;
    @a
    @c(alternate = {"SchedulingPolicy"}, value = "schedulingPolicy")

    /* renamed from: u  reason: collision with root package name */
    public BookingSchedulingPolicy f31870u;
    @a
    @c(alternate = {"SmsNotificationsEnabled"}, value = "smsNotificationsEnabled")

    /* renamed from: v  reason: collision with root package name */
    public Boolean f31871v;
    @a
    @c(alternate = {"StaffMemberIds"}, value = "staffMemberIds")

    /* renamed from: w  reason: collision with root package name */
    public java.util.List<String> f31872w;
    @a
    @c(alternate = {"WebUrl"}, value = "webUrl")

    /* renamed from: x  reason: collision with root package name */
    public String f31873x;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
