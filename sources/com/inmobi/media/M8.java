package com.inmobi.media;

import android.content.Context;
import android.graphics.Bitmap;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
/* loaded from: classes4.dex */
public final class M8 extends RelativeLayout {

    /* renamed from: a  reason: collision with root package name */
    public final String f21712a;

    /* renamed from: b  reason: collision with root package name */
    public L8 f21713b;

    /* renamed from: c  reason: collision with root package name */
    public ImageView f21714c;

    /* renamed from: d  reason: collision with root package name */
    public ProgressBar f21715d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public M8(Context context) {
        super(context);
        kotlin.jvm.internal.r.g(context, "context");
        this.f21712a = M8.class.getSimpleName();
        Context context2 = getContext();
        kotlin.jvm.internal.r.f(context2, "getContext(...)");
        setVideoView(new L8(context2));
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(13);
        addView(getVideoView(), layoutParams);
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        imageView.setVisibility(8);
        setPosterImage(imageView);
        addView(getPosterImage(), layoutParams);
        ProgressBar progressBar = new ProgressBar(getContext());
        progressBar.setVisibility(8);
        setProgressBar(progressBar);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(13);
        addView(getProgressBar(), layoutParams2);
        Context context3 = getContext();
        kotlin.jvm.internal.r.f(context3, "getContext(...)");
        E8 e82 = new E8(context3, null, 0);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams3.addRule(13);
        getVideoView().setMediaController(e82);
        addView(e82, layoutParams3);
    }

    public final ImageView getPosterImage() {
        ImageView imageView = this.f21714c;
        if (imageView != null) {
            return imageView;
        }
        kotlin.jvm.internal.r.x("posterImage");
        return null;
    }

    public final ProgressBar getProgressBar() {
        ProgressBar progressBar = this.f21715d;
        if (progressBar != null) {
            return progressBar;
        }
        kotlin.jvm.internal.r.x("progressBar");
        return null;
    }

    public final L8 getVideoView() {
        L8 l82 = this.f21713b;
        if (l82 != null) {
            return l82;
        }
        kotlin.jvm.internal.r.x("videoView");
        return null;
    }

    public final void setPosterImage(ImageView imageView) {
        kotlin.jvm.internal.r.g(imageView, "<set-?>");
        this.f21714c = imageView;
    }

    public final void setProgressBar(ProgressBar progressBar) {
        kotlin.jvm.internal.r.g(progressBar, "<set-?>");
        this.f21715d = progressBar;
    }

    public final void setVideoView(L8 l82) {
        kotlin.jvm.internal.r.g(l82, "<set-?>");
        this.f21713b = l82;
    }

    public final void setPosterImage(Bitmap bitmap) {
        getPosterImage().setImageBitmap(bitmap);
    }
}
