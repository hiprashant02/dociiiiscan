package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class PersonOrGroupColumn implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f35667a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f35668b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"AllowMultipleSelection"}, value = "allowMultipleSelection")

    /* renamed from: c  reason: collision with root package name */
    public Boolean f35669c;
    @a
    @c(alternate = {"ChooseFromType"}, value = "chooseFromType")

    /* renamed from: d  reason: collision with root package name */
    public String f35670d;
    @a
    @c(alternate = {"DisplayAs"}, value = "displayAs")

    /* renamed from: e  reason: collision with root package name */
    public String f35671e;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f35668b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
