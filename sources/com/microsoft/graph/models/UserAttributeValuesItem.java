package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class UserAttributeValuesItem implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f38160a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f38161b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"IsDefault"}, value = "isDefault")

    /* renamed from: c  reason: collision with root package name */
    public Boolean f38162c;
    @a
    @c(alternate = {"Name"}, value = "name")

    /* renamed from: d  reason: collision with root package name */
    public String f38163d;
    @a
    @c(alternate = {"Value"}, value = "value")

    /* renamed from: e  reason: collision with root package name */
    public String f38164e;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f38161b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
