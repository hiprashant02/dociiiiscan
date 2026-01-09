package com.inmobi.media;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import com.box.androidsdk.content.models.BoxEvent;
import com.iab.omid.library.inmobi.adsession.FriendlyObstructionPurpose;
import com.inmobi.media.E8;
import java.util.HashMap;
import java.util.Map;
/* loaded from: classes4.dex */
public final class E8 extends FrameLayout {

    /* renamed from: a  reason: collision with root package name */
    public final String f21451a;

    /* renamed from: b  reason: collision with root package name */
    public A8 f21452b;

    /* renamed from: c  reason: collision with root package name */
    public final D8 f21453c;

    /* renamed from: d  reason: collision with root package name */
    public L8 f21454d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f21455e;

    /* renamed from: f  reason: collision with root package name */
    public final C1083t3 f21456f;

    /* renamed from: g  reason: collision with root package name */
    public final C1083t3 f21457g;

    /* renamed from: h  reason: collision with root package name */
    public final ProgressBar f21458h;

    /* renamed from: i  reason: collision with root package name */
    public final RelativeLayout f21459i;

    /* renamed from: j  reason: collision with root package name */
    public boolean f21460j;

    /* renamed from: k  reason: collision with root package name */
    public final float f21461k;

    /* renamed from: l  reason: collision with root package name */
    public final View.OnClickListener f21462l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E8(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        kotlin.jvm.internal.r.g(context, "context");
        this.f21451a = E8.class.getSimpleName();
        this.f21461k = N3.d().f21783c;
        RelativeLayout relativeLayout = new RelativeLayout(context);
        this.f21459i = relativeLayout;
        this.f21456f = new C1083t3(context, (byte) 9, null);
        this.f21457g = new C1083t3(context, (byte) 10, null);
        ProgressBar progressBar = new ProgressBar(context, null, 16842872);
        this.f21458h = progressBar;
        progressBar.setScaleY(0.8f);
        addView(relativeLayout, new RelativeLayout.LayoutParams(-1, -1));
        relativeLayout.setPadding(0, 0, 0, 0);
        a();
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(12, -1);
        float f10 = N3.d().f21783c;
        layoutParams.setMargins(0, (int) ((-6) * f10), 0, (int) ((-8) * f10));
        Drawable progressDrawable = progressBar.getProgressDrawable();
        LayerDrawable layerDrawable = progressDrawable instanceof LayerDrawable ? (LayerDrawable) progressDrawable : null;
        if (layerDrawable != null) {
            Drawable drawable = layerDrawable.getDrawable(0);
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            drawable.setColorFilter(new PorterDuffColorFilter(-1, mode));
            layerDrawable.getDrawable(2).setColorFilter(new PorterDuffColorFilter(-327674, mode));
        }
        relativeLayout.addView(progressBar, layoutParams);
        this.f21453c = new D8(this);
        this.f21462l = new View.OnClickListener() { // from class: af.w
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                E8.a(E8.this, view);
            }
        };
    }

    public final void a() {
        int i10 = (int) (30 * this.f21461k);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(i10, i10);
        layoutParams.addRule(9, -1);
        layoutParams.addRule(12, -1);
        this.f21459i.addView(this.f21456f, layoutParams);
        this.f21456f.setOnClickListener(this.f21462l);
    }

    public final void b() {
        int i10 = (int) (30 * this.f21461k);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(i10, i10);
        layoutParams.addRule(9, -1);
        layoutParams.addRule(12, -1);
        this.f21459i.addView(this.f21457g, layoutParams);
        this.f21457g.setOnClickListener(this.f21462l);
    }

    public final void c() {
        if (this.f21455e) {
            try {
                D8 d82 = this.f21453c;
                if (d82 != null) {
                    d82.removeMessages(2);
                }
                setVisibility(8);
            } catch (IllegalArgumentException e10) {
                String TAG = this.f21451a;
                kotlin.jvm.internal.r.f(TAG, "TAG");
                C1127w5 c1127w5 = C1127w5.f23075a;
                C0846d2 event = new C0846d2(e10);
                kotlin.jvm.internal.r.g(event, "event");
                C1127w5.f23078d.a(event);
            }
            this.f21455e = false;
        }
    }

    public final void d() {
        Object obj;
        int i10;
        if (!this.f21455e) {
            L8 l82 = this.f21454d;
            if (l82 != null) {
                int currentPosition = l82.getCurrentPosition();
                int duration = l82.getDuration();
                if (duration != 0) {
                    this.f21458h.setProgress((currentPosition * 100) / duration);
                }
            }
            this.f21455e = true;
            L8 l83 = this.f21454d;
            C8 c82 = null;
            if (l83 != null) {
                obj = l83.getTag();
            } else {
                obj = null;
            }
            if (obj instanceof C8) {
                c82 = (C8) obj;
            }
            if (c82 != null) {
                C1083t3 c1083t3 = this.f21456f;
                int i11 = 4;
                if (c82.A) {
                    i10 = 0;
                } else {
                    i10 = 4;
                }
                c1083t3.setVisibility(i10);
                ProgressBar progressBar = this.f21458h;
                if (c82.C) {
                    i11 = 0;
                }
                progressBar.setVisibility(i11);
            }
            setVisibility(0);
        }
        D8 d82 = this.f21453c;
        if (d82 != null) {
            d82.sendEmptyMessage(2);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent event) {
        boolean z10;
        L8 l82;
        L8 l83;
        kotlin.jvm.internal.r.g(event, "event");
        int keyCode = event.getKeyCode();
        if (event.getRepeatCount() == 0 && event.getAction() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (keyCode != 24 && keyCode != 25 && keyCode != 27) {
            if (keyCode != 62 && keyCode != 79) {
                if (keyCode != 164) {
                    if (keyCode != 85) {
                        if (keyCode != 86) {
                            if (keyCode != 126) {
                                if (keyCode != 127) {
                                    d();
                                    return super.dispatchKeyEvent(event);
                                }
                            } else {
                                if (z10 && (l83 = this.f21454d) != null && !l83.isPlaying()) {
                                    L8 l84 = this.f21454d;
                                    if (l84 != null) {
                                        l84.start();
                                    }
                                    d();
                                }
                                return true;
                            }
                        }
                        if (z10 && (l82 = this.f21454d) != null && l82.isPlaying()) {
                            L8 l85 = this.f21454d;
                            if (l85 != null) {
                                l85.pause();
                            }
                            d();
                        }
                        return true;
                    }
                }
            }
            if (z10) {
                L8 l86 = this.f21454d;
                if (l86 != null) {
                    if (l86.isPlaying()) {
                        l86.pause();
                    } else {
                        l86.start();
                    }
                }
                d();
            }
            return true;
        }
        return super.dispatchKeyEvent(event);
    }

    public final Map<View, FriendlyObstructionPurpose> getFriendlyViews() {
        HashMap i10;
        ProgressBar progressBar = this.f21458h;
        FriendlyObstructionPurpose friendlyObstructionPurpose = FriendlyObstructionPurpose.VIDEO_CONTROLS;
        i10 = yj.m0.i(xj.u.a(progressBar, friendlyObstructionPurpose), xj.u.a(this.f21456f, friendlyObstructionPurpose), xj.u.a(this.f21457g, friendlyObstructionPurpose));
        return i10;
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent event) {
        kotlin.jvm.internal.r.g(event, "event");
        super.onInitializeAccessibilityEvent(event);
        event.setClassName(E8.class.getName());
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo info) {
        kotlin.jvm.internal.r.g(info, "info");
        super.onInitializeAccessibilityNodeInfo(info);
        info.setClassName(E8.class.getName());
    }

    @Override // android.view.View
    public final boolean onTrackballEvent(MotionEvent ev) {
        kotlin.jvm.internal.r.g(ev, "ev");
        L8 l82 = this.f21454d;
        if (l82 != null && l82.a()) {
            if (this.f21455e) {
                c();
                return false;
            }
            d();
            return false;
        }
        return false;
    }

    public final void setMediaPlayer(L8 videoView) {
        Object obj;
        kotlin.jvm.internal.r.g(videoView, "videoView");
        this.f21454d = videoView;
        C8 c82 = null;
        if (videoView != null) {
            obj = videoView.getTag();
        } else {
            obj = null;
        }
        if (obj instanceof C8) {
            c82 = (C8) obj;
        }
        if (c82 != null && c82.A && !c82.c()) {
            this.f21460j = true;
            this.f21459i.removeView(this.f21457g);
            this.f21459i.removeView(this.f21456f);
            b();
        }
    }

    public final void setVideoAd(A8 a82) {
        this.f21452b = a82;
    }

    public static final void a(E8 this$0, View view) {
        A8 a82;
        A8 a83;
        kotlin.jvm.internal.r.g(this$0, "this$0");
        L8 l82 = this$0.f21454d;
        if (l82 != null) {
            Object tag = l82.getTag();
            C8 c82 = tag instanceof C8 ? (C8) tag : null;
            if (this$0.f21460j) {
                L8 l83 = this$0.f21454d;
                if (l83 != null) {
                    l83.k();
                }
                this$0.f21460j = false;
                this$0.f21459i.removeView(this$0.f21457g);
                this$0.f21459i.removeView(this$0.f21456f);
                this$0.a();
                if (c82 == null || (a83 = this$0.f21452b) == null) {
                    return;
                }
                try {
                    a83.i(c82);
                    c82.f21359z = true;
                    return;
                } catch (Exception e10) {
                    String TAG = this$0.f21451a;
                    kotlin.jvm.internal.r.f(TAG, "TAG");
                    C1127w5 c1127w5 = C1127w5.f23075a;
                    C1127w5.f23078d.a(AbstractC0834c5.a(e10, BoxEvent.TYPE));
                    return;
                }
            }
            L8 l84 = this$0.f21454d;
            if (l84 != null) {
                l84.c();
            }
            this$0.f21460j = true;
            this$0.f21459i.removeView(this$0.f21456f);
            this$0.f21459i.removeView(this$0.f21457g);
            this$0.b();
            if (c82 == null || (a82 = this$0.f21452b) == null) {
                return;
            }
            try {
                a82.e(c82);
                c82.f21359z = false;
            } catch (Exception e11) {
                String TAG2 = this$0.f21451a;
                kotlin.jvm.internal.r.f(TAG2, "TAG");
                C1127w5 c1127w52 = C1127w5.f23075a;
                C1127w5.f23078d.a(AbstractC0834c5.a(e11, BoxEvent.TYPE));
            }
        }
    }
}
