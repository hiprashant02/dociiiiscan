package com.inmobi.media;

import android.content.Context;
import android.view.View;
import com.inmobi.commons.core.configs.AdConfig;
import java.util.HashMap;
import java.util.LinkedList;
/* loaded from: classes4.dex */
public abstract class R8 {

    /* renamed from: a  reason: collision with root package name */
    public final LinkedList f21931a = new LinkedList();

    /* renamed from: b  reason: collision with root package name */
    public int f21932b;

    /* renamed from: c  reason: collision with root package name */
    public int f21933c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ C0853d9 f21934d;

    public R8(C0853d9 c0853d9) {
        this.f21934d = c0853d9;
    }

    public abstract View a(Context context);

    public void a(View view) {
        kotlin.jvm.internal.r.g(view, "view");
        HashMap hashMap = C0853d9.f22403c;
        N8.a(view);
        view.setOnClickListener(null);
        this.f21931a.add(view);
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
        this.f21934d.f22408a++;
    }

    public final String toString() {
        return "Size:" + this.f21931a.size() + " Miss Count:" + this.f21932b + " Hit Count:" + this.f21933c;
    }

    public void a(View view, D7 asset, AdConfig adConfig) {
        kotlin.jvm.internal.r.g(view, "view");
        kotlin.jvm.internal.r.g(asset, "asset");
        kotlin.jvm.internal.r.g(adConfig, "adConfig");
        view.setVisibility(asset.f21406v);
        view.setOnClickListener(null);
    }
}
