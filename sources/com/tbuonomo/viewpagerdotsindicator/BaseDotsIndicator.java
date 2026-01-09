package com.tbuonomo.viewpagerdotsindicator;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.viewpager.widget.ViewPager;
import androidx.viewpager2.widget.ViewPager2;
import java.util.ArrayList;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.r;
/* compiled from: BaseDotsIndicator.kt */
/* loaded from: classes3.dex */
public abstract class BaseDotsIndicator extends FrameLayout {

    /* renamed from: h */
    public static final a f40687h = new a(null);

    /* renamed from: a */
    protected final ArrayList<ImageView> f40688a;

    /* renamed from: b */
    private boolean f40689b;

    /* renamed from: c */
    private int f40690c;

    /* renamed from: d */
    private float f40691d;

    /* renamed from: e */
    private float f40692e;

    /* renamed from: f */
    private float f40693f;

    /* renamed from: g */
    private b f40694g;

    /* compiled from: BaseDotsIndicator.kt */
    /* loaded from: classes3.dex */
    public static final class Type {
        private static final /* synthetic */ Type[] $VALUES;
        public static final Type DEFAULT;
        public static final Type SPRING;
        public static final Type WORM;
        private final float defaultSize;
        private final float defaultSpacing;
        private final int dotsClickableId;
        private final int dotsColorId;
        private final int dotsCornerRadiusId;
        private final int dotsSizeId;
        private final int dotsSpacingId;
        private final int[] styleableId;

        private static final /* synthetic */ Type[] $values() {
            return new Type[]{DEFAULT, SPRING, WORM};
        }

        static {
            int[] SpringDotsIndicator = R$styleable.SpringDotsIndicator;
            r.f(SpringDotsIndicator, "SpringDotsIndicator");
            int i10 = R$styleable.SpringDotsIndicator_dotsColor;
            int i11 = R$styleable.SpringDotsIndicator_dotsSize;
            int i12 = R$styleable.SpringDotsIndicator_dotsSpacing;
            int i13 = R$styleable.SpringDotsIndicator_dotsCornerRadius;
            int i14 = R$styleable.SpringDotsIndicator_dotsClickable;
            DEFAULT = new Type("DEFAULT", 0, 16.0f, 8.0f, SpringDotsIndicator, i10, i11, i12, i13, i14);
            int[] DotsIndicator = R$styleable.DotsIndicator;
            r.f(DotsIndicator, "DotsIndicator");
            SPRING = new Type("SPRING", 1, 16.0f, 4.0f, DotsIndicator, R$styleable.DotsIndicator_dotsColor, R$styleable.DotsIndicator_dotsSize, R$styleable.DotsIndicator_dotsSpacing, R$styleable.DotsIndicator_dotsCornerRadius, i14);
            int[] WormDotsIndicator = R$styleable.WormDotsIndicator;
            r.f(WormDotsIndicator, "WormDotsIndicator");
            WORM = new Type("WORM", 2, 16.0f, 4.0f, WormDotsIndicator, R$styleable.WormDotsIndicator_dotsColor, R$styleable.WormDotsIndicator_dotsSize, R$styleable.WormDotsIndicator_dotsSpacing, R$styleable.WormDotsIndicator_dotsCornerRadius, i14);
            $VALUES = $values();
        }

        private Type(String str, int i10, float f10, float f11, int[] iArr, int i11, int i12, int i13, int i14, int i15) {
            super(str, i10);
            this.defaultSize = f10;
            this.defaultSpacing = f11;
            this.styleableId = iArr;
            this.dotsColorId = i11;
            this.dotsSizeId = i12;
            this.dotsSpacingId = i13;
            this.dotsCornerRadiusId = i14;
            this.dotsClickableId = i15;
        }

        public static Type valueOf(String str) {
            return (Type) Enum.valueOf(Type.class, str);
        }

        public static Type[] values() {
            return (Type[]) $VALUES.clone();
        }

        public final float getDefaultSize() {
            return this.defaultSize;
        }

        public final float getDefaultSpacing() {
            return this.defaultSpacing;
        }

        public final int getDotsClickableId() {
            return this.dotsClickableId;
        }

        public final int getDotsColorId() {
            return this.dotsColorId;
        }

        public final int getDotsCornerRadiusId() {
            return this.dotsCornerRadiusId;
        }

        public final int getDotsSizeId() {
            return this.dotsSizeId;
        }

        public final int getDotsSpacingId() {
            return this.dotsSpacingId;
        }

        public final int[] getStyleableId() {
            return this.styleableId;
        }
    }

    /* compiled from: BaseDotsIndicator.kt */
    /* loaded from: classes3.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(j jVar) {
            this();
        }
    }

    /* compiled from: BaseDotsIndicator.kt */
    /* loaded from: classes3.dex */
    public interface b {
        void a(int i10, boolean z10);

        int b();

        void c(g gVar);

        boolean d();

        void e();

        int getCount();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BaseDotsIndicator(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        r.g(context, "context");
    }

    public static final void j(BaseDotsIndicator this$0) {
        r.g(this$0, "this$0");
        this$0.m();
    }

    public static final void k(BaseDotsIndicator this$0) {
        r.g(this$0, "this$0");
        this$0.m();
    }

