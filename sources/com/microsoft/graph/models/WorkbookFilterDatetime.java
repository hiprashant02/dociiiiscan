package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class WorkbookFilterDatetime implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f39185a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f39186b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"Date"}, value = "date")

    /* renamed from: c  reason: collision with root package name */
    public String f39187c;
    @a
    @c(alternate = {"Specificity"}, value = "specificity")

    /* renamed from: d  reason: collision with root package name */
    public String f39188d;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f39186b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
