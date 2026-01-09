package com.microsoft.graph.models;

import com.google.gson.k;
import com.ironsource.ms;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import com.microsoft.identity.common.java.marker.PerfConstants;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ResponseStatus implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f36475a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f36476b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"Response"}, value = ms.f26185n)

    /* renamed from: c  reason: collision with root package name */
    public ResponseType f36477c;
    @a
    @c(alternate = {PerfConstants.CodeMarkerParameters.TIME}, value = "time")

    /* renamed from: d  reason: collision with root package name */
    public OffsetDateTime f36478d;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f36476b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
