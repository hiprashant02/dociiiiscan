package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class CoachmarkLocation implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f32283a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f32284b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"Length"}, value = "length")

    /* renamed from: c  reason: collision with root package name */
    public Integer f32285c;
    @a
    @c(alternate = {"Offset"}, value = "offset")

    /* renamed from: d  reason: collision with root package name */
    public Integer f32286d;
    @a
    @c(alternate = {"Type"}, value = "type")

    /* renamed from: e  reason: collision with root package name */
    public CoachmarkLocationType f32287e;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f32284b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
