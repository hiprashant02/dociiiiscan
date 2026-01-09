package com.microsoft.graph.models;

import com.google.gson.k;
import com.ironsource.b9;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class DeviceActionResult implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f32838a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f32839b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"ActionName"}, value = b9.h.f23651v0)

    /* renamed from: c  reason: collision with root package name */
    public String f32840c;
    @a
    @c(alternate = {"ActionState"}, value = "actionState")

    /* renamed from: d  reason: collision with root package name */
    public ActionState f32841d;
    @a
    @c(alternate = {"LastUpdatedDateTime"}, value = "lastUpdatedDateTime")

    /* renamed from: e  reason: collision with root package name */
    public OffsetDateTime f32842e;
    @a
    @c(alternate = {"StartDateTime"}, value = "startDateTime")

    /* renamed from: f  reason: collision with root package name */
    public OffsetDateTime f32843f;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f32839b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
