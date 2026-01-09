package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import jg.b;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class RecurrenceRange implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f36315a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f36316b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"EndDate"}, value = "endDate")

    /* renamed from: c  reason: collision with root package name */
    public b f36317c;
    @a
    @c(alternate = {"NumberOfOccurrences"}, value = "numberOfOccurrences")

    /* renamed from: d  reason: collision with root package name */
    public Integer f36318d;
    @a
    @c(alternate = {"RecurrenceTimeZone"}, value = "recurrenceTimeZone")

    /* renamed from: e  reason: collision with root package name */
    public String f36319e;
    @a
    @c(alternate = {"StartDate"}, value = "startDate")

    /* renamed from: f  reason: collision with root package name */
    public b f36320f;
    @a
    @c(alternate = {"Type"}, value = "type")

    /* renamed from: g  reason: collision with root package name */
    public RecurrenceRangeType f36321g;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f36316b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
