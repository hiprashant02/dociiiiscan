package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class DataSubject implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f32716a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f32717b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"Email"}, value = "email")

    /* renamed from: c  reason: collision with root package name */
    public String f32718c;
    @a
    @c(alternate = {"FirstName"}, value = "firstName")

    /* renamed from: d  reason: collision with root package name */
    public String f32719d;
    @a
    @c(alternate = {"LastName"}, value = "lastName")

    /* renamed from: e  reason: collision with root package name */
    public String f32720e;
    @a
    @c(alternate = {"Residency"}, value = "residency")

    /* renamed from: f  reason: collision with root package name */
    public String f32721f;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f32717b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
