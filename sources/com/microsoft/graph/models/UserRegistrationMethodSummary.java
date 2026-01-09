package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class UserRegistrationMethodSummary implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f38450a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f38451b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"TotalUserCount"}, value = "totalUserCount")

    /* renamed from: c  reason: collision with root package name */
    public Long f38452c;
    @a
    @c(alternate = {"UserRegistrationMethodCounts"}, value = "userRegistrationMethodCounts")

    /* renamed from: d  reason: collision with root package name */
    public java.util.List<UserRegistrationMethodCount> f38453d;
    @a
    @c(alternate = {"UserRoles"}, value = "userRoles")

    /* renamed from: e  reason: collision with root package name */
    public IncludedUserRoles f38454e;
    @a
    @c(alternate = {"UserTypes"}, value = "userTypes")

    /* renamed from: f  reason: collision with root package name */
    public IncludedUserTypes f38455f;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f38451b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
