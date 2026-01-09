package com.microsoft.graph.models;

import com.box.androidsdk.content.models.BoxEvent;
import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class CustomExtensionCalloutRequest implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f32672a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f32673b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"Data"}, value = "data")

    /* renamed from: c  reason: collision with root package name */
    public CustomExtensionData f32674c;
    @a
    @c(alternate = {"Source"}, value = BoxEvent.FIELD_SOURCE)

    /* renamed from: d  reason: collision with root package name */
    public String f32675d;
    @a
    @c(alternate = {"Type"}, value = "type")

    /* renamed from: e  reason: collision with root package name */
    public String f32676e;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f32673b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
