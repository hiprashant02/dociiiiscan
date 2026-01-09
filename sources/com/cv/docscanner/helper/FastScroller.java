package com.cv.docscanner.helper;

import android.content.Context;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.cv.docscanner.R;
import com.cv.lufick.common.helper.w4;
import g5.k5;
import g5.l5;
import g5.m5;
import java.util.Timer;
import java.util.TimerTask;
import org.opencv.android.LoaderCallbackInterface;
/* loaded from: classes2.dex */
public class FastScroller extends FrameLayout {

    /* renamed from: a */
    private View f12159a;

    /* renamed from: b */
    private ImageView f12160b;

    /* renamed from: c */
    private RecyclerView f12161c;

    /* renamed from: d */
    private final c f12162d;

    /* renamed from: e */
    boolean f12163e;

    /* renamed from: f */
    int f12164f;

    /* renamed from: g */
    Timer f12165g;

    /* renamed from: h */
    final long f12166h;

    /* renamed from: i */
    final long f12167i;

    /* renamed from: j */
    boolean f12168j;

    /* renamed from: k */
    boolean f12169k;

    /* renamed from: l */
    int f12170l;

    /* loaded from: classes2.dex */
    public class a extends TimerTask {

        /* renamed from: a */
        final /* synthetic */ Handler f12171a;

        /* renamed from: b */
        final /* synthetic */ Runnable f12172b;

        a(Handler handler, Runnable runnable) {
            FastScroller.this = r1;
            this.f12171a = handler;
            this.f12172b = runnable;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            this.f12171a.post(this.f12172b);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class b implements ViewGroup.OnHierarchyChangeListener {
        b() {
            FastScroller.this = r1;
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewAdded(View view, View view2) {
            FastScroller.this.k();
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewRemoved(View view, View view2) {
            FastScroller.this.k();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class c extends RecyclerView.t {
        /* synthetic */ c(FastScroller fastScroller, a aVar) {
            this();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.t
        public void a(RecyclerView recyclerView, int i10) {
            if (i10 == 0 && !FastScroller.this.f12160b.isPressed()) {
                FastScroller.this.i();
                return;
            }
            Timer timer = FastScroller.this.f12165g;
            if (timer != null) {
                timer.cancel();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.t
        public void b(RecyclerView recyclerView, int i10, int i11) {
            if (FastScroller.this.f12160b != null) {
                FastScroller fastScroller = FastScroller.this;
                if (!fastScroller.f12163e) {
                    if (fastScroller.f12168j) {
                        fastScroller.f12168j = false;
                        return;
                    }
                    fastScroller.setVisibility(0);
                    FastScroller.this.q();
                }
            }
        }

        private c() {
            FastScroller.this = r1;
        }
    }

    public FastScroller(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f12163e = false;
        this.f12164f = 1;
        this.f12166h = 1000L;
        this.f12167i = 1000L;
        this.f12168j = true;
        this.f12170l = -1;
        this.f12162d = new c(this, null);
        j(context);
    }

    private float g() {
        View childAt = this.f12161c.getChildAt(0);
        View childAt2 = this.f12161c.getChildAt(1);
        if (childAt2 != null && childAt2.getHeight() > childAt.getHeight()) {
            childAt = childAt2;
        }
        this.f12160b.setVisibility(0);
        if (childAt != null && this.f12161c != null) {
            return (((this.f12161c.j0(childAt) / this.f12164f) * childAt.getHeight()) - childAt.getTop()) / (((childAt.getHeight() / this.f12164f) * this.f12161c.getAdapter().getItemCount()) - getHeightMinusPadding());
        }
        return -1.0f;
    }

    private int getHeightMinusPadding() {
        return (getHeight() - getPaddingBottom()) - getPaddingTop();
    }

    private float h(MotionEvent motionEvent) {
        return (motionEvent.getRawY() - w4.P0(this.f12160b)) / (getHeightMinusPadding() - this.f12160b.getHeight());
    }

    public void i() {
        Timer timer = this.f12165g;
        if (timer != null) {
            timer.cancel();
        }
        this.f12165g = new Timer();
        Handler handler = new Handler();
        m5 m5Var = new m5(this);
        Timer timer2 = this.f12165g;
        if (timer2 != null) {
            timer2.schedule(new a(handler, m5Var), 1000L, 1000L);
        }
    }

    private void j(Context context) {
        setClipChildren(false);
        View.inflate(context, R.layout.fastscroller, this);
        this.f12160b = (ImageView) findViewById(R.id.scroll_handle);
        this.f12159a = findViewById(R.id.scroll_bar);
        this.f12160b.setEnabled(true);
        this.f12160b.setVisibility(8);
        this.f12159a.setVisibility(8);
        this.f12159a.setOnTouchListener(new k5(this));
        this.f12160b.setOnTouchListener(new l5(this));
        o();
        setVisibility(0);
    }

    public void k() {
        if (this.f12161c.getAdapter() != null && this.f12161c.getAdapter().getItemCount() != 0 && this.f12161c.getChildAt(0) != null) {
            setVisibility(0);
        } else {
            setVisibility(4);
        }
    }

    public /* synthetic */ void l() {
        Timer timer;
        if (this.f12160b.isPressed() && (timer = this.f12165g) != null) {
            timer.cancel();
        }
        Timer timer2 = this.f12165g;
        if (timer2 != null) {
            timer2.cancel();
            this.f12160b.setVisibility(8);
            this.f12159a.setVisibility(8);
        }
    }

    public /* synthetic */ boolean m(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0 && motionEvent.getAction() != 2) {
            this.f12163e = false;
            this.f12160b.setPressed(false);
            i();
        } else {
            if (this.f12160b.getVisibility() != 0) {
                this.f12160b.setVisibility(0);
            }
            this.f12160b.setPressed(true);
            float h10 = h(motionEvent);
            setHandlePosition1(h10);
            this.f12163e = true;
            setRecyclerViewPosition(h10);
        }
        return true;
    }

    public /* synthetic */ boolean n(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.f12159a.setVisibility(0);
            Timer timer = this.f12165g;
            if (timer != null) {
                timer.cancel();
            }
        } else {
            this.f12159a.setVisibility(8);
        }
        return false;
    }

    private void setHandlePosition1(float f10) {
        this.f12160b.setY(w4.N0(0.0f, getHeightMinusPadding() - this.f12160b.getHeight(), f10 * (getHeightMinusPadding() - this.f12160b.getHeight())));
    }

    private void setRecyclerViewPosition(float f10) {
        RecyclerView recyclerView = this.f12161c;
        if (recyclerView != null) {
            int itemCount = recyclerView.getAdapter().getItemCount();
            this.f12161c.t1((int) w4.N0(0.0f, itemCount - 1, (int) (f10 * itemCount)));
        }
    }

    public void o() {
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(View.EMPTY_STATE_SET, new InsetDrawable(androidx.core.content.b.getDrawable(getContext(), R.drawable.gallery_custom_scroll_view_new), 0, 0, 0, 0));
        stateListDrawable.setAlpha(LoaderCallbackInterface.INIT_FAILED);
        this.f12160b.setImageDrawable(stateListDrawable);
    }

    public void p(RecyclerView recyclerView, int i10) {
        this.f12161c = recyclerView;
        this.f12164f = i10;
        this.f12159a.setVisibility(8);
        recyclerView.l(this.f12162d);
        k();
        recyclerView.setOnHierarchyChangeListener(new b());
    }

    void q() {
        setHandlePosition1(g());
    }

    public void setFavouriteFrag(boolean z10) {
        this.f12169k = z10;
    }
}
