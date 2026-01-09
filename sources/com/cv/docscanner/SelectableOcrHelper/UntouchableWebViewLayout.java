package com.cv.docscanner.SelectableOcrHelper;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.webkit.WebView;
/* loaded from: classes.dex */
public class UntouchableWebViewLayout extends WebView {

    /* renamed from: a  reason: collision with root package name */
    private boolean f11047a;

    public UntouchableWebViewLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f11047a = false;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return !this.f11047a;
    }

    @Override // android.webkit.WebView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.f11047a && super.onTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    @Override // android.view.View
    public boolean overScrollBy(int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, boolean z10) {
        return false;
    }

    public void setTouchable(boolean z10) {
        this.f11047a = z10;
    }

    @Override // android.webkit.WebView, android.view.View
    public void computeScroll() {
    }

    @Override // android.view.View
    public void scrollTo(int i10, int i11) {
    }
}
