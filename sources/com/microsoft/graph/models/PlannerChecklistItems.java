package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import java.util.HashMap;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class PlannerChecklistItems extends HashMap<String, PlannerChecklistItem> implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f35776a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f35777b = new com.microsoft.graph.serializer.a(this);

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f35777b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
