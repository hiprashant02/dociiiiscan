package com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.cv.docscanner.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.greenrobot.eventbus.ThreadMode;
import u6.d0;
/* compiled from: DocPolygonView.java */
/* loaded from: classes2.dex */
public class h extends com.cv.lufick.editor.docscannereditor.ext.internal.cmp.surfaceabstract.a {

    /* renamed from: h  reason: collision with root package name */
    protected Context f14649h;

    /* renamed from: i  reason: collision with root package name */
    private Paint f14650i;

    /* renamed from: j  reason: collision with root package name */
    private ImageView f14651j;

    /* renamed from: k  reason: collision with root package name */
    private ImageView f14652k;

    /* renamed from: l  reason: collision with root package name */
    private ImageView f14653l;

    /* renamed from: m  reason: collision with root package name */
    private ImageView f14654m;

    /* renamed from: n  reason: collision with root package name */
    private ImageView f14655n;

    /* renamed from: o  reason: collision with root package name */
    private ImageView f14656o;

    /* renamed from: p  reason: collision with root package name */
    private ImageView f14657p;

    /* renamed from: q  reason: collision with root package name */
    private ImageView f14658q;

    /* renamed from: r  reason: collision with root package name */
    private h f14659r;

    /* renamed from: s  reason: collision with root package name */
    protected n f14660s;

    /* renamed from: t  reason: collision with root package name */
    g f14661t;

    /* renamed from: u  reason: collision with root package name */
    e f14662u;

    /* renamed from: v  reason: collision with root package name */
    private Rect f14663v;

    /* renamed from: w  reason: collision with root package name */
    private RectF f14664w;

    /* renamed from: x  reason: collision with root package name */
    protected g7.b f14665x;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DocPolygonView.java */
    /* loaded from: classes2.dex */
    public class b implements View.OnTouchListener {

        /* renamed from: a  reason: collision with root package name */
        PointF f14666a = new PointF();

        /* renamed from: b  reason: collision with root package name */
        PointF f14667b = new PointF();

        /* renamed from: c  reason: collision with root package name */
        private ImageView f14668c;

        /* renamed from: d  reason: collision with root package name */
        private ImageView f14669d;

