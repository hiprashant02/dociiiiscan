package com.bytedance.adsdk.ugeno.jC;

import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.Scroller;
import com.google.api.client.googleapis.media.MediaHttpUploader;
import java.lang.annotation.ElementType;
import java.lang.annotation.Inherited;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import org.opencv.android.LoaderCallbackInterface;
/* loaded from: classes.dex */
public class zJ extends ViewGroup {
    private ClassLoader AC;
    private int ACI;
    private int BOt;
    private boolean FBi;
    private LbE FGr;
    private final Runnable FKK;
    private boolean FQj;
    private Drawable FtF;
    private boolean Fyd;
    private boolean Gn;
    private EdgeEffect HVo;
    private final ArrayList<tU> ISU;
    private int Jl;
    int LbE;
    private int MC;
    private float MSB;
    private float NpP;
    private ArrayList<View> OgT;
    private final Rect QM;
    private int Ry;
    private QlQ Un;
    private int VgX;
    private List<Object> WI;
    private int YrO;
    private int ZRY;

    /* renamed from: bi  reason: collision with root package name */
    private boolean f10625bi;
    private int cD;

    /* renamed from: cm  reason: collision with root package name */
    private VelocityTracker f10626cm;
    private float eJ;
    private LbE fEc;
    private boolean fzd;
    private int gM;
    private boolean iy;
    private final tU jC;
    private int jM;
    private Parcelable jOT;
    private int kV;

    /* renamed from: ka  reason: collision with root package name */
    private int f10627ka;

    /* renamed from: kj  reason: collision with root package name */
    private KN f10628kj;

    /* renamed from: kp  reason: collision with root package name */
    private int f10629kp;
    private EdgeEffect nvZ;
    private int pIU;
    private int pNK;
    private int pjf;
    private boolean qH;

    /* renamed from: qi  reason: collision with root package name */
    private int f10630qi;
    private boolean qv;

    /* renamed from: ri  reason: collision with root package name */
    private float f10631ri;

    /* renamed from: rn  reason: collision with root package name */
    private List<LbE> f10632rn;
    private float uV;
    private boolean utO;
    private int vv;

