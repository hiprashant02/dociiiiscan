package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class VirtualEventRegistrationQuestionAnswer implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f38559a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f38560b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"BooleanValue"}, value = "booleanValue")

    /* renamed from: c  reason: collision with root package name */
    public Boolean f38561c;
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: d  reason: collision with root package name */
    public String f38562d;
    @a
    @c(alternate = {"MultiChoiceValues"}, value = "multiChoiceValues")

    /* renamed from: e  reason: collision with root package name */
    public java.util.List<String> f38563e;
    @a
    @c(alternate = {"QuestionId"}, value = "questionId")

    /* renamed from: f  reason: collision with root package name */
    public String f38564f;
    @a
    @c(alternate = {"Value"}, value = "value")

    /* renamed from: g  reason: collision with root package name */
    public String f38565g;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f38560b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
