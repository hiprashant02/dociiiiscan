package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class AttachmentSession extends Entity {
    @a
    @c(alternate = {"ExpirationDateTime"}, value = "expirationDateTime")

    /* renamed from: d  reason: collision with root package name */
    public OffsetDateTime f31469d;
    @a
    @c(alternate = {"NextExpectedRanges"}, value = "nextExpectedRanges")

    /* renamed from: e  reason: collision with root package name */
    public java.util.List<String> f31470e;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
