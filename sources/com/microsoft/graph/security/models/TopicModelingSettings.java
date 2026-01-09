package com.microsoft.graph.security.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class TopicModelingSettings implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f39989a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f39990b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"DynamicallyAdjustTopicCount"}, value = "dynamicallyAdjustTopicCount")

    /* renamed from: c  reason: collision with root package name */
    public Boolean f39991c;
    @a
    @c(alternate = {"IgnoreNumbers"}, value = "ignoreNumbers")

    /* renamed from: d  reason: collision with root package name */
    public Boolean f39992d;
    @a
    @c(alternate = {"IsEnabled"}, value = "isEnabled")

    /* renamed from: e  reason: collision with root package name */
    public Boolean f39993e;
    @a
    @c(alternate = {"TopicCount"}, value = "topicCount")

    /* renamed from: f  reason: collision with root package name */
    public Integer f39994f;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f39990b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