        b(ImageView imageView, ImageView imageView2) {
            this.f14668c = imageView;
            this.f14669d = imageView2;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            int color;
            int action = motionEvent.getAction();
            if (action != 0) {
                if (action != 1) {
                    if (action == 2) {
                        PointF pointF = new PointF(motionEvent.getX() - this.f14666a.x, motionEvent.getY() - this.f14666a.y);
                        if (Math.abs(this.f14668c.getX() - this.f14669d.getX()) > Math.abs(this.f14668c.getY() - this.f14669d.getY())) {
                            if (this.f14669d.getY() + pointF.y + view.getHeight() < h.this.f14659r.getHeight()) {
                                float y10 = this.f14669d.getY();
                                float f10 = pointF.y;
                                if (y10 + f10 > 0.0f) {
                                    view.setX((int) (this.f14667b.y + f10));
                                    this.f14667b = new PointF(view.getX(), view.getY());
                                    ImageView imageView = this.f14669d;
                                    imageView.setY((int) (imageView.getY() + pointF.y));
                                }
                            }
                            if (this.f14668c.getY() + pointF.y + view.getHeight() < h.this.f14659r.getHeight()) {
                                float y11 = this.f14668c.getY();
                                float f11 = pointF.y;
                                if (y11 + f11 > 0.0f) {
                                    view.setX((int) (this.f14667b.y + f11));
                                    this.f14667b = new PointF(view.getX(), view.getY());
                                    ImageView imageView2 = this.f14668c;
                                    imageView2.setY((int) (imageView2.getY() + pointF.y));
                                }
                            }
                        } else {
                            if (this.f14669d.getX() + pointF.x + view.getWidth() < h.this.f14659r.getWidth()) {
                                float x10 = this.f14669d.getX();
                                float f12 = pointF.x;
                                if (x10 + f12 > 0.0f) {
                                    view.setX((int) (this.f14667b.x + f12));
                                    this.f14667b = new PointF(view.getX(), view.getY());
                                    ImageView imageView3 = this.f14669d;
                                    imageView3.setX((int) (imageView3.getX() + pointF.x));
                                }
                            }
                            if (this.f14668c.getX() + pointF.x + view.getWidth() < h.this.f14659r.getWidth()) {
                                float x11 = this.f14668c.getX();
                                float f13 = pointF.x;
                                if (x11 + f13 > 0.0f) {
                                    view.setX((int) (this.f14667b.x + f13));
                                    this.f14667b = new PointF(view.getX(), view.getY());
                                    ImageView imageView4 = this.f14668c;
                                    imageView4.setX((int) (imageView4.getX() + pointF.x));
                                }
                            }
                        }
                    }
                } else {
                    h hVar = h.this;
                    if (hVar.u(hVar.getPoints())) {
                        color = androidx.core.content.b.getColor(h.this.getContext(), R.color.material_teal_500);
                    } else {
                        color = androidx.core.content.b.getColor(h.this.getContext(), R.color.orange);
                    }
                    h.this.f14650i.setColor(color);
                }
            } else {
                this.f14666a.x = motionEvent.getX();
                this.f14666a.y = motionEvent.getY();
                this.f14667b = new PointF(view.getX(), view.getY());
            }
            h.this.f14659r.invalidate();
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DocPolygonView.java */
    /* loaded from: classes2.dex */
    public class c implements View.OnTouchListener {

        /* renamed from: a  reason: collision with root package name */
        PointF f14671a;

        /* renamed from: b  reason: collision with root package name */
        PointF f14672b;

        private c() {
            this.f14671a = new PointF();
            this.f14672b = new PointF();
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            int color;
            int action = motionEvent.getAction();
            if (action != 0) {
                if (action != 1) {
                    if (action == 2) {
                        PointF pointF = new PointF(motionEvent.getX() - this.f14671a.x, motionEvent.getY() - this.f14671a.y);
                        if (this.f14672b.x + pointF.x + view.getWidth() < h.this.f14659r.getWidth() && this.f14672b.y + pointF.y + view.getHeight() < h.this.f14659r.getHeight()) {
                            PointF pointF2 = this.f14672b;
                            float f10 = pointF2.x;
                            float f11 = pointF.x;
                            if (f10 + f11 > 0.0f && pointF2.y + pointF.y > 0.0f) {
                                view.setX((int) (f10 + f11));
                                view.setY((int) (this.f14672b.y + pointF.y));
                                this.f14672b = new PointF(view.getX(), view.getY());
                            }
                        }
                    }
                } else {
                    h hVar = h.this;
                    if (hVar.u(hVar.getPoints())) {
                        color = androidx.core.content.b.getColor(h.this.getContext(), R.color.material_teal_500);
                    } else {
                        color = androidx.core.content.b.getColor(h.this.getContext(), R.color.orange);
                    }
                    h.this.f14650i.setColor(color);
                }
            } else {
                this.f14671a.x = motionEvent.getX();
                this.f14671a.y = motionEvent.getY();
                this.f14672b = new PointF(view.getX(), view.getY());
            }
            h.this.f14659r.w();
            return true;
        }
    }

    public h(Context context, g gVar) {
        super(context);
        this.f14649h = context;
        this.f14661t = gVar;
        s();
    }

    private void n(g7.c cVar, boolean z10, boolean z11) {
        float f10;
        n nVar = this.f14660s;
        if (z10) {
            f10 = nVar.p();
        } else {
            f10 = 1.0f;
        }
        nVar.i(cVar, f10, z11);
    }

    private ImageView o(int i10, int i11) {
        ImageView imageView = new ImageView(this.f14649h);
        imageView.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        imageView.setImageResource(R.drawable.circle);
        imageView.setX(i10);
        imageView.setY(i11);
        imageView.setOnTouchListener(new c());
        return imageView;
    }

    private void s() {
        this.f14665x = new g7.b();
        this.f14660s = (n) this.f14661t.getStateModel(n.class);
        this.f14662u = (e) this.f14661t.getStateModel(e.class);
        this.f14659r = this;
        this.f14651j = o(0, 0);
        this.f14652k = o(getWidth(), 0);
        this.f14653l = o(0, getHeight());
        this.f14654m = o(getWidth(), getHeight());
        ImageView o10 = o(0, getHeight() / 2);
        this.f14655n = o10;
        o10.setOnTouchListener(new b(this.f14651j, this.f14653l));
        ImageView o11 = o(0, getWidth() / 2);
        this.f14656o = o11;
        o11.setOnTouchListener(new b(this.f14651j, this.f14652k));
        ImageView o12 = o(0, getHeight() / 2);
        this.f14657p = o12;
        o12.setOnTouchListener(new b(this.f14653l, this.f14654m));
        ImageView o13 = o(0, getHeight() / 2);
        this.f14658q = o13;
        o13.setOnTouchListener(new b(this.f14652k, this.f14654m));
        m();
        t();
    }

    private void setPointsCoordinates(Map<Integer, PointF> map) {
        this.f14651j.setX(map.get(0).x);
        this.f14651j.setY(map.get(0).y);
        this.f14652k.setX(map.get(1).x);
        this.f14652k.setY(map.get(1).y);
        this.f14653l.setX(map.get(2).x);
        this.f14653l.setY(map.get(2).y);
        this.f14654m.setX(map.get(3).x);
        this.f14654m.setY(map.get(3).y);
    }

    private void t() {
        Paint paint = new Paint();
        this.f14650i = paint;
        paint.setColor(androidx.core.content.b.getColor(getContext(), R.color.md_teal_400));
        this.f14650i.setStrokeWidth(4.0f);
        this.f14650i.setAntiAlias(true);
    }

    private void x(boolean z10, boolean z11) {
        if (this.f14663v.width() > 0 && this.f14663v.height() > 0 && this.f14841g.width() > 0 && this.f14841g.height() > 0) {
            g7.c cropRect = getCropRect();
            n(cropRect, z10, false);
            cropRect.N();
            this.f14662u.E();
            n nVar = this.f14660s;
            g7.c H = nVar.H(nVar.F(), g7.c.I());
            this.f14659r.setBackgroundColor(Color.parseColor("#99000094"));
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) H.width(), (int) H.height());
            layoutParams.gravity = 17;
            this.f14659r.setLayoutParams(layoutParams);
            H.N();
        }
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.surfaceabstract.a, v7.b
    public boolean b(l7.c cVar) {
        return false;
    }

