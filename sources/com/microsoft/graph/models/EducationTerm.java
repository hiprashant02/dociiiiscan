package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import jg.b;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class EducationTerm implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f33580a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f33581b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: c  reason: collision with root package name */
    public String f33582c;
    @a
    @c(alternate = {"EndDate"}, value = "endDate")

    /* renamed from: d  reason: collision with root package name */
    public b f33583d;
    @a
    @c(alternate = {"ExternalId"}, value = "externalId")

    /* renamed from: e  reason: collision with root package name */
    public String f33584e;
    @a
    @c(alternate = {"StartDate"}, value = "startDate")

    /* renamed from: f  reason: collision with root package name */
    public b f33585f;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f33581b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
