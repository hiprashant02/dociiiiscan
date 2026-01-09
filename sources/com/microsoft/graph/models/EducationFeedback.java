package com.microsoft.graph.models;

import com.google.gson.k;
import com.ironsource.b9;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class EducationFeedback implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f33474a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f33475b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"FeedbackBy"}, value = "feedbackBy")

    /* renamed from: c  reason: collision with root package name */
    public IdentitySet f33476c;
    @a
    @c(alternate = {"FeedbackDateTime"}, value = "feedbackDateTime")

    /* renamed from: d  reason: collision with root package name */
    public OffsetDateTime f33477d;
    @a
    @c(alternate = {"Text"}, value = b9.h.K0)

    /* renamed from: e  reason: collision with root package name */
    public EducationItemBody f33478e;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f33475b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
