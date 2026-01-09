package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import javax.xml.datatype.Duration;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class AccessReviewInactiveUsersQueryScope extends AccessReviewQueryScope {
    @a
    @c(alternate = {"InactiveDuration"}, value = "inactiveDuration")

    /* renamed from: f  reason: collision with root package name */
    public Duration f30946f;

    @Override // com.microsoft.graph.models.AccessReviewQueryScope, com.microsoft.graph.models.AccessReviewScope, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
