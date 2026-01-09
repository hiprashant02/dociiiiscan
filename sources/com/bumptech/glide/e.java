package com.bumptech.glide;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
/* compiled from: GlideExperiments.java */
/* loaded from: classes.dex */
public class e {

    /* renamed from: a  reason: collision with root package name */
    private final Map<Class<?>, Object> f9510a;

    /* compiled from: GlideExperiments.java */
    /* loaded from: classes.dex */
    static final class a {

        /* renamed from: a  reason: collision with root package name */
        private final Map<Class<?>, Object> f9511a = new HashMap();

        /* JADX INFO: Access modifiers changed from: package-private */
        public e b() {
            return new e(this);
        }
    }

    e(a aVar) {
        this.f9510a = Collections.unmodifiableMap(new HashMap(aVar.f9511a));
    }

    public boolean a(Class<Object> cls) {
        return this.f9510a.containsKey(cls);
    }
}
