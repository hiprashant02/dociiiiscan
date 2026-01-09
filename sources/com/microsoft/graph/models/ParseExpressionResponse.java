package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ParseExpressionResponse implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f35515a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f35516b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"Error"}, value = "error")

    /* renamed from: c  reason: collision with root package name */
    public PublicError f35517c;
    @a
    @c(alternate = {"EvaluationResult"}, value = "evaluationResult")

    /* renamed from: d  reason: collision with root package name */
    public java.util.List<String> f35518d;
    @a
    @c(alternate = {"EvaluationSucceeded"}, value = "evaluationSucceeded")

    /* renamed from: e  reason: collision with root package name */
    public Boolean f35519e;
    @a
    @c(alternate = {"ParsedExpression"}, value = "parsedExpression")

    /* renamed from: f  reason: collision with root package name */
    public AttributeMappingSource f35520f;
    @a
    @c(alternate = {"ParsingSucceeded"}, value = "parsingSucceeded")

    /* renamed from: g  reason: collision with root package name */
    public Boolean f35521g;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f35516b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
