package com.ironsource.mediationsdk;

import android.app.Activity;
import android.content.Context;
import android.widget.FrameLayout;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.sdk.LevelPlayBannerListener;
import com.ironsource.t5;
/* loaded from: classes4.dex */
public class IronSourceBannerLayout extends FrameLayout {

    /* renamed from: a  reason: collision with root package name */
    private ISBannerSize f25356a;

    /* renamed from: b  reason: collision with root package name */
    private String f25357b;

    /* renamed from: c  reason: collision with root package name */
    private Activity f25358c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f25359d;

    /* renamed from: e  reason: collision with root package name */
    private a f25360e;

    /* loaded from: classes4.dex */
    public interface a {
        void onWindowFocusChanged(boolean z10);
    }

    @Deprecated
    public IronSourceBannerLayout(Activity activity, ISBannerSize iSBannerSize) {
        super(activity);
        this.f25359d = false;
        this.f25358c = activity;
        this.f25356a = iSBannerSize == null ? ISBannerSize.BANNER : iSBannerSize;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a() {
        this.f25359d = true;
        this.f25358c = null;
        this.f25356a = null;
        this.f25357b = null;
        this.f25360e = null;
        removeBannerListener();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public IronSourceBannerLayout b() {
        IronSourceBannerLayout ironSourceBannerLayout = new IronSourceBannerLayout(getContext(), this.f25356a);
        ironSourceBannerLayout.setPlacementName(this.f25357b);
        return ironSourceBannerLayout;
    }

    @Deprecated
    public Activity getActivity() {
        return this.f25358c;
    }

    public LevelPlayBannerListener getLevelPlayBannerListener() {
        return t5.a().b();
    }

    public String getPlacementName() {
        return this.f25357b;
    }

    public ISBannerSize getSize() {
        return this.f25356a;
    }

    public a getWindowFocusChangedListener() {
        return this.f25360e;
    }

    public boolean isDestroyed() {
        return this.f25359d;
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z10) {
        super.onWindowFocusChanged(z10);
        a aVar = this.f25360e;
        if (aVar != null) {
            aVar.onWindowFocusChanged(z10);
        }
    }

    public void removeBannerListener() {
        IronLog.API.info();
        t5.a().a((LevelPlayBannerListener) null);
    }

    public void setBannerSize(ISBannerSize iSBannerSize) {
        this.f25356a = iSBannerSize;
    }

    @Deprecated
    public void setLevelPlayBannerListener(LevelPlayBannerListener levelPlayBannerListener) {
        IronLog.API.info();
        t5.a().a(levelPlayBannerListener);
    }

    public void setPlacementName(String str) {
        this.f25357b = str;
    }

    public void setWindowFocusChangedListener(a aVar) {
        this.f25360e = aVar;
    }

    public IronSourceBannerLayout(Context context) {
        super(context);
        this.f25359d = false;
    }

    public IronSourceBannerLayout(Context context, ISBannerSize iSBannerSize) {
        super(context);
        this.f25359d = false;
        this.f25356a = iSBannerSize == null ? ISBannerSize.BANNER : iSBannerSize;
    }
}
