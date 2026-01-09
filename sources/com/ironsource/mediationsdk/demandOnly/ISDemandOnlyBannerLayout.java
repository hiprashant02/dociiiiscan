package com.ironsource.mediationsdk.demandOnly;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.mediationsdk.ISBannerSize;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.s5;
/* loaded from: classes4.dex */
public class ISDemandOnlyBannerLayout extends FrameLayout {

    /* renamed from: a  reason: collision with root package name */
    private View f25466a;

    /* renamed from: b  reason: collision with root package name */
    private ISBannerSize f25467b;

    /* renamed from: c  reason: collision with root package name */
    private String f25468c;

    /* renamed from: d  reason: collision with root package name */
    private Activity f25469d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f25470e;

    /* renamed from: f  reason: collision with root package name */
    private s5 f25471f;

    /* loaded from: classes4.dex */
    class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ View f25472a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ FrameLayout.LayoutParams f25473b;

        a(View view, FrameLayout.LayoutParams layoutParams) {
            this.f25472a = view;
            this.f25473b = layoutParams;
        }

        @Override // java.lang.Runnable
        public void run() {
            ISDemandOnlyBannerLayout.this.removeAllViews();
            ViewParent parent = this.f25472a.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.f25472a);
            }
            ISDemandOnlyBannerLayout.this.f25466a = this.f25472a;
            ISDemandOnlyBannerLayout.this.addView(this.f25472a, 0, this.f25473b);
        }
    }

    public ISDemandOnlyBannerLayout(Activity activity, ISBannerSize iSBannerSize) {
        super(activity);
        this.f25470e = false;
        this.f25469d = activity;
        this.f25467b = iSBannerSize == null ? ISBannerSize.BANNER : iSBannerSize;
        this.f25471f = new s5();
    }

    public Activity getActivity() {
        return this.f25469d;
    }

    public ISDemandOnlyBannerListener getBannerDemandOnlyListener() {
        return this.f25471f.a();
    }

    public View getBannerView() {
        return this.f25466a;
    }

    public s5 getListener() {
        return this.f25471f;
    }

    public String getPlacementName() {
        return this.f25468c;
    }

    public ISBannerSize getSize() {
        return this.f25467b;
    }

    public boolean isDestroyed() {
        return this.f25470e;
    }

    public void removeBannerListener() {
        IronLog.API.info();
        this.f25471f.b((s5) null);
    }

    public void setBannerDemandOnlyListener(ISDemandOnlyBannerListener iSDemandOnlyBannerListener) {
        IronLog.API.info();
        this.f25471f.b((s5) iSDemandOnlyBannerListener);
    }

    public void setPlacementName(String str) {
        this.f25468c = str;
    }

    private ISDemandOnlyBannerLayout(Context context) {
        super(context);
        this.f25470e = false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a() {
        this.f25470e = true;
        this.f25469d = null;
        this.f25467b = null;
        this.f25468c = null;
        this.f25466a = null;
        removeBannerListener();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(View view, FrameLayout.LayoutParams layoutParams) {
        IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new a(view, layoutParams));
    }
}
