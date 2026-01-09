package com.microsoft.graph.models;

import com.google.gson.k;
import com.ironsource.b9;
import com.microsoft.graph.requests.AttachmentBaseCollectionPage;
import com.microsoft.graph.requests.AttachmentSessionCollectionPage;
import com.microsoft.graph.requests.ChecklistItemCollectionPage;
import com.microsoft.graph.requests.ExtensionCollectionPage;
import com.microsoft.graph.requests.LinkedResourceCollectionPage;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class TodoTask extends Entity {
    @a
    @c(alternate = {"Body"}, value = b9.h.E0)

    /* renamed from: d  reason: collision with root package name */
    public ItemBody f37837d;
    @a
    @c(alternate = {"BodyLastModifiedDateTime"}, value = "bodyLastModifiedDateTime")

    /* renamed from: e  reason: collision with root package name */
    public OffsetDateTime f37838e;
    @a
    @c(alternate = {"Categories"}, value = "categories")

    /* renamed from: f  reason: collision with root package name */
    public java.util.List<String> f37839f;
    @a
    @c(alternate = {"CompletedDateTime"}, value = "completedDateTime")

    /* renamed from: g  reason: collision with root package name */
    public DateTimeTimeZone f37840g;
    @a
    @c(alternate = {"CreatedDateTime"}, value = "createdDateTime")

    /* renamed from: h  reason: collision with root package name */
    public OffsetDateTime f37841h;
    @a
    @c(alternate = {"DueDateTime"}, value = "dueDateTime")

    /* renamed from: i  reason: collision with root package name */
    public DateTimeTimeZone f37842i;
    @a
    @c(alternate = {"HasAttachments"}, value = "hasAttachments")

    /* renamed from: j  reason: collision with root package name */
    public Boolean f37843j;
    @a
    @c(alternate = {"Importance"}, value = "importance")

    /* renamed from: k  reason: collision with root package name */
    public Importance f37844k;
    @a
    @c(alternate = {"IsReminderOn"}, value = "isReminderOn")

    /* renamed from: l  reason: collision with root package name */
    public Boolean f37845l;
    @a
    @c(alternate = {"LastModifiedDateTime"}, value = "lastModifiedDateTime")

    /* renamed from: m  reason: collision with root package name */
    public OffsetDateTime f37846m;
    @a
    @c(alternate = {"Recurrence"}, value = "recurrence")

    /* renamed from: n  reason: collision with root package name */
    public PatternedRecurrence f37847n;
    @a
    @c(alternate = {"ReminderDateTime"}, value = "reminderDateTime")

    /* renamed from: o  reason: collision with root package name */
    public DateTimeTimeZone f37848o;
    @a
    @c(alternate = {"StartDateTime"}, value = "startDateTime")

    /* renamed from: p  reason: collision with root package name */
    public DateTimeTimeZone f37849p;
    @a
    @c(alternate = {"Status"}, value = "status")

    /* renamed from: q  reason: collision with root package name */
    public TaskStatus f37850q;
    @a
    @c(alternate = {"Title"}, value = b9.h.D0)

    /* renamed from: r  reason: collision with root package name */
    public String f37851r;
    @a
    @c(alternate = {"Attachments"}, value = "attachments")

    /* renamed from: s  reason: collision with root package name */
    public AttachmentBaseCollectionPage f37852s;
    @a
    @c(alternate = {"AttachmentSessions"}, value = "attachmentSessions")

    /* renamed from: t  reason: collision with root package name */
    public AttachmentSessionCollectionPage f37853t;
    @a
    @c(alternate = {"ChecklistItems"}, value = "checklistItems")

    /* renamed from: u  reason: collision with root package name */
    public ChecklistItemCollectionPage f37854u;
    @a
    @c(alternate = {"Extensions"}, value = "extensions")

    /* renamed from: v  reason: collision with root package name */
    public ExtensionCollectionPage f37855v;
    @a
    @c(alternate = {"LinkedResources"}, value = "linkedResources")

    /* renamed from: w  reason: collision with root package name */
    public LinkedResourceCollectionPage f37856w;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("attachments")) {
            this.f37852s = (AttachmentBaseCollectionPage) g0Var.b(kVar.s("attachments"), AttachmentBaseCollectionPage.class);
        }
        if (kVar.v("attachmentSessions")) {
            this.f37853t = (AttachmentSessionCollectionPage) g0Var.b(kVar.s("attachmentSessions"), AttachmentSessionCollectionPage.class);
        }
        if (kVar.v("checklistItems")) {
            this.f37854u = (ChecklistItemCollectionPage) g0Var.b(kVar.s("checklistItems"), ChecklistItemCollectionPage.class);
        }
        if (kVar.v("extensions")) {
            this.f37855v = (ExtensionCollectionPage) g0Var.b(kVar.s("extensions"), ExtensionCollectionPage.class);
        }
        if (kVar.v("linkedResources")) {
            this.f37856w = (LinkedResourceCollectionPage) g0Var.b(kVar.s("linkedResources"), LinkedResourceCollectionPage.class);
        }
    }
}
