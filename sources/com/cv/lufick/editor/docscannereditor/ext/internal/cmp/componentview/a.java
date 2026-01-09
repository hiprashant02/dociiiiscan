package com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import com.cv.lufick.common.misc.ExportModeEnum;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.abstractview.c;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.e;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.m;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.n;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.greenrobot.eventbus.ThreadMode;
import to.l;
import u6.e0;
import u6.l0;
import u6.m0;
import u6.n;
/* compiled from: AndroidBaseSurfaceView.java */
/* loaded from: classes2.dex */
public class a extends c {

    /* renamed from: d  reason: collision with root package name */
    private Paint f14134d;

    /* renamed from: e  reason: collision with root package name */
    private int f14135e;

    /* renamed from: f  reason: collision with root package name */
    private SparseArray<v7.b> f14136f;

    /* renamed from: g  reason: collision with root package name */
    private volatile boolean f14137g;

    /* renamed from: h  reason: collision with root package name */
    private volatile boolean f14138h;

    /* renamed from: i  reason: collision with root package name */
    private n f14139i;

    /* renamed from: j  reason: collision with root package name */
    private m f14140j;

    /* renamed from: k  reason: collision with root package name */
    private e f14141k;

    /* renamed from: l  reason: collision with root package name */
    private t7.c f14142l;

    /* renamed from: m  reason: collision with root package name */
    private Rect f14143m;

    /* renamed from: n  reason: collision with root package name */
    private g7.b f14144n;

    /* renamed from: o  reason: collision with root package name */
    private ArrayList<v7.b> f14145o;

    /* renamed from: p  reason: collision with root package name */
    private int[] f14146p;

    /* renamed from: q  reason: collision with root package name */
    private ArrayList<Integer> f14147q;

    /* renamed from: r  reason: collision with root package name */
    private final Runnable f14148r;

    /* renamed from: s  reason: collision with root package name */
    private Rect f14149s;

    /* renamed from: t  reason: collision with root package name */
    private FrameLayout.LayoutParams f14150t;

    /* renamed from: u  reason: collision with root package name */
    private boolean f14151u;

