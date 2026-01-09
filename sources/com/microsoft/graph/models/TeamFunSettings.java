package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class TeamFunSettings implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f37548a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f37549b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"AllowCustomMemes"}, value = "allowCustomMemes")

    /* renamed from: c  reason: collision with root package name */
    public Boolean f37550c;
    @a
    @c(alternate = {"AllowGiphy"}, value = "allowGiphy")

    /* renamed from: d  reason: collision with root package name */
    public Boolean f37551d;
    @a
    @c(alternate = {"AllowStickersAndMemes"}, value = "allowStickersAndMemes")

    /* renamed from: e  reason: collision with root package name */
    public Boolean f37552e;
    @a
    @c(alternate = {"GiphyContentRating"}, value = "giphyContentRating")

    /* renamed from: f  reason: collision with root package name */
    public GiphyRatingType f37553f;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f37549b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
