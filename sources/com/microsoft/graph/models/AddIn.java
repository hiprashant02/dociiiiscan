package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import java.util.UUID;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class AddIn implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f31066a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f31067b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"Id"}, value = "id")

    /* renamed from: c  reason: collision with root package name */
    public UUID f31068c;
    @a
    @c(alternate = {"Properties"}, value = "properties")

    /* renamed from: d  reason: collision with root package name */
    public java.util.List<KeyValue> f31069d;
    @a
    @c(alternate = {"Type"}, value = "type")

    /* renamed from: e  reason: collision with root package name */
    public String f31070e;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f31067b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
