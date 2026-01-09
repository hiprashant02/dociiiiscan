package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ScheduleItem implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f36667a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f36668b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"End"}, value = "end")

    /* renamed from: c  reason: collision with root package name */
    public DateTimeTimeZone f36669c;
    @a
    @c(alternate = {"IsPrivate"}, value = "isPrivate")

    /* renamed from: d  reason: collision with root package name */
    public Boolean f36670d;
    @a
    @c(alternate = {"Location"}, value = "location")

    /* renamed from: e  reason: collision with root package name */
    public String f36671e;
    @a
    @c(alternate = {"Start"}, value = "start")

    /* renamed from: f  reason: collision with root package name */
    public DateTimeTimeZone f36672f;
    @a
    @c(alternate = {"Status"}, value = "status")

    /* renamed from: g  reason: collision with root package name */
    public FreeBusyStatus f36673g;
    @a
    @c(alternate = {"Subject"}, value = "subject")

    /* renamed from: h  reason: collision with root package name */
    public String f36674h;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f36668b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
