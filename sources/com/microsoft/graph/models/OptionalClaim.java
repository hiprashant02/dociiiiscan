package com.microsoft.graph.models;

import com.box.androidsdk.content.models.BoxEvent;
import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class OptionalClaim implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f35409a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f35410b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"AdditionalProperties"}, value = "additionalProperties")

    /* renamed from: c  reason: collision with root package name */
    public java.util.List<String> f35411c;
    @a
    @c(alternate = {"Essential"}, value = "essential")

    /* renamed from: d  reason: collision with root package name */
    public Boolean f35412d;
    @a
    @c(alternate = {"Name"}, value = "name")

    /* renamed from: e  reason: collision with root package name */
    public String f35413e;
    @a
    @c(alternate = {"Source"}, value = BoxEvent.FIELD_SOURCE)

    /* renamed from: f  reason: collision with root package name */
    public String f35414f;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f35410b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