    public static final void n(BaseDotsIndicator this$0) {
        r.g(this$0, "this$0");
        this$0.p();
        this$0.o();
        this$0.q();
        this$0.r();
    }

    private final void p() {
        int size = this.f40688a.size();
        b bVar = this.f40694g;
        r.d(bVar);
        if (size < bVar.getCount()) {
            b bVar2 = this.f40694g;
            r.d(bVar2);
            e(bVar2.getCount() - this.f40688a.size());
            return;
        }
        int size2 = this.f40688a.size();
        b bVar3 = this.f40694g;
        r.d(bVar3);
        if (size2 > bVar3.getCount()) {
            int size3 = this.f40688a.size();
            b bVar4 = this.f40694g;
            r.d(bVar4);
            t(size3 - bVar4.getCount());
        }
    }

    private final void q() {
        for (ImageView imageView : this.f40688a) {
            f.g(imageView, (int) this.f40691d);
        }
    }

    private final void r() {
        b bVar = this.f40694g;
        r.d(bVar);
        if (bVar.d()) {
            b bVar2 = this.f40694g;
            r.d(bVar2);
            bVar2.e();
            g h10 = h();
            b bVar3 = this.f40694g;
            r.d(bVar3);
            bVar3.c(h10);
            b bVar4 = this.f40694g;
            r.d(bVar4);
            h10.b(bVar4.b(), 0.0f);
        }
    }

    private final void t(int i10) {
        for (int i11 = 0; i11 < i10; i11++) {
            s();
        }
    }

    public abstract void d(int i10);

    public final void e(int i10) {
        for (int i11 = 0; i11 < i10; i11++) {
            d(i11);
        }
    }

    public final void f(ViewPager viewPager) {
        r.g(viewPager, "viewPager");
        new gi.d().d(this, viewPager);
    }

    public final void g(ViewPager2 viewPager2) {
        r.g(viewPager2, "viewPager2");
        new gi.c().d(this, viewPager2);
    }

    public final boolean getDotsClickable() {
        return this.f40689b;
    }

    public final int getDotsColor() {
        return this.f40690c;
    }

    public final float getDotsCornerRadius() {
        return this.f40692e;
    }

    public final float getDotsSize() {
        return this.f40691d;
    }

    public final float getDotsSpacing() {
        return this.f40693f;
    }

    public final b getPager() {
        return this.f40694g;
    }

    public abstract Type getType();

    public abstract g h();

    protected final float i(float f10) {
        return getContext().getResources().getDisplayMetrics().density * f10;
    }

    public abstract void l(int i10);

    public final void m() {
        if (this.f40694g == null) {
            return;
        }
        post(new com.tbuonomo.viewpagerdotsindicator.b(this));
    }

    public final void o() {
        int size = this.f40688a.size();
        for (int i10 = 0; i10 < size; i10++) {
            l(i10);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        post(new c(this));
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        if (getLayoutDirection() == 1) {
            setLayoutDirection(0);
            setRotation(180.0f);
            requestLayout();
        }
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        super.onRestoreInstanceState(parcelable);
        post(new com.tbuonomo.viewpagerdotsindicator.a(this));
    }

    public abstract void s();

    public final void setDotsClickable(boolean z10) {
        this.f40689b = z10;
    }

    public final void setDotsColor(int i10) {
        this.f40690c = i10;
        o();
    }

    protected final void setDotsCornerRadius(float f10) {
        this.f40692e = f10;
    }

    protected final void setDotsSize(float f10) {
        this.f40691d = f10;
    }

    protected final void setDotsSpacing(float f10) {
        this.f40693f = f10;
    }

    public final void setPager(b bVar) {
        this.f40694g = bVar;
    }

    public final void setPointsColor(int i10) {
        setDotsColor(i10);
        o();
    }

    public final void setViewPager(ViewPager viewPager) {
        r.g(viewPager, "viewPager");
        new gi.d().d(this, viewPager);
    }

    public final void setViewPager2(ViewPager2 viewPager2) {
        r.g(viewPager2, "viewPager2");
        new gi.c().d(this, viewPager2);
    }

    public /* synthetic */ BaseDotsIndicator(Context context, AttributeSet attributeSet, int i10, int i11, j jVar) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseDotsIndicator(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        r.g(context, "context");
        this.f40688a = new ArrayList<>();
        this.f40689b = true;
        this.f40690c = -16711681;
        float i11 = i(getType().getDefaultSize());
        this.f40691d = i11;
        this.f40692e = i11 / 2.0f;
        this.f40693f = i(getType().getDefaultSpacing());
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, getType().getStyleableId());
            r.f(obtainStyledAttributes, "context.obtainStyledAttr…(attrs, type.styleableId)");
            setDotsColor(obtainStyledAttributes.getColor(getType().getDotsColorId(), -16711681));
            this.f40691d = obtainStyledAttributes.getDimension(getType().getDotsSizeId(), this.f40691d);
            this.f40692e = obtainStyledAttributes.getDimension(getType().getDotsCornerRadiusId(), this.f40692e);
            this.f40693f = obtainStyledAttributes.getDimension(getType().getDotsSpacingId(), this.f40693f);
            this.f40689b = obtainStyledAttributes.getBoolean(getType().getDotsClickableId(), true);
            obtainStyledAttributes.recycle();
        }
    }
}