    @Override // v7.b
    public boolean f(l7.c cVar) {
        return false;
    }

    protected g7.c getCropRect() {
        return this.f14662u.h(g7.c.I());
    }

    public Map<Integer, PointF> getPoints() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new PointF(this.f14651j.getX(), this.f14651j.getY()));
        arrayList.add(new PointF(this.f14652k.getX(), this.f14652k.getY()));
        arrayList.add(new PointF(this.f14653l.getX(), this.f14653l.getY()));
        arrayList.add(new PointF(this.f14654m.getX(), this.f14654m.getY()));
        return p(arrayList);
    }

    @Override // v7.b
    public boolean h() {
        return false;
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.abstractview.a, com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.b
    public void i(Canvas canvas) {
        if (com.cv.lufick.editor.docscannereditor.ext.internal.cmp.cmpenum.staticenum.a.f14101d == this.f14660s.z()) {
            Log.e("test", "edit mode");
            canvas.drawLine(q(this.f14651j) + (this.f14651j.getWidth() / 2), r(this.f14651j) + (this.f14651j.getHeight() / 2), q(this.f14653l) + (this.f14653l.getWidth() / 2), r(this.f14653l) + (this.f14653l.getHeight() / 2), this.f14650i);
            canvas.drawLine(q(this.f14651j) + (this.f14651j.getWidth() / 2), r(this.f14651j) + (this.f14651j.getHeight() / 2), q(this.f14652k) + (this.f14652k.getWidth() / 2), r(this.f14652k) + (this.f14652k.getHeight() / 2), this.f14650i);
            canvas.drawLine(q(this.f14652k) + (this.f14652k.getWidth() / 2), r(this.f14652k) + (this.f14652k.getHeight() / 2), q(this.f14654m) + (this.f14654m.getWidth() / 2), r(this.f14654m) + (this.f14654m.getHeight() / 2), this.f14650i);
            canvas.drawLine(q(this.f14653l) + (this.f14653l.getWidth() / 2), r(this.f14653l) + (this.f14653l.getHeight() / 2), q(this.f14654m) + (this.f14654m.getWidth() / 2), r(this.f14654m) + (this.f14654m.getHeight() / 2), this.f14650i);
            this.f14655n.setX(this.f14653l.getX() - ((this.f14653l.getX() - this.f14651j.getX()) / 2.0f));
            this.f14655n.setY(this.f14653l.getY() - ((this.f14653l.getY() - this.f14651j.getY()) / 2.0f));
            this.f14658q.setX(this.f14654m.getX() - ((this.f14654m.getX() - this.f14652k.getX()) / 2.0f));
            this.f14658q.setY(this.f14654m.getY() - ((this.f14654m.getY() - this.f14652k.getY()) / 2.0f));
            this.f14657p.setX(this.f14654m.getX() - ((this.f14654m.getX() - this.f14653l.getX()) / 2.0f));
            this.f14657p.setY(this.f14654m.getY() - ((this.f14654m.getY() - this.f14653l.getY()) / 2.0f));
            this.f14656o.setX(this.f14652k.getX() - ((this.f14652k.getX() - this.f14651j.getX()) / 2.0f));
            this.f14656o.setY(this.f14652k.getY() - ((this.f14652k.getY() - this.f14651j.getY()) / 2.0f));
            return;
        }
        Log.e("test", "view mode");
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.abstractview.a
    public void j() {
        this.f14660s.b0();
    }

    public void m() {
        addView(this.f14651j);
        addView(this.f14652k);
        addView(this.f14653l);
        addView(this.f14654m);
    }

    @to.l(sticky = true, threadMode = ThreadMode.MAIN)
    public void onMassageEvent(d0 d0Var) {
        v();
    }

    public Map<Integer, PointF> p(List<PointF> list) {
        int i10;
        PointF pointF = new PointF();
        int size = list.size();
        for (PointF pointF2 : list) {
            float f10 = size;
            pointF.x += pointF2.x / f10;
            pointF.y += pointF2.y / f10;
        }
        HashMap hashMap = new HashMap();
        for (PointF pointF3 : list) {
            float f11 = pointF3.x;
            float f12 = pointF.x;
            if (f11 < f12 && pointF3.y < pointF.y) {
                i10 = 0;
            } else if (f11 > f12 && pointF3.y < pointF.y) {
                i10 = 1;
            } else if (f11 < f12 && pointF3.y > pointF.y) {
                i10 = 2;
            } else if (f11 > f12 && pointF3.y > pointF.y) {
                i10 = 3;
            } else {
                i10 = -1;
            }
            hashMap.put(Integer.valueOf(i10), pointF3);
        }
        return hashMap;
    }

    public float q(ImageView imageView) {
        return this.f14659r.getLeft() + imageView.getX();
    }

    public float r(ImageView imageView) {
        return this.f14659r.getTop() + imageView.getY();
    }

    @Override // android.view.View
    public void setEnabled(boolean z10) {
        if (isEnabled() != z10) {
            super.setEnabled(z10);
            x(z10, true);
            if (!z10) {
                this.f14662u.E();
            }
        }
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.surfaceabstract.a, v7.b
    public void setImageRect(Rect rect) {
        this.f14663v = rect;
        this.f14664w = new RectF(rect);
    }

    public void setPoints(Map<Integer, PointF> map) {
        if (map.size() == 4) {
            setPointsCoordinates(map);
        }
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.surfaceabstract.a, v7.b
    public void setTransformation(g7.b bVar) {
        this.f14665x = bVar;
        j();
    }

    public boolean u(Map<Integer, PointF> map) {
        if (map.size() == 4) {
            return true;
        }
        return false;
    }

    protected void v() {
        boolean z10;
        if (com.cv.lufick.editor.docscannereditor.ext.internal.cmp.cmpenum.staticenum.a.f14101d == this.f14660s.z()) {
            z10 = true;
        } else {
            z10 = false;
        }
        setEnabled(z10);
    }

    public void w() {
        j();
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.surfaceabstract.a, v7.b
    public void d(l7.c cVar) {
    }
}
