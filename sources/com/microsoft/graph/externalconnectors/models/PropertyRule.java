package com.microsoft.graph.externalconnectors.models;

import com.google.gson.k;
import com.microsoft.graph.models.BinaryOperator;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import java.util.List;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class PropertyRule implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f30532a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f30533b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"Operation"}, value = "operation")

    /* renamed from: c  reason: collision with root package name */
    public RuleOperation f30534c;
    @a
    @c(alternate = {"Property"}, value = "property")

    /* renamed from: d  reason: collision with root package name */
    public String f30535d;
    @a
    @c(alternate = {"Values"}, value = "values")

    /* renamed from: e  reason: collision with root package name */
    public List<String> f30536e;
    @a
    @c(alternate = {"ValuesJoinedBy"}, value = "valuesJoinedBy")

    /* renamed from: f  reason: collision with root package name */
    public BinaryOperator f30537f;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f30533b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
