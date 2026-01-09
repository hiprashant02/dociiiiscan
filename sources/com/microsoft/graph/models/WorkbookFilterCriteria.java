package com.microsoft.graph.models;

import com.google.gson.i;
import com.google.gson.k;
import com.ironsource.b9;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class WorkbookFilterCriteria implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f39175a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f39176b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"Color"}, value = b9.h.S)

    /* renamed from: c  reason: collision with root package name */
    public String f39177c;
    @a
    @c(alternate = {"Criterion1"}, value = "criterion1")

    /* renamed from: d  reason: collision with root package name */
    public String f39178d;
    @a
    @c(alternate = {"Criterion2"}, value = "criterion2")

    /* renamed from: e  reason: collision with root package name */
    public String f39179e;
    @a
    @c(alternate = {"DynamicCriteria"}, value = "dynamicCriteria")

    /* renamed from: f  reason: collision with root package name */
    public String f39180f;
    @a
    @c(alternate = {"FilterOn"}, value = "filterOn")

    /* renamed from: g  reason: collision with root package name */
    public String f39181g;
    @a
    @c(alternate = {"Icon"}, value = b9.h.H0)

    /* renamed from: h  reason: collision with root package name */
    public WorkbookIcon f39182h;
    @a
    @c(alternate = {"Operator"}, value = "operator")

    /* renamed from: i  reason: collision with root package name */
    public String f39183i;
    @a
    @c(alternate = {"Values"}, value = "values")

    /* renamed from: j  reason: collision with root package name */
    public i f39184j;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f39176b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
