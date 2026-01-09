package com.inmobi.media;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.iab.omid.library.inmobi.adsession.FriendlyObstructionPurpose;
import com.inmobi.commons.core.configs.AdConfig;
import java.lang.ref.WeakReference;
import java.util.HashMap;
/* renamed from: com.inmobi.media.md  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC0992md {

    /* renamed from: a  reason: collision with root package name */
    public final InterfaceC1135x f22739a;

    /* renamed from: b  reason: collision with root package name */
    public X7 f22740b;

    /* renamed from: c  reason: collision with root package name */
    public WeakReference f22741c;

    /* renamed from: d  reason: collision with root package name */
    public final AdConfig f22742d;

    public AbstractC0992md(InterfaceC1135x container) {
        kotlin.jvm.internal.r.g(container, "container");
        this.f22739a = container;
        this.f22742d = container.getAdConfig();
    }

    public abstract View a(View view, ViewGroup viewGroup, boolean z10);

    public void a() {
        WeakReference weakReference = this.f22741c;
        if (weakReference != null) {
            weakReference.clear();
        }
    }

    public abstract void a(byte b10);

    public abstract void a(Context context, byte b10);

    public abstract void a(View view);

    public abstract void a(View view, FriendlyObstructionPurpose friendlyObstructionPurpose);

    public abstract void a(HashMap hashMap);

    public View b() {
        WeakReference weakReference = this.f22741c;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    public X7 c() {
        return this.f22740b;
    }

    public View d() {
        return null;
    }

    public abstract void e();
}
