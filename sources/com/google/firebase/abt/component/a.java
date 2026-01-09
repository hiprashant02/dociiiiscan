package com.google.firebase.abt.component;

import android.content.Context;
import java.util.HashMap;
import java.util.Map;
import zb.b;
/* compiled from: AbtComponent.java */
/* loaded from: classes2.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private final Map<String, b> f18444a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    private final Context f18445b;

    /* renamed from: c  reason: collision with root package name */
    private final ad.b<bc.a> f18446c;

    /* JADX INFO: Access modifiers changed from: protected */
    public a(Context context, ad.b<bc.a> bVar) {
        this.f18445b = context;
        this.f18446c = bVar;
    }

    protected b a(String str) {
        return new b(this.f18445b, this.f18446c, str);
    }

    public synchronized b b(String str) {
        if (!this.f18444a.containsKey(str)) {
            this.f18444a.put(str, a(str));
        }
        return this.f18444a.get(str);
    }
}
