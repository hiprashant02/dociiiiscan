package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class AccessReviewHistoryScheduleSettings implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f30942a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f30943b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"Recurrence"}, value = "recurrence")

    /* renamed from: c  reason: collision with root package name */
    public PatternedRecurrence f30944c;
    @a
    @c(alternate = {"ReportRange"}, value = "reportRange")

    /* renamed from: d  reason: collision with root package name */
    public String f30945d;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f30943b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
