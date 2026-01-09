package com.microsoft.graph.models;

import com.google.gson.k;
import com.ironsource.b9;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class PlannerChecklistItem implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f35769a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f35770b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"IsChecked"}, value = "isChecked")

    /* renamed from: c  reason: collision with root package name */
    public Boolean f35771c;
    @a
    @c(alternate = {"LastModifiedBy"}, value = "lastModifiedBy")

    /* renamed from: d  reason: collision with root package name */
    public IdentitySet f35772d;
    @a
    @c(alternate = {"LastModifiedDateTime"}, value = "lastModifiedDateTime")

    /* renamed from: e  reason: collision with root package name */
    public OffsetDateTime f35773e;
    @a
    @c(alternate = {"OrderHint"}, value = "orderHint")

    /* renamed from: f  reason: collision with root package name */
    public String f35774f;
    @a
    @c(alternate = {"Title"}, value = b9.h.D0)

    /* renamed from: g  reason: collision with root package name */
    public String f35775g;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f35770b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
