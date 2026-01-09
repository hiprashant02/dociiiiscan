package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import com.microsoft.identity.common.adal.internal.AuthenticationConstants;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class WorkbookOperationError implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f39207a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f39208b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"Code"}, value = "code")

    /* renamed from: c  reason: collision with root package name */
    public String f39209c;
    @a
    @c(alternate = {"InnerError"}, value = "innerError")

    /* renamed from: d  reason: collision with root package name */
    public WorkbookOperationError f39210d;
    @a
    @c(alternate = {AuthenticationConstants.BUNDLE_MESSAGE}, value = "message")

    /* renamed from: e  reason: collision with root package name */
    public String f39211e;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f39208b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
