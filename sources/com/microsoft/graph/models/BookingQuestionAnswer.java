package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class BookingQuestionAnswer implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f31828a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f31829b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"Answer"}, value = "answer")

    /* renamed from: c  reason: collision with root package name */
    public String f31830c;
    @a
    @c(alternate = {"AnswerInputType"}, value = "answerInputType")

    /* renamed from: d  reason: collision with root package name */
    public AnswerInputType f31831d;
    @a
    @c(alternate = {"AnswerOptions"}, value = "answerOptions")

    /* renamed from: e  reason: collision with root package name */
    public java.util.List<String> f31832e;
    @a
    @c(alternate = {"IsRequired"}, value = "isRequired")

    /* renamed from: f  reason: collision with root package name */
    public Boolean f31833f;
    @a
    @c(alternate = {"Question"}, value = "question")

    /* renamed from: g  reason: collision with root package name */
    public String f31834g;
    @a
    @c(alternate = {"QuestionId"}, value = "questionId")

    /* renamed from: h  reason: collision with root package name */
    public String f31835h;
    @a
    @c(alternate = {"SelectedOptions"}, value = "selectedOptions")

    /* renamed from: i  reason: collision with root package name */
    public java.util.List<String> f31836i;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f31829b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
