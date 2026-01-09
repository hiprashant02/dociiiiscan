package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class Reminder implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f36353a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f36354b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"ChangeKey"}, value = "changeKey")

    /* renamed from: c  reason: collision with root package name */
    public String f36355c;
    @a
    @c(alternate = {"EventEndTime"}, value = "eventEndTime")

    /* renamed from: d  reason: collision with root package name */
    public DateTimeTimeZone f36356d;
    @a
    @c(alternate = {"EventId"}, value = "eventId")

    /* renamed from: e  reason: collision with root package name */
    public String f36357e;
    @a
    @c(alternate = {"EventLocation"}, value = "eventLocation")

    /* renamed from: f  reason: collision with root package name */
    public Location f36358f;
    @a
    @c(alternate = {"EventStartTime"}, value = "eventStartTime")

    /* renamed from: g  reason: collision with root package name */
    public DateTimeTimeZone f36359g;
    @a
    @c(alternate = {"EventSubject"}, value = "eventSubject")

    /* renamed from: h  reason: collision with root package name */
    public String f36360h;
    @a
    @c(alternate = {"EventWebLink"}, value = "eventWebLink")

    /* renamed from: i  reason: collision with root package name */
    public String f36361i;
    @a
    @c(alternate = {"ReminderFireTime"}, value = "reminderFireTime")

    /* renamed from: j  reason: collision with root package name */
    public DateTimeTimeZone f36362j;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f36354b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
