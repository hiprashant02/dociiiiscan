package com.cv.lufick.common.ViewTypeModels;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.viewpager.widget.ViewPager;
import java.lang.ref.WeakReference;
/* loaded from: classes2.dex */
public class AutoScrollViewPager extends ViewPager {

    /* renamed from: j0  reason: collision with root package name */
    private long f13190j0;

    /* renamed from: k0  reason: collision with root package name */
    private boolean f13191k0;

    /* renamed from: l0  reason: collision with root package name */
    private boolean f13192l0;

    /* renamed from: m0  reason: collision with root package name */
    private Handler f13193m0;

    /* renamed from: n0  reason: collision with root package name */
    private boolean f13194n0;

    /* renamed from: o0  reason: collision with root package name */
    private boolean f13195o0;

    /* renamed from: p0  reason: collision with root package name */
    b f13196p0;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class a extends Handler {

        /* renamed from: a  reason: collision with root package name */
        private final WeakReference<AutoScrollViewPager> f13197a;

        public a(AutoScrollViewPager autoScrollViewPager) {
            this.f13197a = new WeakReference<>(autoScrollViewPager);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            AutoScrollViewPager autoScrollViewPager;
            super.handleMessage(message);
            if (message.what == 0 && (autoScrollViewPager = this.f13197a.get()) != null) {
                autoScrollViewPager.U();
                autoScrollViewPager.V(autoScrollViewPager.f13190j0);
            }
        }
    }

    /* loaded from: classes2.dex */
    public interface b {
        void onCancel();

        void onTouch();
    }

    public AutoScrollViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f13190j0 = 3000L;
        this.f13191k0 = true;
        this.f13192l0 = true;
        this.f13194n0 = false;
        this.f13195o0 = false;
        T();
    }

    private void T() {
        this.f13193m0 = new a(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void V(long j10) {
        this.f13193m0.removeMessages(0);
        this.f13193m0.sendEmptyMessageDelayed(0, j10);
    }

    public void U() {
        int count;
        androidx.viewpager.widget.a adapter = getAdapter();
        int currentItem = getCurrentItem();
        if (adapter != null && (count = adapter.getCount()) > 1) {
            int i10 = currentItem + 1;
            if (i10 < 0) {
                if (this.f13191k0) {
                    M(count - 1, true);
                }
            } else if (i10 == count) {
                if (this.f13191k0) {
                    M(0, true);
                }
            } else {
                M(i10, true);
            }
        }
    }

    public void W() {
        this.f13194n0 = true;
        V(this.f13190j0);
    }

    public void X() {
        this.f13194n0 = false;
        this.f13193m0.removeMessages(0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        b bVar;
        int actionMasked = motionEvent.getActionMasked();
        if (this.f13192l0) {
            if (actionMasked == 0 && this.f13194n0) {
                this.f13195o0 = true;
                X();
            } else if ((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) && this.f13195o0) {
                W();
            }
        }
        if (motionEvent.getAction() == 0) {
            b bVar2 = this.f13196p0;
            if (bVar2 != null) {
                bVar2.onTouch();
            }
        } else if ((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) && (bVar = this.f13196p0) != null) {
            bVar.onCancel();
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public long getInterval() {
        return this.f13190j0;
    }

    public void setCycle(boolean z10) {
        this.f13191k0 = z10;
    }

    public void setInterval(long j10) {
        this.f13190j0 = j10;
    }

    public void setOnTouchUpDownListener(b bVar) {
        this.f13196p0 = bVar;
    }

    public void setStopScrollWhenTouch(boolean z10) {
        this.f13192l0 = z10;
    }
}
