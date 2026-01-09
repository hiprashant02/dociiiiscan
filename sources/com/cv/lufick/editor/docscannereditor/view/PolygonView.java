package com.cv.lufick.editor.docscannereditor.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.cv.docscanner.R;
import com.cv.lufick.common.helper.CustomViewPager;
import com.cv.lufick.common.helper.ImageMagnifier;
import com.cv.lufick.common.helper.g3;
import com.cv.lufick.common.helper.q3;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
/* loaded from: classes2.dex */
public class PolygonView extends FrameLayout {

    /* renamed from: v */
    public static float f14883v = 8.0f;

    /* renamed from: w */
    public static float f14884w;

    /* renamed from: x */
    public static float f14885x;

    /* renamed from: a */
    protected Context f14886a;

    /* renamed from: b */
    private Paint f14887b;

    /* renamed from: c */
    private y7.a f14888c;

    /* renamed from: d */
    private y7.a f14889d;

    /* renamed from: e */
    private y7.a f14890e;

    /* renamed from: f */
    private y7.a f14891f;

    /* renamed from: g */
    private y7.a f14892g;

    /* renamed from: h */
    private y7.a f14893h;

    /* renamed from: i */
    private y7.a f14894i;

    /* renamed from: j */
    private y7.a f14895j;

    /* renamed from: k */
    private PolygonView f14896k;

    /* renamed from: l */
    c f14897l;

    /* renamed from: m */
    Matrix f14898m;

    /* renamed from: n */
    public ImageMagnifier f14899n;

    /* renamed from: o */
    View f14900o;

    /* renamed from: p */
    int f14901p;

    /* renamed from: q */
    int f14902q;

    /* renamed from: r */
    g3 f14903r;

    /* renamed from: s */
    CustomViewPager f14904s;

    /* renamed from: t */
    Matrix f14905t;

    /* renamed from: u */
    public ImageView f14906u;

    /* loaded from: classes2.dex */
    public class a implements View.OnTouchListener {

        /* renamed from: a */
        PointF f14907a = new PointF();

        /* renamed from: b */
        PointF f14908b = new PointF();

        public a() {
            PolygonView.this = r1;
        }

        /* JADX WARN: Code restructure failed: missing block: B:38:0x0017, code lost:
            if (r0 != 3) goto L11;
         */
        @Override // android.view.View.OnTouchListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public boolean onTouch(android.view.View r7, android.view.MotionEvent r8) {
            /*
                Method dump skipped, instructions count: 244
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.cv.lufick.editor.docscannereditor.view.PolygonView.a.onTouch(android.view.View, android.view.MotionEvent):boolean");
        }
    }

    /* loaded from: classes2.dex */
    public class b implements View.OnTouchListener {

        /* renamed from: a */
        PointF f14910a = new PointF();

        /* renamed from: b */
        PointF f14911b = new PointF();

        /* renamed from: c */
        private y7.a f14912c;

        /* renamed from: d */
        private y7.a f14913d;

        b(y7.a aVar, y7.a aVar2) {
            PolygonView.this = r1;
            this.f14912c = aVar;
            this.f14913d = aVar2;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            int color;
            PolygonView.this.f14905t.reset();
            PolygonView.this.f14905t.postRotate(view.getRotation());
            float[] fArr = {motionEvent.getX(), motionEvent.getY()};
            PolygonView.this.f14905t.mapPoints(fArr);
            CustomViewPager customViewPager = PolygonView.this.f14904s;
            if (customViewPager != null) {
                customViewPager.setPagingEnabled(false);
            }
            int action = motionEvent.getAction();
            if (action != 0) {
                if (action != 1) {
                    if (action == 2) {
                        float f10 = fArr[0];
                        PointF pointF = this.f14910a;
                        PointF pointF2 = new PointF(f10 - pointF.x, fArr[1] - pointF.y);
                        if (Math.abs(this.f14912c.getX() - this.f14913d.getX()) > Math.abs(this.f14912c.getY() - this.f14913d.getY())) {
                            view.setX((int) (this.f14911b.y + pointF2.y));
                            this.f14911b = new PointF(view.getX(), view.getY());
                            y7.a aVar = this.f14913d;
                            aVar.setY((int) (aVar.getY() + pointF2.y));
                            view.setX((int) (this.f14911b.y + pointF2.y));
                            this.f14911b = new PointF(view.getX(), view.getY());
                            y7.a aVar2 = this.f14912c;
                            aVar2.setY((int) (aVar2.getY() + pointF2.y));
                        } else {
                            view.setX((int) (this.f14911b.x + pointF2.x));
                            this.f14911b = new PointF(view.getX(), view.getY());
                            y7.a aVar3 = this.f14913d;
                            aVar3.setX((int) (aVar3.getX() + pointF2.x));
                            view.setX((int) (this.f14911b.x + pointF2.x));
                            this.f14911b = new PointF(view.getX(), view.getY());
                            y7.a aVar4 = this.f14912c;
                            aVar4.setX((int) (aVar4.getX() + pointF2.x));
                        }
                    }
                } else {
                    if (PolygonView.n(PolygonView.this.getPoints())) {
                        color = PolygonView.this.f14902q;
                    } else {
                        color = androidx.core.content.b.getColor(PolygonView.this.getContext(), R.color.orange);
                    }
                    PolygonView.this.f14887b.setColor(color);
                    PolygonView.this.e(this.f14912c);
                    PolygonView.this.e(this.f14913d);
                    PolygonView.this.e((y7.a) view);
                    g3 g3Var = PolygonView.this.f14903r;
                    if (g3Var != null) {
                        g3Var.a();
                    }
                }
            } else {
                PointF pointF3 = this.f14910a;
                pointF3.x = fArr[0];
                pointF3.y = fArr[1];
                this.f14911b = new PointF(view.getX(), view.getY());
            }
            PolygonView polygonView = PolygonView.this;
            polygonView.f14900o = view;
            polygonView.f14901p = motionEvent.getAction();
            PolygonView.this.f14896k.invalidate();
            return true;
        }
    }

