package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class BookingCustomQuestion extends Entity {
    @a
    @c(alternate = {"AnswerInputType"}, value = "answerInputType")

    /* renamed from: d  reason: collision with root package name */
    public AnswerInputType f31811d;
    @a
    @c(alternate = {"AnswerOptions"}, value = "answerOptions")

    /* renamed from: e  reason: collision with root package name */
    public java.util.List<String> f31812e;
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: f  reason: collision with root package name */
    public String f31813f;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
