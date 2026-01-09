package com.microsoft.graph.identitygovernance.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class UsersProcessingSummary implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f30679a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f30680b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"FailedTasks"}, value = "failedTasks")

    /* renamed from: c  reason: collision with root package name */
    public Integer f30681c;
    @a
    @c(alternate = {"FailedUsers"}, value = "failedUsers")

    /* renamed from: d  reason: collision with root package name */
    public Integer f30682d;
    @a
    @c(alternate = {"SuccessfulUsers"}, value = "successfulUsers")

    /* renamed from: e  reason: collision with root package name */
    public Integer f30683e;
    @a
    @c(alternate = {"TotalTasks"}, value = "totalTasks")

    /* renamed from: f  reason: collision with root package name */
    public Integer f30684f;
    @a
    @c(alternate = {"TotalUsers"}, value = "totalUsers")

    /* renamed from: g  reason: collision with root package name */
    public Integer f30685g;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f30680b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
