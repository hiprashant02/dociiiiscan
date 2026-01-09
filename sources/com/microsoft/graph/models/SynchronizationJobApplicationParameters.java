package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class SynchronizationJobApplicationParameters implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f37396a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f37397b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"RuleId"}, value = "ruleId")

    /* renamed from: c  reason: collision with root package name */
    public String f37398c;
    @a
    @c(alternate = {"Subjects"}, value = "subjects")

    /* renamed from: d  reason: collision with root package name */
    public java.util.List<SynchronizationJobSubject> f37399d;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f37397b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