    public PolygonView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f14898m = new Matrix();
        this.f14905t = new Matrix();
        this.f14886a = context;
        l();
    }

    private float d(PointF pointF, PointF pointF2) {
        return (float) Math.toDegrees(-Math.atan2(pointF.y - pointF2.y, pointF2.x - pointF.x));
    }

    private PointF f(ImageView imageView) {
        return new PointF(imageView.getX() + (imageView.getWidth() / 2.0f), imageView.getY() + (imageView.getHeight() / 2.0f));
    }

    private y7.a g(int i10, int i11) {
        y7.a aVar = new y7.a(this.f14886a);
        aVar.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        aVar.setImageDrawable(androidx.core.content.b.getDrawable(this.f14886a, R.drawable.circle));
        aVar.setX(i10);
        aVar.setY(i11);
        aVar.setOnTouchListener(new a());
        return aVar;
    }

    public static Map<Integer, PointF> h(List<PointF> list) {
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

    private PointF i(ImageView imageView) {
        return new PointF(imageView.getX(), imageView.getY());
    }

    private PointF j(y7.a aVar) {
        return new PointF((aVar.getCX() - this.f14906u.getLeft()) / this.f14906u.getWidth(), (aVar.getCY() - this.f14906u.getTop()) / this.f14906u.getHeight());
    }

    private y7.a k(int i10, int i11) {
        y7.a aVar = new y7.a(this.f14886a);
        aVar.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        aVar.setImageDrawable(androidx.core.content.b.getDrawable(this.f14886a, R.drawable.long_rect));
        aVar.setX(i10);
        aVar.setY(i11);
        aVar.setOnTouchListener(new a());
        return aVar;
    }

    private void l() {
        this.f14902q = com.lufick.globalappsmodule.theme.b.f30219c;
        this.f14896k = this;
        this.f14888c = g(0, 0);
        this.f14889d = g(getWidth(), 0);
        this.f14890e = g(0, getHeight());
        this.f14891f = g(getWidth(), getHeight());
        y7.a k10 = k(0, getHeight() / 2);
        this.f14892g = k10;
        k10.setOnTouchListener(new b(this.f14888c, this.f14890e));
        y7.a k11 = k(0, getWidth() / 2);
        this.f14893h = k11;
        k11.setOnTouchListener(new b(this.f14888c, this.f14889d));
        y7.a k12 = k(0, getHeight() / 2);
        this.f14894i = k12;
        k12.setOnTouchListener(new b(this.f14890e, this.f14891f));
        y7.a k13 = k(0, getHeight() / 2);
        this.f14895j = k13;
        k13.setOnTouchListener(new b(this.f14889d, this.f14891f));
        addView(this.f14888c);
        addView(this.f14889d);
        addView(this.f14892g);
        addView(this.f14893h);
        addView(this.f14894i);
        addView(this.f14895j);
        addView(this.f14890e);
        addView(this.f14891f);
        m();
        this.f14897l = new c(this, null);
    }

    private void m() {
        Paint paint = new Paint();
        this.f14887b = paint;
        paint.setColor(q3.b(R.color.crop_line_color));
        this.f14887b.setStrokeWidth(f14883v);
        this.f14887b.setStyle(Paint.Style.STROKE);
        this.f14887b.setAntiAlias(true);
    }

    public static boolean n(Map<Integer, PointF> map) {
        if (map.size() == 4) {
            return true;
        }
        return false;
    }

    public /* synthetic */ void o(Map map) {
        if (map.size() == 4) {
            setPointsCoordinates(map);
            this.f14896k.invalidate();
        }
    }

    private void p(ImageView imageView, ImageView imageView2, ImageView imageView3) {
        PointF f10 = f(imageView);
        PointF f11 = f(imageView2);
        float f12 = f11.x;
        imageView3.setX((f12 - ((f12 - f10.x) / 2.0f)) - (imageView3.getWidth() / 2.0f));
        float f13 = f11.y;
        imageView3.setY((f13 - ((f13 - f10.y) / 2.0f)) - (imageView3.getHeight() / 2.0f));
        imageView3.setRotation(d(i(imageView), i(imageView2)));
    }

    private void r(y7.a aVar, PointF pointF) {
        if (aVar != null && pointF != null) {
            try {
                aVar.setCX((pointF.x * this.f14906u.getWidth()) + this.f14906u.getLeft());
                aVar.setCY((pointF.y * this.f14906u.getHeight()) + this.f14906u.getTop());
            } catch (Exception e10) {
                o6.a.h(e10);
            }
        }
    }

    private void setPointsCoordinates(Map<Integer, PointF> map) {
        r(this.f14888c, map.get(0));
        r(this.f14889d, map.get(1));
        r(this.f14890e, map.get(2));
        r(this.f14891f, map.get(3));
    }

    @Override // android.view.ViewGroup
    protected void attachViewToParent(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        super.attachViewToParent(view, i10, layoutParams);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        ImageMagnifier imageMagnifier;
        Path path = new Path();
        path.moveTo(this.f14888c.getCX(), this.f14888c.getCY());
        path.lineTo(this.f14890e.getCX(), this.f14890e.getCY());
        path.lineTo(this.f14891f.getCX(), this.f14891f.getCY());
        path.lineTo(this.f14889d.getCX(), this.f14889d.getCY());
        path.lineTo(this.f14888c.getCX() - (f14883v / 2.0f), this.f14888c.getCY());
        canvas.drawPath(path, this.f14887b);
        p(this.f14888c, this.f14890e, this.f14892g);
        p(this.f14889d, this.f14891f, this.f14895j);
        p(this.f14890e, this.f14891f, this.f14894i);
        p(this.f14888c, this.f14889d, this.f14893h);
        super.dispatchDraw(canvas);
        if (this.f14900o != null && (imageMagnifier = this.f14899n) != null) {
            imageMagnifier.c(this.f14901p, getLeft() + this.f14900o.getX() + (this.f14900o.getWidth() / 2.0f), getTop() + this.f14900o.getY() + (this.f14900o.getHeight() / 2.0f));
        }
    }

    public void e(y7.a aVar) {
        if (aVar.getCX() > this.f14906u.getRight()) {
            aVar.setCX(this.f14906u.getRight());
        } else if (aVar.getCX() < this.f14906u.getLeft()) {
            aVar.setCX(this.f14906u.getLeft());
        }
        if (aVar.getCY() > this.f14906u.getBottom()) {
            aVar.setCY(this.f14906u.getBottom());
        } else if (aVar.getCY() < this.f14906u.getTop()) {
            aVar.setCY(this.f14906u.getTop());
        }
    }

    public Map<Integer, PointF> getPoints() {
        ImageView imageView = this.f14906u;
        if (imageView != null) {
            f14884w = imageView.getWidth();
            f14885x = this.f14906u.getHeight();
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(j(this.f14888c));
        arrayList.add(j(this.f14889d));
        arrayList.add(j(this.f14890e));
        arrayList.add(j(this.f14891f));
        return h(arrayList);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    public void q(CustomViewPager customViewPager, g3 g3Var) {
        this.f14903r = g3Var;
        this.f14904s = customViewPager;
    }

    public void setPoints(Map<Integer, PointF> map) {
        post(new y7.c(this, map));
    }

    /* loaded from: classes2.dex */
    public class c {

        /* renamed from: a */
        PointF f14915a;

        /* renamed from: b */
        PointF f14916b;

        private c() {
            PolygonView.this = r1;
            this.f14915a = new PointF();
            this.f14916b = new PointF();
        }

        /* synthetic */ c(PolygonView polygonView, com.cv.lufick.editor.docscannereditor.view.a aVar) {
            this();
        }
    }
}
