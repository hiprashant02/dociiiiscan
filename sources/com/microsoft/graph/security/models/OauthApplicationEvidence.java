package com.microsoft.graph.security.models;

import com.google.gson.k;
import com.ironsource.im;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class OauthApplicationEvidence extends AlertEvidence {
    @a
    @c(alternate = {"AppId"}, value = "appId")

    /* renamed from: j  reason: collision with root package name */
    public String f39843j;
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: k  reason: collision with root package name */
    public String f39844k;
    @a
    @c(alternate = {"ObjectId"}, value = IronSourceConstants.EVENTS_OBJECT_ID)

    /* renamed from: l  reason: collision with root package name */
    public String f39845l;
    @a
    @c(alternate = {"Publisher"}, value = im.f24805b)

    /* renamed from: m  reason: collision with root package name */
    public String f39846m;

    @Override // com.microsoft.graph.security.models.AlertEvidence, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
