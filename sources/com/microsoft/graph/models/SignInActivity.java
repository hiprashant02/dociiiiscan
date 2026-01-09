package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class SignInActivity implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f37125a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f37126b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"LastNonInteractiveSignInDateTime"}, value = "lastNonInteractiveSignInDateTime")

    /* renamed from: c  reason: collision with root package name */
    public OffsetDateTime f37127c;
    @a
    @c(alternate = {"LastNonInteractiveSignInRequestId"}, value = "lastNonInteractiveSignInRequestId")

    /* renamed from: d  reason: collision with root package name */
    public String f37128d;
    @a
    @c(alternate = {"LastSignInDateTime"}, value = "lastSignInDateTime")

    /* renamed from: e  reason: collision with root package name */
    public OffsetDateTime f37129e;
    @a
    @c(alternate = {"LastSignInRequestId"}, value = "lastSignInRequestId")

    /* renamed from: f  reason: collision with root package name */
    public String f37130f;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f37126b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
