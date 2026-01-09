package com.cv.docscanner.views.guide;

import android.content.Context;
import android.os.Handler;
import android.widget.RelativeLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.cv.docscanner.model.AppInfoViewPagerModel;
import com.cv.docscanner.model.OtherAppsInfoModel;
import com.cv.lufick.common.helper.u4;
import com.inmobi.commons.core.configs.CrashConfig;
import java.util.ArrayList;
import java.util.Timer;
import java.util.TimerTask;
/* compiled from: AppsInfoLayout.java */
/* loaded from: classes2.dex */
public abstract class b extends RelativeLayout implements u5.a {

    /* renamed from: a  reason: collision with root package name */
    Context f12484a;

    /* renamed from: b  reason: collision with root package name */
    ViewPager2 f12485b;

    /* renamed from: c  reason: collision with root package name */
    int f12486c;

    /* renamed from: d  reason: collision with root package name */
    u4 f12487d;

    /* renamed from: e  reason: collision with root package name */
    Timer f12488e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AppsInfoLayout.java */
    /* loaded from: classes2.dex */
    public class a extends TimerTask {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Handler f12489a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Runnable f12490b;

        a(Handler handler, Runnable runnable) {
            this.f12489a = handler;
            this.f12490b = runnable;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            this.f12489a.post(this.f12490b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f(int i10) {
        if (this.f12486c == i10) {
            this.f12486c = 0;
        }
        try {
            ViewPager2 viewPager2 = this.f12485b;
            if (viewPager2 != null) {
                int i11 = this.f12486c;
                this.f12486c = i11 + 1;
                viewPager2.j(i11, true);
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public String b() {
        return getPrefixKey() + "_close_counter_key";
    }

    public String c() {
        return getPrefixKey() + "_display_counter_key";
    }

    public void d(OtherAppsInfoModel otherAppsInfoModel) {
        b bVar = otherAppsInfoModel.item;
        this.f12487d.k(g(), true);
        if (bVar instanceof b0) {
            i5.c.f(this.f12484a, "com.cvinfo.filemanager");
            this.f12487d.l(c(), 1);
            setVisibility(8);
        } else if (bVar instanceof c0) {
            i5.c.f(this.f12484a, "selfie.photo.editor");
            this.f12487d.l(c(), 1);
            setVisibility(8);
        }
        setVisibility(8);
    }

    public void e() {
        setVisibility(8);
        this.f12487d.l(b(), this.f12487d.f(b(), 1) + 1);
        this.f12487d.l(c(), 1);
    }

    public String g() {
        return getPrefixKey() + "_never_remind_key";
    }

    public abstract b getInstanceOf();

    public abstract String getPrefixKey();

    public abstract ArrayList<AppInfoViewPagerModel> getViewPagerItemInfoList();

    public void h() {
        final int size = getViewPagerItemInfoList().size();
        Handler handler = new Handler();
        Runnable runnable = new Runnable() { // from class: com.cv.docscanner.views.guide.a
            @Override // java.lang.Runnable
            public final void run() {
                b.this.f(size);
            }
        };
        i();
        if (this.f12488e == null) {
            Timer timer = new Timer();
            this.f12488e = timer;
            timer.schedule(new a(handler, runnable), 1500L, CrashConfig.DEFAULT_ANR_WATCHDOG_INTERVAL);
        }
    }

    public void i() {
        Timer timer = this.f12488e;
        if (timer != null) {
            timer.cancel();
            this.f12488e = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        try {
            h();
        } catch (Exception unused) {
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        i();
    }

    @Override // u5.a
    public void onPause() {
        i();
    }

    @Override // u5.a
    public void onResume() {
        try {
            h();
        } catch (Exception unused) {
        }
    }
}
