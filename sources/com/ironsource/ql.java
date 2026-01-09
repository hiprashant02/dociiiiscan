package com.ironsource;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.ironsource.mediationsdk.ads.nativead.LevelPlayMediaView;
import com.ironsource.mediationsdk.ads.nativead.interfaces.NativeAdViewBinderInterface;
import com.ironsource.mediationsdk.ads.nativead.internal.NativeAdViewHolder;
import com.ironsource.mediationsdk.adunit.adapter.internal.nativead.AdapterNativeAdViewBinder;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes4.dex */
public final class ql extends FrameLayout implements NativeAdViewBinderInterface {

    /* renamed from: a  reason: collision with root package name */
    private final NativeAdViewHolder f26876a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ql(Context context) {
        super(context);
        kotlin.jvm.internal.r.g(context, "context");
        this.f26876a = new NativeAdViewHolder();
    }

    private final List<View> a(ViewGroup viewGroup) {
        ArrayList arrayList = new ArrayList();
        int childCount = viewGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View child = viewGroup.getChildAt(i10);
            kotlin.jvm.internal.r.f(child, "child");
            arrayList.add(child);
        }
        return arrayList;
    }

    @Override // com.ironsource.mediationsdk.ads.nativead.interfaces.NativeAdViewBinderInterface
    public void setAdvertiserView(View view) {
        this.f26876a.setAdvertiserView(view);
    }

    @Override // com.ironsource.mediationsdk.ads.nativead.interfaces.NativeAdViewBinderInterface
    public void setBodyView(View view) {
        this.f26876a.setBodyView(view);
    }

    @Override // com.ironsource.mediationsdk.ads.nativead.interfaces.NativeAdViewBinderInterface
    public void setCallToActionView(View view) {
        this.f26876a.setCallToActionView(view);
    }

    @Override // com.ironsource.mediationsdk.ads.nativead.interfaces.NativeAdViewBinderInterface
    public void setIconView(View view) {
        this.f26876a.setIconView(view);
    }

    @Override // com.ironsource.mediationsdk.ads.nativead.interfaces.NativeAdViewBinderInterface
    public void setMediaView(LevelPlayMediaView levelPlayMediaView) {
        this.f26876a.setMediaView(levelPlayMediaView);
    }

    @Override // com.ironsource.mediationsdk.ads.nativead.interfaces.NativeAdViewBinderInterface
    public void setTitleView(View view) {
        this.f26876a.setTitleView(view);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ql(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.r.g(context, "context");
        this.f26876a = new NativeAdViewHolder();
    }

    private final void a(ViewGroup viewGroup, List<? extends View> list) {
        for (View view : list) {
            viewGroup.addView(view);
        }
    }

    public final void a(nl nativeAd) {
        kotlin.jvm.internal.r.g(nativeAd, "nativeAd");
        List<View> a10 = a(this);
        removeAllViews();
        FrameLayout frameLayout = new FrameLayout(getContext());
        a(frameLayout, a10);
        AdapterNativeAdViewBinder f10 = nativeAd.f();
        if (f10 != null) {
            f10.setBodyView(this.f26876a.getBodyView());
            f10.setMediaView(this.f26876a.getMediaView());
            f10.setCallToActionView(this.f26876a.getCallToActionView());
            f10.setTitleView(this.f26876a.getTitleView());
            f10.setIconView(this.f26876a.getIconView());
            f10.setAdvertiserView(this.f26876a.getAdvertiserView());
            f10.setNativeAdView(frameLayout);
            addView(f10.getNetworkNativeAdView());
        }
    }
}
