package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class IncompleteData implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f34051a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f34052b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"MissingDataBeforeDateTime"}, value = "missingDataBeforeDateTime")

    /* renamed from: c  reason: collision with root package name */
    public OffsetDateTime f34053c;
    @a
    @c(alternate = {"WasThrottled"}, value = "wasThrottled")

    /* renamed from: d  reason: collision with root package name */
    public Boolean f34054d;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f34052b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
