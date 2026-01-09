package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class VerifiedDomain implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f38517a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f38518b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"Capabilities"}, value = "capabilities")

    /* renamed from: c  reason: collision with root package name */
    public String f38519c;
    @a
    @c(alternate = {"IsDefault"}, value = "isDefault")

    /* renamed from: d  reason: collision with root package name */
    public Boolean f38520d;
    @a
    @c(alternate = {"IsInitial"}, value = "isInitial")

    /* renamed from: e  reason: collision with root package name */
    public Boolean f38521e;
    @a
    @c(alternate = {"Name"}, value = "name")

    /* renamed from: f  reason: collision with root package name */
    public String f38522f;
    @a
    @c(alternate = {"Type"}, value = "type")

    /* renamed from: g  reason: collision with root package name */
    public String f38523g;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f38518b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
