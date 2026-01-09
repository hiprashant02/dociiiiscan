package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ToneInfo implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f37864a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f37865b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"SequenceId"}, value = "sequenceId")

    /* renamed from: c  reason: collision with root package name */
    public Long f37866c;
    @a
    @c(alternate = {"Tone"}, value = "tone")

    /* renamed from: d  reason: collision with root package name */
    public Tone f37867d;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f37865b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
