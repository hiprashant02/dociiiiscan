package com.microsoft.services.msa;

import java.util.ArrayList;
import java.util.List;
/* compiled from: DefaultObservableOAuthRequest.java */
/* loaded from: classes4.dex */
class b {

    /* renamed from: a  reason: collision with root package name */
    private final List<j> f40175a = new ArrayList();

    public void a(j jVar) {
        this.f40175a.add(jVar);
    }

    public void b(LiveAuthException liveAuthException) {
        for (j jVar : this.f40175a) {
            jVar.a(liveAuthException);
        }
    }

    public void c(k kVar) {
        for (j jVar : this.f40175a) {
            jVar.b(kVar);
        }
    }
}
