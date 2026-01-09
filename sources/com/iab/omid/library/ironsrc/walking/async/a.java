package com.iab.omid.library.ironsrc.walking.async;

import com.iab.omid.library.ironsrc.walking.async.b;
import java.util.HashSet;
import org.json.JSONObject;
/* loaded from: classes2.dex */
public abstract class a extends b {

    /* renamed from: c  reason: collision with root package name */
    protected final HashSet<String> f21064c;

    /* renamed from: d  reason: collision with root package name */
    protected final JSONObject f21065d;

    /* renamed from: e  reason: collision with root package name */
    protected final long f21066e;

    public a(b.InterfaceC0395b interfaceC0395b, HashSet<String> hashSet, JSONObject jSONObject, long j10) {
        super(interfaceC0395b);
        this.f21064c = new HashSet<>(hashSet);
        this.f21065d = jSONObject;
        this.f21066e = j10;
    }
}
