package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class RichLongRunningOperation extends LongRunningOperation {
    @a
    @c(alternate = {"Error"}, value = "error")

    /* renamed from: i  reason: collision with root package name */
    public PublicError f36506i;
    @a
    @c(alternate = {"PercentageComplete"}, value = "percentageComplete")

    /* renamed from: j  reason: collision with root package name */
    public Integer f36507j;
    @a
    @c(alternate = {"ResourceId"}, value = "resourceId")

    /* renamed from: k  reason: collision with root package name */
    public String f36508k;
    @a
    @c(alternate = {"Type"}, value = "type")

    /* renamed from: l  reason: collision with root package name */
    public String f36509l;

    @Override // com.microsoft.graph.models.LongRunningOperation, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
