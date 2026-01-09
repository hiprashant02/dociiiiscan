package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class AccessPackageMultipleChoiceQuestion extends AccessPackageQuestion {
    @a
    @c(alternate = {"Choices"}, value = "choices")

    /* renamed from: i  reason: collision with root package name */
    public java.util.List<AccessPackageAnswerChoice> f30860i;
    @a
    @c(alternate = {"IsMultipleSelectionAllowed"}, value = "isMultipleSelectionAllowed")

    /* renamed from: j  reason: collision with root package name */
    public Boolean f30861j;

    @Override // com.microsoft.graph.models.AccessPackageQuestion, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
