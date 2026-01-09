package com.inmobi.media;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.iab.omid.library.inmobi.adsession.FriendlyObstructionPurpose;
import java.lang.ref.WeakReference;
import java.util.HashMap;
/* renamed from: com.inmobi.media.nd  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1007nd extends AbstractC0992md {

    /* renamed from: e  reason: collision with root package name */
    public final Ya f22776e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1007nd(Ya mRenderView) {
        super(mRenderView);
        kotlin.jvm.internal.r.g(mRenderView, "mRenderView");
        this.f22776e = mRenderView;
    }

    @Override // com.inmobi.media.AbstractC0992md
    public final void a(byte b10) {
    }

    @Override // com.inmobi.media.AbstractC0992md
    public final View d() {
        this.f22741c = new WeakReference(this.f22776e);
        return this.f22776e;
    }

    @Override // com.inmobi.media.AbstractC0992md
    public final void a(HashMap hashMap) {
    }

    @Override // com.inmobi.media.AbstractC0992md
    public final void a(View childView, FriendlyObstructionPurpose obstructionCode) {
        kotlin.jvm.internal.r.g(childView, "childView");
        kotlin.jvm.internal.r.g(obstructionCode, "obstructionCode");
    }

    @Override // com.inmobi.media.AbstractC0992md
    public final void a(Context context, byte b10) {
        kotlin.jvm.internal.r.g(context, "context");
    }

    @Override // com.inmobi.media.AbstractC0992md
    public final void a(View childView) {
        kotlin.jvm.internal.r.g(childView, "childView");
    }

    @Override // com.inmobi.media.AbstractC0992md
    public final View a(View view, ViewGroup parent, boolean z10) {
        kotlin.jvm.internal.r.g(parent, "parent");
        return d();
    }

    @Override // com.inmobi.media.AbstractC0992md
    public final void e() {
    }
}
