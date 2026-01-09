package com.microsoft.graph.security.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class AutonomousSystem implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f39427a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f39428b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"Name"}, value = "name")

    /* renamed from: c  reason: collision with root package name */
    public String f39429c;
    @a
    @c(alternate = {"Number"}, value = "number")

    /* renamed from: d  reason: collision with root package name */
    public Integer f39430d;
    @a
    @c(alternate = {"Organization"}, value = "organization")

    /* renamed from: e  reason: collision with root package name */
    public String f39431e;
    @a
    @c(alternate = {"Value"}, value = "value")

    /* renamed from: f  reason: collision with root package name */
    public String f39432f;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f39428b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