    /* renamed from: wb  reason: collision with root package name */
    private int f10633wb;
    private float xD;
    private Scroller yN;
    com.bytedance.adsdk.ugeno.jC.tU zJ;
    static final int[] tU = {16842931};
    private static final Comparator<tU> QlQ = new Comparator<tU>() { // from class: com.bytedance.adsdk.ugeno.jC.zJ.1
        @Override // java.util.Comparator
        /* renamed from: Ry */
        public int compare(tU tUVar, tU tUVar2) {
            return tUVar.tU - tUVar2.tU;
        }
    };
    private static final Interpolator KN = new Interpolator() { // from class: com.bytedance.adsdk.ugeno.jC.zJ.2
        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f10) {
            float f11 = f10 - 1.0f;
            return (f11 * f11 * f11 * f11 * f11) + 1.0f;
        }
    };
    private static final jC sI = new jC();

    /* loaded from: classes.dex */
    public static class ISU extends com.bytedance.adsdk.ugeno.jC.Ry {
        public static final Parcelable.Creator<ISU> CREATOR = new Parcelable.ClassLoaderCreator<ISU>() { // from class: com.bytedance.adsdk.ugeno.jC.zJ.ISU.1
            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: Ry */
            public ISU createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new ISU(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: Ry */
            public ISU createFromParcel(Parcel parcel) {
                return new ISU(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: Ry */
            public ISU[] newArray(int i10) {
                return new ISU[i10];
            }
        };
        ClassLoader LbE;
        int tU;
        Parcelable zJ;

        public ISU(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            return "FragmentPager.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " position=" + this.tU + "}";
        }

        @Override // com.bytedance.adsdk.ugeno.jC.Ry, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.tU);
            parcel.writeParcelable(this.zJ, i10);
        }

        ISU(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            classLoader = classLoader == null ? getClass().getClassLoader() : classLoader;
            this.tU = parcel.readInt();
            this.zJ = parcel.readParcelable(classLoader);
            this.LbE = classLoader;
        }
    }

    /* loaded from: classes.dex */
    private class KN extends DataSetObserver {
        KN() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            zJ.this.tU();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            zJ.this.tU();
        }
    }

    /* loaded from: classes.dex */
    public interface LbE {
        void Ry(int i10, float f10, int i11);

        void jC(int i10);
    }

    /* loaded from: classes.dex */
    public interface QlQ {
        void Ry(View view, float f10);
    }

    @Target({ElementType.TYPE})
    @Inherited
    @Retention(RetentionPolicy.RUNTIME)
    /* loaded from: classes.dex */
    public @interface Ry {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class jC implements Comparator<View> {
        jC() {
        }

        @Override // java.util.Comparator
        /* renamed from: Ry */
        public int compare(View view, View view2) {
            C0182zJ c0182zJ = (C0182zJ) view.getLayoutParams();
            C0182zJ c0182zJ2 = (C0182zJ) view2.getLayoutParams();
            boolean z10 = c0182zJ.Ry;
            if (z10 != c0182zJ2.Ry) {
                if (z10) {
                    return 1;
                }
                return -1;
            }
            return c0182zJ.QlQ - c0182zJ2.QlQ;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class tU {
        float LbE;
        float QlQ;
        Object Ry;
        int tU;
        boolean zJ;

        tU() {
        }
    }

    public zJ(Context context) {
        super(context);
        this.ISU = new ArrayList<>();
        this.jC = new tU();
        this.QM = new Rect();
        this.BOt = -1;
        this.jOT = null;
        this.AC = null;
        this.f10631ri = -3.4028235E38f;
        this.eJ = Float.MAX_VALUE;
        this.VgX = 1;
        this.MC = -1;
        this.FQj = true;
        this.qH = false;
        this.FKK = new Runnable() { // from class: com.bytedance.adsdk.ugeno.jC.zJ.3
            @Override // java.lang.Runnable
            public void run() {
                zJ.this.setScrollState(0);
                zJ.this.zJ();
            }
        };
        this.jM = 0;
        Ry();
    }

    private void BOt() {
        this.f10625bi = false;
        this.iy = false;
        VelocityTracker velocityTracker = this.f10626cm;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f10626cm = null;
        }
    }

    private void ISU() {
        if (this.f10627ka != 0) {
            ArrayList<View> arrayList = this.OgT;
            if (arrayList == null) {
                this.OgT = new ArrayList<>();
            } else {
                arrayList.clear();
            }
            int childCount = getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                this.OgT.add(getChildAt(i10));
            }
            Collections.sort(this.OgT, sI);
        }
    }

    private void KN() {
        int i10 = 0;
        while (i10 < getChildCount()) {
            if (!((C0182zJ) getChildAt(i10).getLayoutParams()).Ry) {
                removeViewAt(i10);
                i10--;
            }
            i10++;
        }
    }

    private boolean LbE(int i10) {
        if (this.ISU.size() == 0) {
            if (this.FQj) {
                return false;
            }
            this.FBi = false;
            Ry(0, 0.0f, 0);
            if (this.FBi) {
                return false;
            }
            throw new IllegalStateException("onPageScrolled did not call superclass implementation");
        }
        tU QM = QM();
        int clientWidth = getClientWidth();
        int i11 = this.pjf;
        int i12 = clientWidth + i11;
        float f10 = clientWidth;
        int i13 = QM.tU;
        float f11 = ((i10 / f10) - QM.QlQ) / (QM.LbE + (i11 / f10));
        this.FBi = false;
        Ry(i13, f11, (int) (i12 * f11));
        if (this.FBi) {
            return true;
        }
        throw new IllegalStateException("onPageScrolled did not call superclass implementation");
    }

    private tU QM() {
        float f10;
        float f11;
        int i10;
        int clientWidth = getClientWidth();
        float f12 = 0.0f;
        if (clientWidth > 0) {
            f10 = getScrollX() / clientWidth;
        } else {
            f10 = 0.0f;
        }
        if (clientWidth > 0) {
            f11 = this.pjf / clientWidth;
        } else {
            f11 = 0.0f;
        }
        int i11 = 0;
        boolean z10 = true;
        tU tUVar = null;
        int i12 = -1;
        float f13 = 0.0f;
        while (i11 < this.ISU.size()) {
            tU tUVar2 = this.ISU.get(i11);
            if (!z10 && tUVar2.tU != (i10 = i12 + 1)) {
                tUVar2 = this.jC;
                tUVar2.QlQ = f12 + f13 + f11;
                tUVar2.tU = i10;
                tUVar2.LbE = this.zJ.Ry(i10);
                i11--;
            }
            tU tUVar3 = tUVar2;
            f12 = tUVar3.QlQ;
            float f14 = tUVar3.LbE + f12 + f11;
            if (!z10 && f10 < f12) {
                return tUVar;
            }
            if (f10 >= f14 && i11 != this.ISU.size() - 1) {
                int i13 = tUVar3.tU;
                float f15 = tUVar3.LbE;
                i11++;
                z10 = false;
                i12 = i13;
                f13 = f15;
                tUVar = tUVar3;
            } else {
                return tUVar3;
            }
        }
        return tUVar;
    }

    private void QlQ(int i10) {
        LbE lbE = this.fEc;
        if (lbE != null) {
            lbE.jC(i10);
        }
        List<LbE> list = this.f10632rn;
        if (list != null) {
            int size = list.size();
            for (int i11 = 0; i11 < size; i11++) {
                LbE lbE2 = this.f10632rn.get(i11);
                if (lbE2 != null) {
                    lbE2.jC(i10);
                }
            }
        }
        LbE lbE3 = this.FGr;
        if (lbE3 != null) {
            lbE3.jC(i10);
        }
    }

    private int getClientWidth() {
        return (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
    }

    private boolean jC() {
        this.MC = -1;
        BOt();
        this.HVo.onRelease();
        this.nvZ.onRelease();
        if (!this.HVo.isFinished() && !this.nvZ.isFinished()) {
            return false;
        }
        return true;
    }

    private void setScrollingCacheEnabled(boolean z10) {
        if (this.Gn != z10) {
            this.Gn = z10;
        }
    }

    void Ry() {
        setWillNotDraw(false);
        setDescendantFocusability(MediaHttpUploader.MINIMUM_CHUNK_SIZE);
        setFocusable(true);
        Context context = getContext();
        this.yN = new Scroller(context, KN);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        float f10 = context.getResources().getDisplayMetrics().density;
        this.f10630qi = viewConfiguration.getScaledPagingTouchSlop();
        this.f10633wb = (int) (400.0f * f10);
        this.cD = viewConfiguration.getScaledMaximumFlingVelocity();
        this.HVo = new EdgeEffect(context);
        this.nvZ = new EdgeEffect(context);
        this.YrO = (int) (25.0f * f10);
        this.Jl = (int) (2.0f * f10);
        this.gM = (int) (f10 * 16.0f);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> arrayList, int i10, int i11) {
        tU Ry2;
        int size = arrayList.size();
        int descendantFocusability = getDescendantFocusability();
        if (descendantFocusability != 393216) {
            for (int i12 = 0; i12 < getChildCount(); i12++) {
                View childAt = getChildAt(i12);
                if (childAt.getVisibility() == 0 && (Ry2 = Ry(childAt)) != null && Ry2.tU == this.LbE) {
                    childAt.addFocusables(arrayList, i10, i11);
                }
            }
        }
        if ((descendantFocusability == 262144 && size != arrayList.size()) || !isFocusable()) {
            return;
        }
        if ((i11 & 1) == 1 && isInTouchMode() && !isFocusableInTouchMode()) {
            return;
        }
        arrayList.add(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addTouchables(ArrayList<View> arrayList) {
        tU Ry2;
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() == 0 && (Ry2 = Ry(childAt)) != null && Ry2.tU == this.LbE) {
                childAt.addTouchables(arrayList);
            }
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        if (!checkLayoutParams(layoutParams)) {
            layoutParams = generateLayoutParams(layoutParams);
        }
        C0182zJ c0182zJ = (C0182zJ) layoutParams;
        boolean zJ = c0182zJ.Ry | zJ(view);
        c0182zJ.Ry = zJ;
        if (this.qv) {
            if (!zJ) {
                c0182zJ.LbE = true;
                addViewInLayout(view, i10, layoutParams);
                return;
            }
            throw new IllegalStateException("Cannot add pager decor view during layout");
        }
        super.addView(view, i10, layoutParams);
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i10) {
        if (this.zJ == null) {
            return false;
        }
        int clientWidth = getClientWidth();
        int scrollX = getScrollX();
        if (i10 < 0) {
            if (scrollX <= ((int) (clientWidth * this.f10631ri))) {
                return false;
            }
            return true;
        } else if (i10 <= 0 || scrollX >= ((int) (clientWidth * this.eJ))) {
            return false;
        } else {
            return true;
        }
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if ((layoutParams instanceof C0182zJ) && super.checkLayoutParams(layoutParams)) {
            return true;
        }
        return false;
    }

    @Override // android.view.View
    public void computeScroll() {
        this.fzd = true;
        if (!this.yN.isFinished() && this.yN.computeScrollOffset()) {
            int scrollX = getScrollX();
            int scrollY = getScrollY();
            int currX = this.yN.getCurrX();
            int currY = this.yN.getCurrY();
            if (scrollX != currX || scrollY != currY) {
                scrollTo(currX, currY);
                if (!LbE(currX)) {
                    this.yN.abortAnimation();
                    scrollTo(0, currY);
                }
            }
            postInvalidateOnAnimation();
            return;
        }
        Ry(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (!super.dispatchKeyEvent(keyEvent) && !Ry(keyEvent)) {
            return false;
        }
        return true;
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        tU Ry2;
        if (accessibilityEvent.getEventType() == 4096) {
            return super.dispatchPopulateAccessibilityEvent(accessibilityEvent);
        }
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() == 0 && (Ry2 = Ry(childAt)) != null && Ry2.tU == this.LbE && childAt.dispatchPopulateAccessibilityEvent(accessibilityEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        com.bytedance.adsdk.ugeno.jC.tU tUVar;
        super.draw(canvas);
        int overScrollMode = getOverScrollMode();
        boolean z10 = false;
        if (overScrollMode != 0 && (overScrollMode != 1 || (tUVar = this.zJ) == null || tUVar.Ry() <= 1)) {
            this.HVo.finish();
            this.nvZ.finish();
        } else {
            if (!this.HVo.isFinished()) {
                int save = canvas.save();
                int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
                int width = getWidth();
                canvas.rotate(270.0f);
                canvas.translate((-height) + getPaddingTop(), this.f10631ri * width);
                this.HVo.setSize(height, width);
                z10 = false | this.HVo.draw(canvas);
                canvas.restoreToCount(save);
            }
            if (!this.nvZ.isFinished()) {
                int save2 = canvas.save();
                int width2 = getWidth();
                int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
                canvas.rotate(90.0f);
                canvas.translate(-getPaddingTop(), (-(this.eJ + 1.0f)) * width2);
                this.nvZ.setSize(height2, width2);
                z10 |= this.nvZ.draw(canvas);
                canvas.restoreToCount(save2);
            }
        }
        if (z10) {
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.FtF;
        if (drawable != null && drawable.isStateful()) {
            drawable.setState(getDrawableState());
        }
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new C0182zJ();
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return generateDefaultLayoutParams();
    }

    public com.bytedance.adsdk.ugeno.jC.tU getAdapter() {
        return this.zJ;
    }

    @Override // android.view.ViewGroup
    protected int getChildDrawingOrder(int i10, int i11) {
        if (this.f10627ka == 2) {
            i11 = (i10 - 1) - i11;
        }
        return ((C0182zJ) this.OgT.get(i11).getLayoutParams()).KN;
    }

    public int getCurrentItem() {
        return this.LbE;
    }

    public int getOffscreenPageLimit() {
        return this.VgX;
    }

    public int getPageMargin() {
        return this.pjf;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.FQj = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        removeCallbacks(this.FKK);
        Scroller scroller = this.yN;
        if (scroller != null && !scroller.isFinished()) {
            this.yN.abortAnimation();
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        int width;
        int i10;
        float f10;
        float f11;
        super.onDraw(canvas);
        if (this.pjf > 0 && this.FtF != null && this.ISU.size() > 0 && this.zJ != null) {
            int scrollX = getScrollX();
            float width2 = getWidth();
            float f12 = this.pjf / width2;
            int i11 = 0;
            tU tUVar = this.ISU.get(0);
            float f13 = tUVar.QlQ;
            int size = this.ISU.size();
            int i12 = tUVar.tU;
            int i13 = this.ISU.get(size - 1).tU;
            while (i12 < i13) {
                while (true) {
                    i10 = tUVar.tU;
                    if (i12 <= i10 || i11 >= size) {
                        break;
                    }
                    i11++;
                    tUVar = this.ISU.get(i11);
                }
                if (i12 == i10) {
                    float f14 = tUVar.QlQ;
                    float f15 = tUVar.LbE;
                    f10 = (f14 + f15) * width2;
                    f13 = f14 + f15 + f12;
                } else {
                    float Ry2 = this.zJ.Ry(i12);
                    f10 = (f13 + Ry2) * width2;
                    f13 += Ry2 + f12;
                }
                if (this.pjf + f10 > scrollX) {
                    f11 = f12;
                    this.FtF.setBounds(Math.round(f10), this.ACI, Math.round(this.pjf + f10), this.vv);
                    this.FtF.draw(canvas);
                } else {
                    f11 = f12;
                }
                if (f10 <= scrollX + width) {
                    i12++;
                    f12 = f11;
                } else {
                    return;
                }
            }
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int findPointerIndex;
        float f10;
        int action = motionEvent.getAction() & LoaderCallbackInterface.INIT_FAILED;
        if (action != 3 && action != 1) {
            if (action != 0) {
                if (this.f10625bi) {
                    return true;
                }
                if (this.iy) {
                    return false;
                }
            }
            if (action != 0) {
                if (action != 2) {
                    if (action == 6) {
                        Ry(motionEvent);
                    }
                } else {
                    int i10 = this.MC;
                    if (i10 != -1 && (findPointerIndex = motionEvent.findPointerIndex(i10)) != -1) {
                        float x10 = motionEvent.getX(findPointerIndex);
                        float f11 = x10 - this.MSB;
                        float abs = Math.abs(f11);
                        float y10 = motionEvent.getY(findPointerIndex);
                        float abs2 = Math.abs(y10 - this.NpP);
                        int i11 = (f11 > 0.0f ? 1 : (f11 == 0.0f ? 0 : -1));
                        if (i11 != 0 && !Ry(this.MSB, f11) && Ry(this, false, (int) f11, (int) x10, (int) y10)) {
                            this.MSB = x10;
                            this.xD = y10;
                            this.iy = true;
                            return false;
                        }
                        int i12 = this.f10630qi;
                        if (abs > i12 && abs * 0.5f > abs2) {
                            this.f10625bi = true;
                            zJ(true);
                            setScrollState(1);
                            float f12 = this.uV;
                            float f13 = this.f10630qi;
                            if (i11 > 0) {
                                f10 = f12 + f13;
                            } else {
                                f10 = f12 - f13;
                            }
                            this.MSB = f10;
                            this.xD = y10;
                            setScrollingCacheEnabled(true);
                        } else if (abs2 > i12) {
                            this.iy = true;
                        }
                        if (this.f10625bi && tU(x10)) {
                            postInvalidateOnAnimation();
                        }
                    }
                }
            } else {
                float x11 = motionEvent.getX();
                this.uV = x11;
                this.MSB = x11;
                float y11 = motionEvent.getY();
                this.NpP = y11;
                this.xD = y11;
                this.MC = motionEvent.getPointerId(0);
                this.iy = false;
                this.fzd = true;
                this.yN.computeScrollOffset();
                if (this.jM == 2 && Math.abs(this.yN.getFinalX() - this.yN.getCurrX()) > this.Jl) {
                    this.yN.abortAnimation();
                    this.utO = false;
                    zJ();
                    this.f10625bi = true;
                    zJ(true);
                    setScrollState(1);
                } else {
                    Ry(false);
                    this.f10625bi = false;
                }
            }
            if (this.f10626cm == null) {
                this.f10626cm = VelocityTracker.obtain();
            }
            this.f10626cm.addMovement(motionEvent);
            return this.f10625bi;
        }
        jC();
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x008e  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected void onLayout(boolean r19, int r20, int r21, int r22, int r23) {
        /*
            Method dump skipped, instructions count: 284
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.ugeno.jC.zJ.onLayout(boolean, int, int, int, int):void");
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        C0182zJ c0182zJ;
        C0182zJ c0182zJ2;
        boolean z10;
        int i12;
        setMeasuredDimension(View.getDefaultSize(0, i10), View.getDefaultSize(0, i11));
        int measuredWidth = getMeasuredWidth();
        this.kV = Math.min(measuredWidth / 10, this.gM);
        int paddingLeft = (measuredWidth - getPaddingLeft()) - getPaddingRight();
        int measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        int childCount = getChildCount();
        int i13 = 0;
        while (true) {
            boolean z11 = true;
            int i14 = 1073741824;
            if (i13 >= childCount) {
                break;
            }
            View childAt = getChildAt(i13);
            if (childAt.getVisibility() != 8 && (c0182zJ2 = (C0182zJ) childAt.getLayoutParams()) != null && c0182zJ2.Ry) {
                int i15 = c0182zJ2.tU;
                int i16 = i15 & 7;
                int i17 = i15 & 112;
                if (i17 != 48 && i17 != 80) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                if (i16 != 3 && i16 != 5) {
                    z11 = false;
                }
                int i18 = Integer.MIN_VALUE;
                if (z10) {
                    i12 = Integer.MIN_VALUE;
                    i18 = 1073741824;
                } else if (z11) {
                    i12 = 1073741824;
                } else {
                    i12 = Integer.MIN_VALUE;
                }
                int i19 = ((ViewGroup.LayoutParams) c0182zJ2).width;
                if (i19 != -2) {
                    if (i19 == -1) {
                        i19 = paddingLeft;
                    }
                    i18 = 1073741824;
                } else {
                    i19 = paddingLeft;
                }
                int i20 = ((ViewGroup.LayoutParams) c0182zJ2).height;
                if (i20 != -2) {
                    if (i20 == -1) {
                        i20 = measuredHeight;
                    }
                } else {
                    i20 = measuredHeight;
                    i14 = i12;
                }
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i19, i18), View.MeasureSpec.makeMeasureSpec(i20, i14));
                if (z10) {
                    measuredHeight -= childAt.getMeasuredHeight();
                } else if (z11) {
                    paddingLeft -= childAt.getMeasuredWidth();
                }
            }
            i13++;
        }
        this.f10629kp = View.MeasureSpec.makeMeasureSpec(paddingLeft, 1073741824);
        this.pIU = View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
        this.qv = true;
        zJ();
        this.qv = false;
        int childCount2 = getChildCount();
        for (int i21 = 0; i21 < childCount2; i21++) {
            View childAt2 = getChildAt(i21);
            if (childAt2.getVisibility() != 8 && ((c0182zJ = (C0182zJ) childAt2.getLayoutParams()) == null || !c0182zJ.Ry)) {
                childAt2.measure(View.MeasureSpec.makeMeasureSpec((int) (paddingLeft * c0182zJ.zJ), 1073741824), this.pIU);
            }
        }
    }

    @Override // android.view.ViewGroup
    protected boolean onRequestFocusInDescendants(int i10, Rect rect) {
        int i11;
        int i12;
        int i13;
        tU Ry2;
        int childCount = getChildCount();
        if ((i10 & 2) != 0) {
            i12 = childCount;
            i11 = 0;
            i13 = 1;
        } else {
            i11 = childCount - 1;
            i12 = -1;
            i13 = -1;
        }
        while (i11 != i12) {
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() == 0 && (Ry2 = Ry(childAt)) != null && Ry2.tU == this.LbE && childAt.requestFocus(i10, rect)) {
                return true;
            }
            i11 += i13;
        }
        return false;
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof ISU)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        ISU isu = (ISU) parcelable;
        super.onRestoreInstanceState(isu.Ry());
        if (this.zJ != null) {
            Ry(isu.tU, false, true);
            return;
        }
        this.BOt = isu.tU;
        this.jOT = isu.zJ;
        this.AC = isu.LbE;
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        ISU isu = new ISU(super.onSaveInstanceState());
        isu.tU = this.LbE;
        com.bytedance.adsdk.ugeno.jC.tU tUVar = this.zJ;
        if (tUVar != null) {
            isu.zJ = tUVar.tU();
        }
        return isu;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        if (i10 != i12) {
            int i14 = this.pjf;
            Ry(i10, i12, i14, i14);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        com.bytedance.adsdk.ugeno.jC.tU tUVar;
        int findPointerIndex;
        float f10;
        if (this.Fyd) {
            return true;
        }
        boolean z10 = false;
        if ((motionEvent.getAction() == 0 && motionEvent.getEdgeFlags() != 0) || (tUVar = this.zJ) == null || tUVar.Ry() == 0) {
            return false;
        }
        if (this.f10626cm == null) {
            this.f10626cm = VelocityTracker.obtain();
        }
        this.f10626cm.addMovement(motionEvent);
        int action = motionEvent.getAction() & LoaderCallbackInterface.INIT_FAILED;
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (action != 3) {
                        if (action != 5) {
                            if (action == 6) {
                                Ry(motionEvent);
                                int findPointerIndex2 = motionEvent.findPointerIndex(this.MC);
                                if (findPointerIndex2 != -1) {
                                    this.MSB = motionEvent.getX(findPointerIndex2);
                                }
                            }
                        } else {
                            int actionIndex = motionEvent.getActionIndex();
                            if (actionIndex != -1) {
                                this.MSB = motionEvent.getX(actionIndex);
                                this.MC = motionEvent.getPointerId(actionIndex);
                            }
                        }
                    } else if (this.f10625bi) {
                        Ry(this.LbE, true, 0, false);
                        z10 = jC();
                    }
                } else {
                    if (!this.f10625bi) {
                        int findPointerIndex3 = motionEvent.findPointerIndex(this.MC);
                        if (findPointerIndex3 == -1) {
                            z10 = jC();
                        } else {
                            float x10 = motionEvent.getX(findPointerIndex3);
                            float abs = Math.abs(x10 - this.MSB);
                            float y10 = motionEvent.getY(findPointerIndex3);
                            float abs2 = Math.abs(y10 - this.xD);
                            if (abs > this.f10630qi && abs > abs2) {
                                this.f10625bi = true;
                                zJ(true);
                                float f11 = this.uV;
                                if (x10 - f11 > 0.0f) {
                                    f10 = f11 + this.f10630qi;
                                } else {
                                    f10 = f11 - this.f10630qi;
                                }
                                this.MSB = f10;
                                this.xD = y10;
                                setScrollState(1);
                                setScrollingCacheEnabled(true);
                                ViewParent parent = getParent();
                                if (parent != null) {
                                    parent.requestDisallowInterceptTouchEvent(true);
                                }
                            }
                        }
                    }
                    if (this.f10625bi && (findPointerIndex = motionEvent.findPointerIndex(this.MC)) != -1) {
                        z10 = false | tU(motionEvent.getX(findPointerIndex));
                    }
                }
            } else if (this.f10625bi) {
                VelocityTracker velocityTracker = this.f10626cm;
                velocityTracker.computeCurrentVelocity(1000, this.cD);
                int xVelocity = (int) velocityTracker.getXVelocity(this.MC);
                this.utO = true;
                int clientWidth = getClientWidth();
                int scrollX = getScrollX();
                tU QM = QM();
                float f12 = clientWidth;
                int i10 = QM.tU;
                float f13 = ((scrollX / f12) - QM.QlQ) / (QM.LbE + (this.pjf / f12));
                int findPointerIndex4 = motionEvent.findPointerIndex(this.MC);
                if (findPointerIndex4 != -1) {
                    Ry(Ry(i10, f13, xVelocity, (int) (motionEvent.getX(findPointerIndex4) - this.uV)), true, true, xVelocity);
                    z10 = jC();
                }
            }
        } else {
            this.yN.abortAnimation();
            this.utO = false;
            zJ();
            float x11 = motionEvent.getX();
            this.uV = x11;
            this.MSB = x11;
            float y11 = motionEvent.getY();
            this.NpP = y11;
            this.xD = y11;
            this.MC = motionEvent.getPointerId(0);
        }
        if (z10) {
            postInvalidateOnAnimation();
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        if (this.qv) {
            removeViewInLayout(view);
        } else {
            super.removeView(view);
        }
    }

    public void setAdapter(com.bytedance.adsdk.ugeno.jC.tU tUVar) {
        com.bytedance.adsdk.ugeno.jC.tU tUVar2 = this.zJ;
        if (tUVar2 != null) {
            tUVar2.Ry((DataSetObserver) null);
            for (int i10 = 0; i10 < this.ISU.size(); i10++) {
                tU tUVar3 = this.ISU.get(i10);
                this.zJ.Ry((ViewGroup) this, tUVar3.tU, tUVar3.Ry);
            }
            this.ISU.clear();
            KN();
            this.LbE = 0;
            scrollTo(0, 0);
        }
        this.zJ = tUVar;
        this.Ry = 0;
        if (tUVar != null) {
            if (this.f10628kj == null) {
                this.f10628kj = new KN();
            }
            this.zJ.Ry((DataSetObserver) this.f10628kj);
            this.utO = false;
            boolean z10 = this.FQj;
            this.FQj = true;
            this.Ry = this.zJ.Ry();
            int i11 = this.BOt;
            if (i11 >= 0) {
                Ry(i11, false, true);
                this.BOt = -1;
                this.jOT = null;
                this.AC = null;
            } else if (!z10) {
                zJ();
            } else {
                requestLayout();
            }
        }
        List<Object> list = this.WI;
        if (list != null && !list.isEmpty()) {
            int size = this.WI.size();
            for (int i12 = 0; i12 < size; i12++) {
                this.WI.get(i12);
            }
        }
    }

    public void setCurrentItem(int i10) {
        this.utO = false;
        Ry(i10, !this.FQj, false);
    }

    public void setOffscreenPageLimit(int i10) {
        if (i10 <= 0) {
            Log.w("ViewPager", "Requested offscreen page limit " + i10 + " too small; defaulting to 1");
            i10 = 1;
        }
        if (i10 != this.VgX) {
            this.VgX = i10;
            zJ();
        }
    }

    @Deprecated
    public void setOnPageChangeListener(LbE lbE) {
        this.fEc = lbE;
    }

    public void setPageMargin(int i10) {
        int i11 = this.pjf;
        this.pjf = i10;
        int width = getWidth();
        Ry(width, width, i10, i11);
        requestLayout();
    }

    public void setPageMarginDrawable(Drawable drawable) {
        this.FtF = drawable;
        if (drawable != null) {
            refreshDrawableState();
        }
        setWillNotDraw(drawable == null);
        invalidate();
    }

    void setScrollState(int i10) {
        boolean z10;
        if (this.jM == i10) {
            return;
        }
        this.jM = i10;
        if (this.Un != null) {
            if (i10 != 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            tU(z10);
        }
        KN(i10);
    }

    public void setScroller(Scroller scroller) {
        this.yN = scroller;
    }

    void tU() {
        int Ry2 = this.zJ.Ry();
        this.Ry = Ry2;
        boolean z10 = this.ISU.size() < (this.VgX * 2) + 1 && this.ISU.size() < Ry2;
        int i10 = this.LbE;
        int i11 = 0;
        while (i11 < this.ISU.size()) {
            tU tUVar = this.ISU.get(i11);
            int Ry3 = this.zJ.Ry(tUVar.Ry);
            if (Ry3 != -1) {
                if (Ry3 == -2) {
                    this.ISU.remove(i11);
                    i11--;
                    this.zJ.Ry((ViewGroup) this, tUVar.tU, tUVar.Ry);
                    int i12 = this.LbE;
                    if (i12 == tUVar.tU) {
                        i10 = Math.max(0, Math.min(i12, Ry2 - 1));
                    }
                } else {
                    int i13 = tUVar.tU;
                    if (i13 != Ry3) {
                        if (i13 == this.LbE) {
                            i10 = Ry3;
                        }
                        tUVar.tU = Ry3;
                    }
                }
                z10 = true;
            }
            i11++;
        }
        Collections.sort(this.ISU, QlQ);
        if (z10) {
            int childCount = getChildCount();
            for (int i14 = 0; i14 < childCount; i14++) {
                C0182zJ c0182zJ = (C0182zJ) getChildAt(i14).getLayoutParams();
                if (!c0182zJ.Ry) {
                    c0182zJ.zJ = 0.0f;
                }
            }
            Ry(i10, false, true);
            requestLayout();
        }
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        if (!super.verifyDrawable(drawable) && drawable != this.FtF) {
            return false;
        }
        return true;
    }

    void zJ() {
        Ry(this.LbE);
    }

    /* renamed from: com.bytedance.adsdk.ugeno.jC.zJ$zJ  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0182zJ extends ViewGroup.LayoutParams {
        int KN;
        boolean LbE;
        int QlQ;
        public boolean Ry;
        public int tU;
        float zJ;

        public C0182zJ() {
            super(-1, -1);
            this.zJ = 0.0f;
        }

        public C0182zJ(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.zJ = 0.0f;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, zJ.tU);
            this.tU = obtainStyledAttributes.getInteger(0, 48);
            obtainStyledAttributes.recycle();
        }
    }

    private static boolean zJ(View view) {
        return view.getClass().getAnnotation(Ry.class) != null;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C0182zJ(getContext(), attributeSet);
    }

    private void zJ(boolean z10) {
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(z10);
        }
    }

    public void setPageMarginDrawable(int i10) {
        setPageMarginDrawable(getContext().getResources().getDrawable(i10));
    }

    private void KN(int i10) {
        List<LbE> list = this.f10632rn;
        if (list != null) {
            int size = list.size();
            for (int i11 = 0; i11 < size; i11++) {
                this.f10632rn.get(i11);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x00b9, code lost:
        if (r7 != 2) goto L12;
     */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00c6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean zJ(int r7) {
        /*
            r6 = this;
            android.view.View r0 = r6.findFocus()
            r1 = 1
            r2 = 0
            r3 = 0
            if (r0 != r6) goto Lb
        L9:
            r0 = r3
            goto L66
        Lb:
            if (r0 == 0) goto L66
            android.view.ViewParent r4 = r0.getParent()
        L11:
            boolean r5 = r4 instanceof android.view.ViewGroup
            if (r5 == 0) goto L1e
            if (r4 != r6) goto L19
            r4 = r1
            goto L1f
        L19:
            android.view.ViewParent r4 = r4.getParent()
            goto L11
        L1e:
            r4 = r2
        L1f:
            if (r4 != 0) goto L66
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.Class r5 = r0.getClass()
            java.lang.String r5 = r5.getSimpleName()
            r4.append(r5)
            android.view.ViewParent r0 = r0.getParent()
        L35:
            boolean r5 = r0 instanceof android.view.ViewGroup
            if (r5 == 0) goto L4e
            java.lang.String r5 = " => "
            r4.append(r5)
            java.lang.Class r5 = r0.getClass()
            java.lang.String r5 = r5.getSimpleName()
            r4.append(r5)
            android.view.ViewParent r0 = r0.getParent()
            goto L35
        L4e:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r5 = "arrowScroll tried to find focus based on non-child current focused view "
            r0.<init>(r5)
            java.lang.String r4 = r4.toString()
            r0.append(r4)
            java.lang.String r0 = r0.toString()
            java.lang.String r4 = "ViewPager"
            android.util.Log.e(r4, r0)
            goto L9
        L66:
            android.view.FocusFinder r3 = android.view.FocusFinder.getInstance()
            android.view.View r3 = r3.findNextFocus(r6, r0, r7)
            r4 = 66
            r5 = 17
            if (r3 == 0) goto Lb1
            if (r3 == r0) goto Lb1
            if (r7 != r5) goto L96
            android.graphics.Rect r1 = r6.QM
            android.graphics.Rect r1 = r6.Ry(r1, r3)
            int r1 = r1.left
            android.graphics.Rect r2 = r6.QM
            android.graphics.Rect r2 = r6.Ry(r2, r0)
            int r2 = r2.left
            if (r0 == 0) goto L91
            if (r1 < r2) goto L91
            boolean r2 = r6.LbE()
            goto Lc4
        L91:
            boolean r2 = r3.requestFocus()
            goto Lc4
        L96:
            if (r7 != r4) goto Lc4
            android.graphics.Rect r1 = r6.QM
            android.graphics.Rect r1 = r6.Ry(r1, r3)
            int r1 = r1.left
            android.graphics.Rect r2 = r6.QM
            android.graphics.Rect r2 = r6.Ry(r2, r0)
            int r2 = r2.left
            if (r0 == 0) goto Lac
            if (r1 <= r2) goto Lbb
        Lac:
            boolean r2 = r3.requestFocus()
            goto Lc4
        Lb1:
            if (r7 == r5) goto Lc0
            if (r7 != r1) goto Lb6
            goto Lc0
        Lb6:
            if (r7 == r4) goto Lbb
            r0 = 2
            if (r7 != r0) goto Lc4
        Lbb:
            boolean r2 = r6.QlQ()
            goto Lc4
        Lc0:
            boolean r2 = r6.LbE()
        Lc4:
            if (r2 == 0) goto Lcd
            int r7 = android.view.SoundEffectConstants.getContantForFocusDirection(r7)
            r6.playSoundEffect(r7)
        Lcd:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.ugeno.jC.zJ.zJ(int):boolean");
    }

    boolean QlQ() {
        com.bytedance.adsdk.ugeno.jC.tU tUVar = this.zJ;
        if (tUVar == null || this.LbE >= tUVar.Ry() - 1) {
            return false;
        }
        Ry(this.LbE + 1, true);
        return true;
    }

    boolean LbE() {
        int i10 = this.LbE;
        if (i10 > 0) {
            Ry(i10 - 1, true);
            return true;
        }
        return false;
    }

    public void Ry(int i10, boolean z10) {
        this.utO = false;
        Ry(i10, z10, false);
    }

    void Ry(int i10, boolean z10, boolean z11) {
        Ry(i10, z10, z11, 0);
    }

    void Ry(int i10, boolean z10, boolean z11, int i11) {
        com.bytedance.adsdk.ugeno.jC.tU tUVar = this.zJ;
        if (tUVar != null && tUVar.Ry() > 0) {
            if (!z11 && this.LbE == i10 && this.ISU.size() != 0) {
                setScrollingCacheEnabled(false);
                return;
            }
            if (i10 < 0) {
                i10 = 0;
            } else if (i10 >= this.zJ.Ry()) {
                i10 = this.zJ.Ry() - 1;
            }
            int i12 = this.VgX;
            int i13 = this.LbE;
            if (i10 > i13 + i12 || i10 < i13 - i12) {
                for (int i14 = 0; i14 < this.ISU.size(); i14++) {
                    this.ISU.get(i14).zJ = true;
                }
            }
            boolean z12 = this.LbE != i10;
            if (this.FQj) {
                this.LbE = i10;
                if (z12) {
                    QlQ(i10);
                }
                requestLayout();
                return;
            }
            Ry(i10);
            Ry(i10, z10, i11, z12);
            return;
        }
        setScrollingCacheEnabled(false);
    }

    tU tU(View view) {
        while (true) {
            ViewParent parent = view.getParent();
            if (parent != this) {
                if (parent == null || !(parent instanceof View)) {
                    return null;
                }
                view = (View) parent;
            } else {
                return Ry(view);
            }
        }
    }

    tU tU(int i10) {
        for (int i11 = 0; i11 < this.ISU.size(); i11++) {
            tU tUVar = this.ISU.get(i11);
            if (tUVar.tU == i10) {
                return tUVar;
            }
        }
        return null;
    }

    private void tU(int i10, float f10, int i11) {
        LbE lbE = this.fEc;
        if (lbE != null) {
            lbE.Ry(i10, f10, i11);
        }
        List<LbE> list = this.f10632rn;
        if (list != null) {
            int size = list.size();
            for (int i12 = 0; i12 < size; i12++) {
                LbE lbE2 = this.f10632rn.get(i12);
                if (lbE2 != null) {
                    lbE2.Ry(i10, f10, i11);
                }
            }
        }
        LbE lbE3 = this.FGr;
        if (lbE3 != null) {
            lbE3.Ry(i10, f10, i11);
        }
    }

    private void Ry(int i10, boolean z10, int i11, boolean z11) {
        tU tU2 = tU(i10);
        int clientWidth = tU2 != null ? (int) (getClientWidth() * Math.max(this.f10631ri, Math.min(tU2.QlQ, this.eJ))) : 0;
        if (z10) {
            Ry(clientWidth, 0, i11);
            if (z11) {
                QlQ(i10);
                return;
            }
            return;
        }
        if (z11) {
            QlQ(i10);
        }
        Ry(false);
        scrollTo(clientWidth, 0);
        LbE(clientWidth);
    }

    private void tU(boolean z10) {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            getChildAt(i10).setLayerType(z10 ? this.ZRY : 0, null);
        }
    }

    private boolean tU(float f10) {
        boolean z10;
        boolean z11;
        float f11 = this.MSB - f10;
        this.MSB = f10;
        float scrollX = getScrollX() + f11;
        float clientWidth = getClientWidth();
        float f12 = this.f10631ri * clientWidth;
        float f13 = this.eJ * clientWidth;
        boolean z12 = false;
        tU tUVar = this.ISU.get(0);
        ArrayList<tU> arrayList = this.ISU;
        tU tUVar2 = arrayList.get(arrayList.size() - 1);
        if (tUVar.tU != 0) {
            f12 = tUVar.QlQ * clientWidth;
            z10 = false;
        } else {
            z10 = true;
        }
        if (tUVar2.tU != this.zJ.Ry() - 1) {
            f13 = tUVar2.QlQ * clientWidth;
            z11 = false;
        } else {
            z11 = true;
        }
        if (scrollX < f12) {
            if (z10) {
                this.HVo.onPull(Math.abs(f12 - scrollX) / clientWidth);
                z12 = true;
            }
            scrollX = f12;
        } else if (scrollX > f13) {
            if (z11) {
                this.nvZ.onPull(Math.abs(scrollX - f13) / clientWidth);
                z12 = true;
            }
            scrollX = f13;
        }
        int i10 = (int) scrollX;
        this.MSB += scrollX - i10;
        scrollTo(i10, getScrollY());
        LbE(i10);
        return z12;
    }

    public void Ry(LbE lbE) {
        if (this.f10632rn == null) {
            this.f10632rn = new ArrayList();
        }
        this.f10632rn.add(lbE);
    }

    public void Ry(boolean z10, QlQ qlQ) {
        Ry(z10, qlQ, 2);
    }

    public void Ry(boolean z10, QlQ qlQ, int i10) {
        boolean z11 = qlQ != null;
        boolean z12 = z11 != (this.Un != null);
        this.Un = qlQ;
        setChildrenDrawingOrderEnabled(z11);
        if (z11) {
            this.f10627ka = z10 ? 2 : 1;
            this.ZRY = i10;
        } else {
            this.f10627ka = 0;
        }
        if (z12) {
            zJ();
        }
    }

    float Ry(float f10) {
        return (float) Math.sin((f10 - 0.5f) * 0.47123894f);
    }

    void Ry(int i10, int i11, int i12) {
        int scrollX;
        int abs;
        if (getChildCount() == 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        Scroller scroller = this.yN;
        if ((scroller == null || scroller.isFinished()) ? false : true) {
            scrollX = this.fzd ? this.yN.getCurrX() : this.yN.getStartX();
            this.yN.abortAnimation();
            setScrollingCacheEnabled(false);
        } else {
            scrollX = getScrollX();
        }
        int i13 = scrollX;
        int scrollY = getScrollY();
        int i14 = i10 - i13;
        int i15 = i11 - scrollY;
        if (i14 == 0 && i15 == 0) {
            Ry(false);
            zJ();
            setScrollState(0);
            return;
        }
        setScrollingCacheEnabled(true);
        setScrollState(2);
        int clientWidth = getClientWidth();
        int i16 = clientWidth / 2;
        float f10 = clientWidth;
        float f11 = i16;
        float Ry2 = f11 + (Ry(Math.min(1.0f, (Math.abs(i14) * 1.0f) / f10)) * f11);
        int abs2 = Math.abs(i12);
        if (abs2 > 0) {
            abs = Math.round(Math.abs(Ry2 / abs2) * 1000.0f) * 4;
        } else {
            abs = (int) (((Math.abs(i14) / ((f10 * this.zJ.Ry(this.LbE)) + this.pjf)) + 1.0f) * 100.0f);
        }
        int min = Math.min(abs, 600);
        this.fzd = false;
        this.yN.startScroll(i13, scrollY, i14, i15, min);
        postInvalidateOnAnimation();
    }

    tU Ry(int i10, int i11) {
        tU tUVar = new tU();
        tUVar.tU = i10;
        tUVar.Ry = this.zJ.Ry((ViewGroup) this, i10);
        tUVar.LbE = this.zJ.Ry(i10);
        if (i11 >= 0 && i11 < this.ISU.size()) {
            this.ISU.add(i11, tUVar);
        } else {
            this.ISU.add(tUVar);
        }
        return tUVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x005b, code lost:
        if (r9 == r10) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    void Ry(int r18) {
        /*
            Method dump skipped, instructions count: 589
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.ugeno.jC.zJ.Ry(int):void");
    }

    private void Ry(tU tUVar, int i10, tU tUVar2) {
        int i11;
        int i12;
        tU tUVar3;
        tU tUVar4;
        int Ry2 = this.zJ.Ry();
        int clientWidth = getClientWidth();
        float f10 = clientWidth > 0 ? this.pjf / clientWidth : 0.0f;
        if (tUVar2 != null) {
            int i13 = tUVar2.tU;
            int i14 = tUVar.tU;
            if (i13 < i14) {
                float f11 = tUVar2.QlQ + tUVar2.LbE + f10;
                int i15 = i13 + 1;
                int i16 = 0;
                while (i15 <= tUVar.tU && i16 < this.ISU.size()) {
                    tU tUVar5 = this.ISU.get(i16);
                    while (true) {
                        tUVar4 = tUVar5;
                        if (i15 <= tUVar4.tU || i16 >= this.ISU.size() - 1) {
                            break;
                        }
                        i16++;
                        tUVar5 = this.ISU.get(i16);
                    }
                    while (i15 < tUVar4.tU) {
                        f11 += this.zJ.Ry(i15) + f10;
                        i15++;
                    }
                    tUVar4.QlQ = f11;
                    f11 += tUVar4.LbE + f10;
                    i15++;
                }
            } else if (i13 > i14) {
                int size = this.ISU.size() - 1;
                float f12 = tUVar2.QlQ;
                while (true) {
                    i13--;
                    if (i13 < tUVar.tU || size < 0) {
                        break;
                    }
                    tU tUVar6 = this.ISU.get(size);
                    while (true) {
                        tUVar3 = tUVar6;
                        if (i13 >= tUVar3.tU || size <= 0) {
                            break;
                        }
                        size--;
                        tUVar6 = this.ISU.get(size);
                    }
                    while (i13 > tUVar3.tU) {
                        f12 -= this.zJ.Ry(i13) + f10;
                        i13--;
                    }
                    f12 -= tUVar3.LbE + f10;
                    tUVar3.QlQ = f12;
                }
            }
        }
        int size2 = this.ISU.size();
        float f13 = tUVar.QlQ;
        int i17 = tUVar.tU;
        int i18 = i17 - 1;
        this.f10631ri = i17 == 0 ? f13 : -3.4028235E38f;
        int i19 = Ry2 - 1;
        this.eJ = i17 == i19 ? (tUVar.LbE + f13) - 1.0f : Float.MAX_VALUE;
        int i20 = i10 - 1;
        while (i20 >= 0) {
            tU tUVar7 = this.ISU.get(i20);
            while (true) {
                i12 = tUVar7.tU;
                if (i18 <= i12) {
                    break;
                }
                f13 -= this.zJ.Ry(i18) + f10;
                i18--;
            }
            f13 -= tUVar7.LbE + f10;
            tUVar7.QlQ = f13;
            if (i12 == 0) {
                this.f10631ri = f13;
            }
            i20--;
            i18--;
        }
        float f14 = tUVar.QlQ + tUVar.LbE + f10;
        int i21 = tUVar.tU + 1;
        int i22 = i10 + 1;
        while (i22 < size2) {
            tU tUVar8 = this.ISU.get(i22);
            while (true) {
                i11 = tUVar8.tU;
                if (i21 >= i11) {
                    break;
                }
                f14 += this.zJ.Ry(i21) + f10;
                i21++;
            }
            if (i11 == i19) {
                this.eJ = (tUVar8.LbE + f14) - 1.0f;
            }
            tUVar8.QlQ = f14;
            f14 += tUVar8.LbE + f10;
            i22++;
            i21++;
        }
        this.qH = false;
    }

    tU Ry(View view) {
        for (int i10 = 0; i10 < this.ISU.size(); i10++) {
            tU tUVar = this.ISU.get(i10);
            if (this.zJ.Ry(view, tUVar.Ry)) {
                return tUVar;
            }
        }
        return null;
    }

    private void Ry(int i10, int i11, int i12, int i13) {
        if (i11 > 0 && !this.ISU.isEmpty()) {
            if (!this.yN.isFinished()) {
                this.yN.setFinalX(getCurrentItem() * getClientWidth());
                return;
            } else {
                scrollTo((int) ((getScrollX() / (((i11 - getPaddingLeft()) - getPaddingRight()) + i13)) * (((i10 - getPaddingLeft()) - getPaddingRight()) + i12)), getScrollY());
                return;
            }
        }
        tU tU2 = tU(this.LbE);
        int min = (int) ((tU2 != null ? Math.min(tU2.QlQ, this.eJ) : 0.0f) * ((i10 - getPaddingLeft()) - getPaddingRight()));
        if (min != getScrollX()) {
            Ry(false);
            scrollTo(min, getScrollY());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0063  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected void Ry(int r13, float r14, int r15) {
        /*
            r12 = this;
            int r0 = r12.pNK
            r1 = 0
            r2 = 1
            if (r0 <= 0) goto L6a
            int r0 = r12.getScrollX()
            int r3 = r12.getPaddingLeft()
            int r4 = r12.getPaddingRight()
            int r5 = r12.getWidth()
            int r6 = r12.getChildCount()
            r7 = r1
        L1b:
            if (r7 >= r6) goto L6a
            android.view.View r8 = r12.getChildAt(r7)
            android.view.ViewGroup$LayoutParams r9 = r8.getLayoutParams()
            com.bytedance.adsdk.ugeno.jC.zJ$zJ r9 = (com.bytedance.adsdk.ugeno.jC.zJ.C0182zJ) r9
            boolean r10 = r9.Ry
            if (r10 == 0) goto L67
            int r9 = r9.tU
            r9 = r9 & 7
            if (r9 == r2) goto L4c
            r10 = 3
            if (r9 == r10) goto L46
            r10 = 5
            if (r9 == r10) goto L39
            r9 = r3
            goto L5b
        L39:
            int r9 = r5 - r4
            int r10 = r8.getMeasuredWidth()
            int r9 = r9 - r10
            int r10 = r8.getMeasuredWidth()
            int r4 = r4 + r10
            goto L58
        L46:
            int r9 = r8.getWidth()
            int r9 = r9 + r3
            goto L5b
        L4c:
            int r9 = r8.getMeasuredWidth()
            int r9 = r5 - r9
            int r9 = r9 / 2
            int r9 = java.lang.Math.max(r9, r3)
        L58:
            r11 = r9
            r9 = r3
            r3 = r11
        L5b:
            int r3 = r3 + r0
            int r10 = r8.getLeft()
            int r3 = r3 - r10
            if (r3 == 0) goto L66
            r8.offsetLeftAndRight(r3)
        L66:
            r3 = r9
        L67:
            int r7 = r7 + 1
            goto L1b
        L6a:
            r12.tU(r13, r14, r15)
            com.bytedance.adsdk.ugeno.jC.zJ$QlQ r13 = r12.Un
            if (r13 == 0) goto L9d
            int r13 = r12.getScrollX()
            int r14 = r12.getChildCount()
        L79:
            if (r1 >= r14) goto L9d
            android.view.View r15 = r12.getChildAt(r1)
            android.view.ViewGroup$LayoutParams r0 = r15.getLayoutParams()
            com.bytedance.adsdk.ugeno.jC.zJ$zJ r0 = (com.bytedance.adsdk.ugeno.jC.zJ.C0182zJ) r0
            boolean r0 = r0.Ry
            if (r0 != 0) goto L9a
            int r0 = r15.getLeft()
            int r0 = r0 - r13
            float r0 = (float) r0
            int r3 = r12.getClientWidth()
            float r3 = (float) r3
            float r0 = r0 / r3
            com.bytedance.adsdk.ugeno.jC.zJ$QlQ r3 = r12.Un
            r3.Ry(r15, r0)
        L9a:
            int r1 = r1 + 1
            goto L79
        L9d:
            r12.FBi = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.ugeno.jC.zJ.Ry(int, float, int):void");
    }

    private void Ry(boolean z10) {
        boolean z11 = this.jM == 2;
        if (z11) {
            setScrollingCacheEnabled(false);
            if (!this.yN.isFinished()) {
                this.yN.abortAnimation();
                int scrollX = getScrollX();
                int scrollY = getScrollY();
                int currX = this.yN.getCurrX();
                int currY = this.yN.getCurrY();
                if (scrollX != currX || scrollY != currY) {
                    scrollTo(currX, currY);
                    if (currX != scrollX) {
                        LbE(currX);
                    }
                }
            }
        }
        this.utO = false;
        for (int i10 = 0; i10 < this.ISU.size(); i10++) {
            tU tUVar = this.ISU.get(i10);
            if (tUVar.zJ) {
                tUVar.zJ = false;
                z11 = true;
            }
        }
        if (z11) {
            if (z10) {
                postOnAnimation(this.FKK);
            } else {
                this.FKK.run();
            }
        }
    }

    private boolean Ry(float f10, float f11) {
        if (f10 >= this.kV || f11 <= 0.0f) {
            return f10 > ((float) (getWidth() - this.kV)) && f11 < 0.0f;
        }
        return true;
    }

    private int Ry(int i10, float f10, int i11, int i12) {
        if (Math.abs(i12) <= this.YrO || Math.abs(i11) <= this.f10633wb) {
            i10 += (int) (f10 + (i10 >= this.LbE ? 0.4f : 0.6f));
        } else if (i11 <= 0) {
            i10++;
        }
        if (this.ISU.size() > 0) {
            ArrayList<tU> arrayList = this.ISU;
            return Math.max(this.ISU.get(0).tU, Math.min(i10, arrayList.get(arrayList.size() - 1).tU));
        }
        return i10;
    }

    private void Ry(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.MC) {
            int i10 = actionIndex == 0 ? 1 : 0;
            this.MSB = motionEvent.getX(i10);
            this.MC = motionEvent.getPointerId(i10);
            VelocityTracker velocityTracker = this.f10626cm;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    protected boolean Ry(View view, boolean z10, int i10, int i11, int i12) {
        int i13;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int scrollX = view.getScrollX();
            int scrollY = view.getScrollY();
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                int i14 = i11 + scrollX;
                if (i14 >= childAt.getLeft() && i14 < childAt.getRight() && (i13 = i12 + scrollY) >= childAt.getTop() && i13 < childAt.getBottom() && Ry(childAt, true, i10, i14 - childAt.getLeft(), i13 - childAt.getTop())) {
                    return true;
                }
            }
        }
        return z10 && view.canScrollHorizontally(-i10);
    }

    public boolean Ry(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 0) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode == 21) {
                if (keyEvent.hasModifiers(2)) {
                    return LbE();
                }
                return zJ(17);
            } else if (keyCode == 22) {
                if (keyEvent.hasModifiers(2)) {
                    return QlQ();
                }
                return zJ(66);
            } else if (keyCode == 61) {
                if (keyEvent.hasNoModifiers()) {
                    return zJ(2);
                }
                if (keyEvent.hasModifiers(1)) {
                    return zJ(1);
                }
            }
        }
        return false;
    }

    private Rect Ry(Rect rect, View view) {
        if (rect == null) {
            rect = new Rect();
        }
        if (view == null) {
            rect.set(0, 0, 0, 0);
            return rect;
        }
        rect.left = view.getLeft();
        rect.right = view.getRight();
        rect.top = view.getTop();
        rect.bottom = view.getBottom();
        ViewParent parent = view.getParent();
        while ((parent instanceof ViewGroup) && parent != this) {
            ViewGroup viewGroup = (ViewGroup) parent;
            rect.left += viewGroup.getLeft();
            rect.right += viewGroup.getRight();
            rect.top += viewGroup.getTop();
            rect.bottom += viewGroup.getBottom();
            parent = viewGroup.getParent();
        }
        return rect;
    }
}
