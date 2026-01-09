package androidx.core.app;

import android.content.res.Configuration;
/* compiled from: MultiWindowModeChangedInfo.java */
/* loaded from: classes.dex */
public final class i {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f4479a;

    /* renamed from: b  reason: collision with root package name */
    private final Configuration f4480b;

    public i(boolean z10) {
        this.f4479a = z10;
        this.f4480b = null;
    }

    public boolean a() {
        return this.f4479a;
    }

    public i(boolean z10, Configuration configuration) {
        this.f4479a = z10;
        this.f4480b = configuration;
    }
}
