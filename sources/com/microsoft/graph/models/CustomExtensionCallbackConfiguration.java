package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import javax.xml.datatype.Duration;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class CustomExtensionCallbackConfiguration implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f32662a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f32663b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"TimeoutDuration"}, value = "timeoutDuration")

    /* renamed from: c  reason: collision with root package name */
    public Duration f32664c;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f32663b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
