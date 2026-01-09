package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import com.microsoft.graph.termstore.models.Set;
import com.microsoft.graph.termstore.models.Term;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class TermColumn implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f37745a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f37746b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"AllowMultipleValues"}, value = "allowMultipleValues")

    /* renamed from: c  reason: collision with root package name */
    public Boolean f37747c;
    @a
    @c(alternate = {"ShowFullyQualifiedName"}, value = "showFullyQualifiedName")

    /* renamed from: d  reason: collision with root package name */
    public Boolean f37748d;
    @a
    @c(alternate = {"ParentTerm"}, value = "parentTerm")

    /* renamed from: e  reason: collision with root package name */
    public Term f37749e;
    @a
    @c(alternate = {"TermSet"}, value = "termSet")

    /* renamed from: f  reason: collision with root package name */
    public Set f37750f;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f37746b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
