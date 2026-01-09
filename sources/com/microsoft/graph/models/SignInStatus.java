package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class SignInStatus implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f37141a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f37142b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"AdditionalDetails"}, value = "additionalDetails")

    /* renamed from: c  reason: collision with root package name */
    public String f37143c;
    @a
    @c(alternate = {"ErrorCode"}, value = "errorCode")

    /* renamed from: d  reason: collision with root package name */
    public Integer f37144d;
    @a
    @c(alternate = {"FailureReason"}, value = "failureReason")

    /* renamed from: e  reason: collision with root package name */
    public String f37145e;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f37142b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
