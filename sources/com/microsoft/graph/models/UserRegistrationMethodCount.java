package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class UserRegistrationMethodCount implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f38446a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f38447b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"AuthenticationMethod"}, value = "authenticationMethod")

    /* renamed from: c  reason: collision with root package name */
    public String f38448c;
    @a
    @c(alternate = {"UserCount"}, value = "userCount")

    /* renamed from: d  reason: collision with root package name */
    public Long f38449d;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f38447b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
