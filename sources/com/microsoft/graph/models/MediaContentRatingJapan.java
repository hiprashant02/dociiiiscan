package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class MediaContentRatingJapan implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f34884a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f34885b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"MovieRating"}, value = "movieRating")

    /* renamed from: c  reason: collision with root package name */
    public RatingJapanMoviesType f34886c;
    @a
    @c(alternate = {"TvRating"}, value = "tvRating")

    /* renamed from: d  reason: collision with root package name */
    public RatingJapanTelevisionType f34887d;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f34885b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
