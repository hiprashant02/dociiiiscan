package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ChatMessagePolicyViolationPolicyTip implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f32244a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f32245b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"ComplianceUrl"}, value = "complianceUrl")

    /* renamed from: c  reason: collision with root package name */
    public String f32246c;
    @a
    @c(alternate = {"GeneralText"}, value = "generalText")

    /* renamed from: d  reason: collision with root package name */
    public String f32247d;
    @a
    @c(alternate = {"MatchedConditionDescriptions"}, value = "matchedConditionDescriptions")

    /* renamed from: e  reason: collision with root package name */
    public java.util.List<String> f32248e;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f32245b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
