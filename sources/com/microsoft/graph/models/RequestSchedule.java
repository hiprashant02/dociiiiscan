package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class RequestSchedule implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f36414a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f36415b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"Expiration"}, value = "expiration")

    /* renamed from: c  reason: collision with root package name */
    public ExpirationPattern f36416c;
    @a
    @c(alternate = {"Recurrence"}, value = "recurrence")

    /* renamed from: d  reason: collision with root package name */
    public PatternedRecurrence f36417d;
    @a
    @c(alternate = {"StartDateTime"}, value = "startDateTime")

    /* renamed from: e  reason: collision with root package name */
    public OffsetDateTime f36418e;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f36415b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
