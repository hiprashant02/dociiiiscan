package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class BroadcastMeetingCaptionSettings implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f31892a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f31893b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"IsCaptionEnabled"}, value = "isCaptionEnabled")

    /* renamed from: c  reason: collision with root package name */
    public Boolean f31894c;
    @a
    @c(alternate = {"SpokenLanguage"}, value = "spokenLanguage")

    /* renamed from: d  reason: collision with root package name */
    public String f31895d;
    @a
    @c(alternate = {"TranslationLanguages"}, value = "translationLanguages")

    /* renamed from: e  reason: collision with root package name */
    public java.util.List<String> f31896e;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f31893b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
