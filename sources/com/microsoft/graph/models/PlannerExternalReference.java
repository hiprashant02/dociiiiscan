package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class PlannerExternalReference implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f35778a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f35779b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"Alias"}, value = "alias")

    /* renamed from: c  reason: collision with root package name */
    public String f35780c;
    @a
    @c(alternate = {"LastModifiedBy"}, value = "lastModifiedBy")

    /* renamed from: d  reason: collision with root package name */
    public IdentitySet f35781d;
    @a
    @c(alternate = {"LastModifiedDateTime"}, value = "lastModifiedDateTime")

    /* renamed from: e  reason: collision with root package name */
    public OffsetDateTime f35782e;
    @a
    @c(alternate = {"PreviewPriority"}, value = "previewPriority")

    /* renamed from: f  reason: collision with root package name */
    public String f35783f;
    @a
    @c(alternate = {"Type"}, value = "type")

    /* renamed from: g  reason: collision with root package name */
    public String f35784g;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f35779b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
