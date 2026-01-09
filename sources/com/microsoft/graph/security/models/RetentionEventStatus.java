package com.microsoft.graph.security.models;

import com.google.gson.k;
import com.microsoft.graph.models.PublicError;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class RetentionEventStatus implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f39894a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f39895b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"Error"}, value = "error")

    /* renamed from: c  reason: collision with root package name */
    public PublicError f39896c;
    @a
    @c(alternate = {"Status"}, value = "status")

    /* renamed from: d  reason: collision with root package name */
    public EventStatusType f39897d;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f39895b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