    /* compiled from: AndroidBaseSurfaceView.java */
    /* renamed from: com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    class RunnableC0287a implements Runnable {
        RunnableC0287a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.k();
        }
    }

    public a(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void d() {
        int i10;
        v7.b layer;
        View g10;
        List<m.e> p10 = this.f14140j.p();
        this.f14146p = new int[p10.size() + 1];
        for (int i11 = 0; i11 < p10.size(); i11++) {
            if (p10.size() > i11 && (layer = p10.get(i11).getLayer()) != null) {
                if (layer instanceof View) {
                    g10 = (View) layer;
                } else {
                    g10 = layer.g(getContext());
                }
                i10 = indexOfChild(g10);
                if (i10 > -1) {
                    this.f14146p[i11] = i10;
                }
            }
            i10 = 0;
            this.f14146p[i11] = i10;
        }
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.abstractview.c
    public void a(com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.b bVar) {
        super.a(bVar);
        this.f14139i = (n) bVar.g(n.class);
        this.f14140j = (m) bVar.g(m.class);
        this.f14141k = (e) bVar.e(e.class);
        this.f14142l = (t7.c) bVar.g(t7.c.class);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        this.f14150t = layoutParams;
        layoutParams.setMargins(0, 0, 0, 0);
        this.f14144n = this.f14139i.F();
    }

    @Override // android.view.ViewGroup
    @Deprecated
    public final void addView(View view) {
        h();
        super.addView(view);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.abstractview.c
    public void b(com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.b bVar) {
        super.b(bVar);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    @Deprecated
    public final void bringChildToFront(View view) {
        super.bringChildToFront(view);
    }

    protected void c(v7.b bVar) {
        if (bVar != null) {
            bVar.setLayerContainerCallback(this);
            bVar.setTransformation(this.f14144n);
            bVar.setImageRect(this.f14143m);
            View g10 = bVar.g(getContext());
            if (g10 != null) {
                try {
                    if (g10.getParent() instanceof ViewGroup) {
                        ((ViewGroup) g10.getParent()).removeView(g10);
                    }
                } catch (Exception e10) {
                    o6.a.h(e10);
                }
                try {
                    super.addView(g10, this.f14150t);
                } catch (IllegalStateException e11) {
                    o6.a.h(e11);
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        try {
            super.dispatchDraw(canvas);
        } catch (Exception e10) {
            o6.a.h(e10);
        }
        Iterator<b> it2 = this.f14164b.G().iterator();
        while (it2.hasNext()) {
            it2.next().i(canvas);
        }
    }

    public Bitmap e(ExportModeEnum exportModeEnum) {
        return this.f14140j.m(exportModeEnum);
    }

    public boolean f(l7.c cVar) {
        v7.b bVar;
        if (cVar.l()) {
            this.f14139i.O();
        }
        if (!isEnabled()) {
            return true;
        }
        if (cVar.n()) {
            this.f14164b.Q();
        } else if (cVar.o()) {
            this.f14164b.P();
        }
        m.e z10 = this.f14140j.z();
        v7.b bVar2 = null;
        if (cVar.l()) {
            if (z10 != null) {
                bVar = z10.c0(getContext());
            } else {
                bVar = null;
            }
            if (bVar != null && z10.q()) {
                bVar.d(cVar);
                return true;
            }
        }
        if (cVar.k()) {
            List<m.e> p10 = this.f14140j.p();
            for (int size = p10.size() - 1; size >= 0; size--) {
                m.e eVar = p10.get(size);
                if (eVar.c0(getContext()).f(cVar)) {
                    this.f14140j.B(eVar);
                    return true;
                }
            }
            this.f14140j.B(null);
            return true;
        }
        if (z10 != null) {
            bVar2 = z10.c0(getContext());
        }
        if (bVar2 != null ? !bVar2.b(cVar) : true) {
            Iterator<v7.b> it2 = getLayers().iterator();
            while (it2.hasNext()) {
                it2.next().b(cVar);
            }
        }
        return true;
    }

    public void g() {
        this.f14144n = this.f14139i.F();
        v7.b bVar = (v7.b) getChildAt(1);
        if (bVar != null) {
            bVar.setTransformation(this.f14144n);
        }
        Iterator<v7.b> it2 = getLayers().iterator();
        while (it2.hasNext()) {
            it2.next().setTransformation(this.f14144n);
        }
    }

    @Override // android.view.ViewGroup
    protected int getChildDrawingOrder(int i10, int i11) {
        int[] iArr = this.f14146p;
        if (iArr.length > i11) {
            return iArr[i11];
        }
        return 0;
    }

    public ArrayList<v7.b> getLayers() {
        return this.f14145o;
    }

    public void h() {
        this.f14145o.clear();
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            View childAt = getChildAt(i10);
            if (childAt instanceof v7.b) {
                this.f14145o.add((v7.b) childAt);
            }
        }
    }

    protected void i() {
        List<m.e> p10 = this.f14140j.p();
        ArrayList<v7.b> layers = getLayers();
        HashMap hashMap = new HashMap();
        for (m.e eVar : p10) {
            v7.b c02 = eVar.c0(getContext());
            hashMap.put(c02, eVar);
            if (!layers.contains(c02)) {
                c(c02);
            }
        }
        Iterator<v7.b> it2 = layers.iterator();
        while (it2.hasNext()) {
            v7.b next = it2.next();
            if (!hashMap.containsKey(next)) {
                j(next);
            }
        }
        d();
        h();
        invalidate();
    }

    @Override // android.view.View
    public void invalidate() {
        super.invalidate();
    }

    protected void j(v7.b bVar) {
        if (bVar != null) {
            super.removeView(bVar.g(getContext()));
            int indexOfValue = this.f14136f.indexOfValue(bVar);
            if (indexOfValue >= 0) {
                this.f14136f.removeAt(indexOfValue);
            }
        }
    }

    public void k() {
        int keyAt;
        this.f14147q.clear();
        Iterator<v7.b> it2 = getLayers().iterator();
        while (it2.hasNext()) {
            v7.b next = it2.next();
            if (next.c()) {
                int indexOfValue = this.f14136f.indexOfValue(next);
                if (indexOfValue == -1) {
                    keyAt = this.f14135e;
                    this.f14135e = keyAt + 1;
                    this.f14136f.put(keyAt, next);
                } else {
                    keyAt = this.f14136f.keyAt(indexOfValue);
                }
                this.f14147q.add(Integer.valueOf(keyAt));
            }
        }
        if (this.f14147q.size() > 0) {
            Integer[] numArr = (Integer[]) this.f14147q.toArray(new Integer[this.f14147q.size()]);
            return;
        }
        this.f14138h = false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.abstractview.c, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @l(sticky = true, threadMode = ThreadMode.MAIN)
    public void onMassageEvent(l0 l0Var) {
        g();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.View
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        this.f14149s.set(0, 0, i10, i11);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        l7.c q10 = l7.c.q(motionEvent, this.f14144n.a());
        boolean f10 = f(q10);
        q10.s();
        return f10;
    }

    protected void setImageRect(n nVar) {
        if (nVar.A() == null) {
            return;
        }
        this.f14143m = nVar.A();
        Iterator<v7.b> it2 = getLayers().iterator();
        while (it2.hasNext()) {
            it2.next().setImageRect(this.f14143m);
        }
        i();
    }

    public a(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f14135e = 0;
        this.f14137g = false;
        this.f14138h = false;
        this.f14143m = new Rect();
        this.f14144n = new g7.b();
        this.f14145o = new ArrayList<>(5);
        this.f14146p = new int[0];
        this.f14147q = new ArrayList<>();
        this.f14148r = new RunnableC0287a();
        this.f14149s = new Rect();
        this.f14151u = false;
        this.f14136f = new SparseArray<>();
        setChildrenDrawingOrderEnabled(true);
        super.addView(new ViewStub(getContext()), 0);
        Paint paint = new Paint();
        this.f14134d = paint;
        paint.setColor(-1);
        this.f14134d.setTextSize(this.f14165c * 12.0f);
    }

    @l(sticky = true, threadMode = ThreadMode.MAIN)
    public void onMassageEvent(e0 e0Var) {
        setImageRect((n) this.f14164b.getStateModel(n.class));
    }

    @Override // android.view.ViewGroup
    @Deprecated
    public final void addView(View view, int i10) {
        h();
        super.addView(view, i10);
    }

    @l(sticky = true)
    public void onMassageEvent(n.b bVar) {
        if (this.f14143m.width() == 0 && this.f14143m.height() == 0) {
            return;
        }
        i();
    }

    @Override // android.view.ViewGroup
    @Deprecated
    public final void addView(View view, int i10, int i11) {
        h();
        super.addView(view, i10, i11);
    }

    @l(sticky = true, threadMode = ThreadMode.MAIN)
    public void onMassageEvent(m0 m0Var) {
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    @Deprecated
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        h();
        super.addView(view, layoutParams);
    }

    @Override // android.view.ViewGroup
    @Deprecated
    public final void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        h();
        try {
            super.addView(view, i10, layoutParams);
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }
}
