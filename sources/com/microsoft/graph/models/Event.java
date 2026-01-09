package com.microsoft.graph.models;

import com.google.gson.k;
import com.ironsource.b9;
import com.ironsource.mediationsdk.d;
import com.microsoft.graph.requests.AttachmentCollectionPage;
import com.microsoft.graph.requests.EventCollectionPage;
import com.microsoft.graph.requests.ExtensionCollectionPage;
import com.microsoft.graph.requests.MultiValueLegacyExtendedPropertyCollectionPage;
import com.microsoft.graph.requests.SingleValueLegacyExtendedPropertyCollectionPage;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class Event extends OutlookItem {
    @a
    @c(alternate = {"OnlineMeetingUrl"}, value = "onlineMeetingUrl")
    public String A;
    @a
    @c(alternate = {"Organizer"}, value = "organizer")
    public Recipient B;
    @a
    @c(alternate = {"OriginalEndTimeZone"}, value = "originalEndTimeZone")
    public String C;
    @a
    @c(alternate = {"OriginalStart"}, value = "originalStart")
    public OffsetDateTime D;
    @a
    @c(alternate = {"OriginalStartTimeZone"}, value = "originalStartTimeZone")
    public String E;
    @a
    @c(alternate = {"Recurrence"}, value = "recurrence")
    public PatternedRecurrence F;
    @a
    @c(alternate = {"ReminderMinutesBeforeStart"}, value = "reminderMinutesBeforeStart")
    public Integer G;
    @a
    @c(alternate = {"ResponseRequested"}, value = "responseRequested")
    public Boolean H;
    @a
    @c(alternate = {"ResponseStatus"}, value = "responseStatus")
    public ResponseStatus I;
    @a
    @c(alternate = {"Sensitivity"}, value = "sensitivity")
    public Sensitivity J;
    @a
    @c(alternate = {"SeriesMasterId"}, value = "seriesMasterId")
    public String K;
    @a
    @c(alternate = {"ShowAs"}, value = "showAs")
    public FreeBusyStatus L;
    @a
    @c(alternate = {"Start"}, value = "start")
    public DateTimeTimeZone M;
    @a
    @c(alternate = {"Subject"}, value = "subject")
    public String N;
    @a
    @c(alternate = {"TransactionId"}, value = "transactionId")
    public String O;
    @a
    @c(alternate = {"Type"}, value = "type")
    public EventType P;
    @a
    @c(alternate = {"WebLink"}, value = "webLink")
    public String Q;
    @a
    @c(alternate = {"Attachments"}, value = "attachments")
    public AttachmentCollectionPage R;
    @a
    @c(alternate = {"Calendar"}, value = "calendar")
    public Calendar S;
    @a
    @c(alternate = {"Extensions"}, value = "extensions")
    public ExtensionCollectionPage T;
    @a
    @c(alternate = {"Instances"}, value = d.f25433k)
    public EventCollectionPage U;
    @a
    @c(alternate = {"MultiValueExtendedProperties"}, value = "multiValueExtendedProperties")
    public MultiValueLegacyExtendedPropertyCollectionPage V;
    @a
    @c(alternate = {"SingleValueExtendedProperties"}, value = "singleValueExtendedProperties")
    public SingleValueLegacyExtendedPropertyCollectionPage W;
    @a
    @c(alternate = {"AllowNewTimeProposals"}, value = "allowNewTimeProposals")

    /* renamed from: h  reason: collision with root package name */
    public Boolean f33704h;
    @a
    @c(alternate = {"Attendees"}, value = "attendees")

    /* renamed from: i  reason: collision with root package name */
    public java.util.List<Attendee> f33705i;
    @a
    @c(alternate = {"Body"}, value = b9.h.E0)

    /* renamed from: j  reason: collision with root package name */
    public ItemBody f33706j;
    @a
    @c(alternate = {"BodyPreview"}, value = "bodyPreview")

    /* renamed from: k  reason: collision with root package name */
    public String f33707k;
    @a
    @c(alternate = {"End"}, value = "end")

    /* renamed from: l  reason: collision with root package name */
    public DateTimeTimeZone f33708l;
    @a
    @c(alternate = {"HasAttachments"}, value = "hasAttachments")

    /* renamed from: m  reason: collision with root package name */
    public Boolean f33709m;
    @a
    @c(alternate = {"HideAttendees"}, value = "hideAttendees")

    /* renamed from: n  reason: collision with root package name */
    public Boolean f33710n;
    @a
    @c(alternate = {"ICalUId"}, value = "iCalUId")

    /* renamed from: o  reason: collision with root package name */
    public String f33711o;
    @a
    @c(alternate = {"Importance"}, value = "importance")

    /* renamed from: p  reason: collision with root package name */
    public Importance f33712p;
    @a
    @c(alternate = {"IsAllDay"}, value = "isAllDay")

    /* renamed from: q  reason: collision with root package name */
    public Boolean f33713q;
    @a
    @c(alternate = {"IsCancelled"}, value = "isCancelled")

    /* renamed from: r  reason: collision with root package name */
    public Boolean f33714r;
    @a
    @c(alternate = {"IsDraft"}, value = "isDraft")

    /* renamed from: s  reason: collision with root package name */
    public Boolean f33715s;
    @a
    @c(alternate = {"IsOnlineMeeting"}, value = "isOnlineMeeting")

    /* renamed from: t  reason: collision with root package name */
    public Boolean f33716t;
    @a
    @c(alternate = {"IsOrganizer"}, value = "isOrganizer")

    /* renamed from: u  reason: collision with root package name */
    public Boolean f33717u;
    @a
    @c(alternate = {"IsReminderOn"}, value = "isReminderOn")

    /* renamed from: v  reason: collision with root package name */
    public Boolean f33718v;
    @a
    @c(alternate = {"Location"}, value = "location")

    /* renamed from: w  reason: collision with root package name */
    public Location f33719w;
    @a
    @c(alternate = {"Locations"}, value = "locations")

    /* renamed from: x  reason: collision with root package name */
    public java.util.List<Location> f33720x;
    @a
    @c(alternate = {"OnlineMeeting"}, value = "onlineMeeting")

    /* renamed from: y  reason: collision with root package name */
    public OnlineMeetingInfo f33721y;
    @a
    @c(alternate = {"OnlineMeetingProvider"}, value = "onlineMeetingProvider")

    /* renamed from: z  reason: collision with root package name */
    public OnlineMeetingProviderType f33722z;

    @Override // com.microsoft.graph.models.OutlookItem, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("attachments")) {
            this.R = (AttachmentCollectionPage) g0Var.b(kVar.s("attachments"), AttachmentCollectionPage.class);
        }
        if (kVar.v("extensions")) {
            this.T = (ExtensionCollectionPage) g0Var.b(kVar.s("extensions"), ExtensionCollectionPage.class);
        }
        if (kVar.v(d.f25433k)) {
            this.U = (EventCollectionPage) g0Var.b(kVar.s(d.f25433k), EventCollectionPage.class);
        }
        if (kVar.v("multiValueExtendedProperties")) {
            this.V = (MultiValueLegacyExtendedPropertyCollectionPage) g0Var.b(kVar.s("multiValueExtendedProperties"), MultiValueLegacyExtendedPropertyCollectionPage.class);
        }
        if (kVar.v("singleValueExtendedProperties")) {
            this.W = (SingleValueLegacyExtendedPropertyCollectionPage) g0Var.b(kVar.s("singleValueExtendedProperties"), SingleValueLegacyExtendedPropertyCollectionPage.class);
        }
    }
}
