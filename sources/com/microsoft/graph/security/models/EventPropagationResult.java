package com.microsoft.graph.security.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class EventPropagationResult implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f39564a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f39565b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"Location"}, value = "location")

    /* renamed from: c  reason: collision with root package name */
    public String f39566c;
    @a
    @c(alternate = {"ServiceName"}, value = "serviceName")

    /* renamed from: d  reason: collision with root package name */
    public String f39567d;
    @a
    @c(alternate = {"Status"}, value = "status")

    /* renamed from: e  reason: collision with root package name */
    public EventPropagationStatus f39568e;
    @a
    @c(alternate = {"StatusInformation"}, value = "statusInformation")

    /* renamed from: f  reason: collision with root package name */
    public String f39569f;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f39565b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
