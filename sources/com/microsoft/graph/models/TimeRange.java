package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import jg.d;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class TimeRange implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f37821a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f37822b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"EndTime"}, value = "endTime")

    /* renamed from: c  reason: collision with root package name */
    public d f37823c;
    @a
    @c(alternate = {"StartTime"}, value = "startTime")

    /* renamed from: d  reason: collision with root package name */
    public d f37824d;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f37822b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
