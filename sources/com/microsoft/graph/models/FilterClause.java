package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class FilterClause implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f33828a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f33829b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"OperatorName"}, value = "operatorName")

    /* renamed from: c  reason: collision with root package name */
    public String f33830c;
    @a
    @c(alternate = {"SourceOperandName"}, value = "sourceOperandName")

    /* renamed from: d  reason: collision with root package name */
    public String f33831d;
    @a
    @c(alternate = {"TargetOperand"}, value = "targetOperand")

    /* renamed from: e  reason: collision with root package name */
    public FilterOperand f33832e;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f33829b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
