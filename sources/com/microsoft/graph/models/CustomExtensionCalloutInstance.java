package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class CustomExtensionCalloutInstance implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f32665a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f32666b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"CustomExtensionId"}, value = "customExtensionId")

    /* renamed from: c  reason: collision with root package name */
    public String f32667c;
    @a
    @c(alternate = {"Detail"}, value = "detail")

    /* renamed from: d  reason: collision with root package name */
    public String f32668d;
    @a
    @c(alternate = {"ExternalCorrelationId"}, value = "externalCorrelationId")

    /* renamed from: e  reason: collision with root package name */
    public String f32669e;
    @a
    @c(alternate = {"Id"}, value = "id")

    /* renamed from: f  reason: collision with root package name */
    public String f32670f;
    @a
    @c(alternate = {"Status"}, value = "status")

    /* renamed from: g  reason: collision with root package name */
    public CustomExtensionCalloutInstanceStatus f32671g;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f32666b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
