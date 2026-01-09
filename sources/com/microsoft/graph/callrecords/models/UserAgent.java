package com.microsoft.graph.callrecords.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class UserAgent implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f30460a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f30461b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"ApplicationVersion"}, value = "applicationVersion")

    /* renamed from: c  reason: collision with root package name */
    public String f30462c;
    @a
    @c(alternate = {"HeaderValue"}, value = "headerValue")

    /* renamed from: d  reason: collision with root package name */
    public String f30463d;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f30461b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
