package com.iab.omid.library.vungle.walking.async;

import com.iab.omid.library.vungle.walking.async.b;
import java.util.HashSet;
import org.json.JSONObject;
/* loaded from: classes2.dex */
public abstract class a extends b {

    /* renamed from: c  reason: collision with root package name */
    protected final HashSet<String> f21199c;

    /* renamed from: d  reason: collision with root package name */
    protected final JSONObject f21200d;

    /* renamed from: e  reason: collision with root package name */
    protected final long f21201e;

    public a(b.InterfaceC0399b interfaceC0399b, HashSet<String> hashSet, JSONObject jSONObject, long j10) {
        super(interfaceC0399b);
        this.f21199c = new HashSet<>(hashSet);
        this.f21200d = jSONObject;
        this.f21201e = j10;
    }
}
