package it.sephiroth.android.library.xtooltip;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.IBinder;
import android.text.Html;
import android.text.Spannable;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.view.d;
import androidx.appcompat.widget.AppCompatTextView;
import com.facebook.spectrum.image.ImageSize;
import com.google.api.client.googleapis.media.MediaHttpUploader;
import gp.a;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import jk.l;
import jk.p;
import kotlin.TypeCastException;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.r;
import xj.e0;
import yj.z;
/* compiled from: Tooltip.kt */
/* loaded from: classes5.dex */
public final class Tooltip {
    private final Runnable activateRunnable;
    private View contentView;
    private final Context context;
    private Gravity gravity;
    private final Runnable hideRunnable;
    private boolean isShowing;
    private boolean isVisible;
    private long mActivateDelay;
    private boolean mActivated;
    private Point mAnchorPoint;
    private WeakReference<View> mAnchorView;
    private int mAnimationStyleResId;
    private ValueAnimator mAnimator;
    private ClosePolicy mClosePolicy;
    private View mContentView;
    private Positions mCurrentPosition;
    private TooltipTextDrawable mDrawable;
    private int mEnterAnimation;
    private int mExitAnimation;
    private l<? super Tooltip, e0> mFailureFunc;
    private Animation mFloatingAnimation;
    private boolean mFollowAnchor;
    private final List<Gravity> mGravities;
    private final Handler mHandler;
    private boolean mHasAnchorView;
    private l<? super Tooltip, e0> mHiddenFunc;
    private boolean mIsCustomView;
    private final boolean mLayoutInsetDecor;
    private Integer mMaxWidth;
    private int[] mNewLocation;
    private int[] mOldLocation;
    private int mOverlayStyle;
    private int mPadding;
    private TooltipViewContainer mPopupView;
    private l<? super Tooltip, e0> mPrepareFun;
    private boolean mShowArrow;
    private long mShowDuration;
    private boolean mShowOverlay;
    private l<? super Tooltip, e0> mShownFunc;
    private final float mSizeTolerance;
    private final int mSoftInputMode;
    private CharSequence mText;
    private int mTextStyleResId;
    private TextView mTextView;
    private int mTextViewIdRes;
    private int mTooltipLayoutIdRes;
    private Typeface mTypeface;
    private TooltipOverlay mViewOverlay;
    private final int mWindowLayoutType;
    private float offsetX;
    private float offsetY;
    private ViewTreeObserver.OnPreDrawListener predrawListener;
    private CharSequence text;
    private final WindowManager windowManager;

    /* compiled from: Tooltip.kt */
    /* loaded from: classes5.dex */
    public static final class Animation {
        public static final Companion Companion = new Companion(null);
        private static final Animation DEFAULT = new Animation(8, 0, 400);
        private static final Animation SLOW = new Animation(4, 0, 600);
        private final int direction;
        private final long duration;
        private final int radius;

        /* compiled from: Tooltip.kt */
        /* loaded from: classes5.dex */
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(j jVar) {
                this();
            }

            public final Animation getDEFAULT() {
                return Animation.DEFAULT;
            }

            public final Animation getSLOW() {
                return Animation.SLOW;
            }
        }

        public Animation(int i10, int i11, long j10) {
            this.radius = i10;
            this.direction = i11;
            this.duration = j10;
        }

        public static /* synthetic */ Animation copy$default(Animation animation, int i10, int i11, long j10, int i12, Object obj) {
            if ((i12 & 1) != 0) {
                i10 = animation.radius;
            }
            if ((i12 & 2) != 0) {
                i11 = animation.direction;
            }
            if ((i12 & 4) != 0) {
                j10 = animation.duration;
            }
            return animation.copy(i10, i11, j10);
        }

        public final int component1() {
            return this.radius;
        }

        public final int component2() {
            return this.direction;
        }

        public final long component3() {
            return this.duration;
        }

        public final Animation copy(int i10, int i11, long j10) {
            return new Animation(i10, i11, j10);
        }

        public boolean equals(Object obj) {
            boolean z10;
            boolean z11;
            boolean z12;
            if (this != obj) {
                if (obj instanceof Animation) {
                    Animation animation = (Animation) obj;
                    if (this.radius == animation.radius) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (z10) {
                        if (this.direction == animation.direction) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        if (z11) {
                            if (this.duration == animation.duration) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            if (z12) {
                            }
                        }
                    }
                }
                return false;
            }
            return true;
        }

        public final int getDirection() {
            return this.direction;
        }

        public final long getDuration() {
            return this.duration;
        }

        public final int getRadius() {
            return this.radius;
        }

        public int hashCode() {
            long j10 = this.duration;
            return (((this.radius * 31) + this.direction) * 31) + ((int) (j10 ^ (j10 >>> 32)));
        }

        public String toString() {
            return "Animation(radius=" + this.radius + ", direction=" + this.direction + ", duration=" + this.duration + ")";
        }
    }

    /* compiled from: Tooltip.kt */
    /* loaded from: classes5.dex */
    public static final class Builder {
        private long activateDelay;
        private View anchorView;
        private Integer animationStyle;
        private ClosePolicy closePolicy;
        private final Context context;
        private int defStyleAttr;
        private int defStyleRes;
        private Animation floatingAnimation;
        private boolean followAnchor;
        private Integer layoutId;
        private Integer maxWidth;
        private boolean overlay;
        private Point point;
        private boolean showArrow;
        private long showDuration;
        private CharSequence text;
        private Integer textId;
        private Typeface typeface;

        public Builder(Context context) {
            r.h(context, "context");
            this.context = context;
            this.closePolicy = ClosePolicy.Companion.getTOUCH_INSIDE_CONSUME();
            this.defStyleRes = R.style.ToolTipLayoutDefaultStyle;
            this.defStyleAttr = R.attr.ttlm_defaultStyle;
            this.overlay = true;
            this.showArrow = true;
        }

        public static /* synthetic */ Builder anchor$default(Builder builder, View view, int i10, int i11, boolean z10, int i12, Object obj) {
            if ((i12 & 2) != 0) {
                i10 = 0;
            }
            if ((i12 & 4) != 0) {
                i11 = 0;
            }
            if ((i12 & 8) != 0) {
                z10 = false;
            }
            return builder.anchor(view, i10, i11, z10);
        }

        public final Builder activateDelay(long j10) {
            this.activateDelay = j10;
            return this;
        }

        public final Builder anchor(int i10, int i11) {
            this.anchorView = null;
            this.point = new Point(i10, i11);
            return this;
        }

        public final Builder animationStyle(int i10) {
            this.animationStyle = Integer.valueOf(i10);
            return this;
        }

        public final Builder arrow(boolean z10) {
            this.showArrow = z10;
            return this;
        }

        public final Builder closePolicy(ClosePolicy policy) {
            r.h(policy, "policy");
            this.closePolicy = policy;
            a.d("closePolicy: " + policy, new Object[0]);
            return this;
        }

        public final Tooltip create() {
            if (this.anchorView == null && this.point == null) {
                throw new IllegalArgumentException("missing anchor point or anchor view");
            }
            return new Tooltip(this.context, this, null);
        }

        public final Builder customView(int i10, int i11) {
            this.layoutId = Integer.valueOf(i10);
            this.textId = Integer.valueOf(i11);
            return this;
        }

        public final Builder floatingAnimation(Animation animation) {
            this.floatingAnimation = animation;
            return this;
        }

        public final long getActivateDelay$xtooltip_release() {
            return this.activateDelay;
        }

        public final View getAnchorView$xtooltip_release() {
            return this.anchorView;
        }

        public final Integer getAnimationStyle$xtooltip_release() {
            return this.animationStyle;
        }

        public final ClosePolicy getClosePolicy$xtooltip_release() {
            return this.closePolicy;
        }

        public final int getDefStyleAttr$xtooltip_release() {
            return this.defStyleAttr;
        }

        public final int getDefStyleRes$xtooltip_release() {
            return this.defStyleRes;
        }

        public final Animation getFloatingAnimation$xtooltip_release() {
            return this.floatingAnimation;
        }

        public final boolean getFollowAnchor$xtooltip_release() {
            return this.followAnchor;
        }

        public final Integer getLayoutId$xtooltip_release() {
            return this.layoutId;
        }

        public final Integer getMaxWidth$xtooltip_release() {
            return this.maxWidth;
        }

        public final boolean getOverlay$xtooltip_release() {
            return this.overlay;
        }

        public final Point getPoint$xtooltip_release() {
            return this.point;
        }

        public final boolean getShowArrow$xtooltip_release() {
            return this.showArrow;
        }

        public final long getShowDuration$xtooltip_release() {
            return this.showDuration;
        }

        public final CharSequence getText$xtooltip_release() {
            return this.text;
        }

        public final Integer getTextId$xtooltip_release() {
            return this.textId;
        }

        public final Typeface getTypeface$xtooltip_release() {
            return this.typeface;
        }

        public final Builder maxWidth(int i10) {
            this.maxWidth = Integer.valueOf(i10);
            return this;
        }

        public final Builder overlay(boolean z10) {
            this.overlay = z10;
            return this;
        }

        public final void setActivateDelay$xtooltip_release(long j10) {
            this.activateDelay = j10;
        }

        public final void setAnchorView$xtooltip_release(View view) {
            this.anchorView = view;
        }

        public final void setAnimationStyle$xtooltip_release(Integer num) {
            this.animationStyle = num;
        }

        public final void setClosePolicy$xtooltip_release(ClosePolicy closePolicy) {
            r.h(closePolicy, "<set-?>");
            this.closePolicy = closePolicy;
        }

        public final void setDefStyleAttr$xtooltip_release(int i10) {
            this.defStyleAttr = i10;
        }

        public final void setDefStyleRes$xtooltip_release(int i10) {
            this.defStyleRes = i10;
        }

        public final void setFloatingAnimation$xtooltip_release(Animation animation) {
            this.floatingAnimation = animation;
        }

        public final void setFollowAnchor$xtooltip_release(boolean z10) {
            this.followAnchor = z10;
        }

        public final void setLayoutId$xtooltip_release(Integer num) {
            this.layoutId = num;
        }

        public final void setMaxWidth$xtooltip_release(Integer num) {
            this.maxWidth = num;
        }

        public final void setOverlay$xtooltip_release(boolean z10) {
            this.overlay = z10;
        }

        public final void setPoint$xtooltip_release(Point point) {
            this.point = point;
        }

        public final void setShowArrow$xtooltip_release(boolean z10) {
            this.showArrow = z10;
        }

        public final void setShowDuration$xtooltip_release(long j10) {
            this.showDuration = j10;
        }

        public final void setText$xtooltip_release(CharSequence charSequence) {
            this.text = charSequence;
        }

        public final void setTextId$xtooltip_release(Integer num) {
            this.textId = num;
        }

        public final void setTypeface$xtooltip_release(Typeface typeface) {
            this.typeface = typeface;
        }

        public final Builder showDuration(long j10) {
            this.showDuration = j10;
            return this;
        }

        public final Builder styleId(Integer num) {
            if (num != null) {
                int intValue = num.intValue();
                this.defStyleAttr = 0;
                this.defStyleRes = intValue;
            } else {
                this.defStyleRes = R.style.ToolTipLayoutDefaultStyle;
                this.defStyleAttr = R.attr.ttlm_defaultStyle;
            }
            return this;
        }

        public final Builder text(CharSequence text) {
            r.h(text, "text");
            this.text = text;
            return this;
        }

        public final Builder typeface(Typeface typeface) {
            this.typeface = typeface;
            return this;
        }

        public final Builder text(int i10) {
            this.text = this.context.getString(i10);
            return this;
        }

        public final Builder anchor(View view, int i10, int i11, boolean z10) {
            r.h(view, "view");
            this.anchorView = view;
            this.followAnchor = z10;
            this.point = new Point(i10, i11);
            return this;
        }

        public final Builder text(int i10, Object... args) {
            r.h(args, "args");
            this.text = this.context.getString(i10, args);
            return this;
        }
    }

    /* compiled from: Tooltip.kt */
    /* loaded from: classes5.dex */
    public enum Gravity {
        LEFT,
        RIGHT,
        TOP,
        BOTTOM,
        CENTER
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Tooltip.kt */
    /* loaded from: classes5.dex */
    public static final class Positions {
        private final PointF arrowPoint;
        private float arrowPointX;
        private float arrowPointY;
        private final PointF centerPoint;
        private float centerPointX;
        private float centerPointY;
        private final PointF contentPoint;
        private float contentPointX;
        private float contentPointY;
        private final Rect displayFrame;
        private final Gravity gravity;
        private float mOffsetX;
        private float mOffsetY;
        private final WindowManager.LayoutParams params;

        public Positions(Rect displayFrame, PointF arrowPoint, PointF centerPoint, PointF contentPoint, Gravity gravity, WindowManager.LayoutParams params) {
            r.h(displayFrame, "displayFrame");
            r.h(arrowPoint, "arrowPoint");
            r.h(centerPoint, "centerPoint");
            r.h(contentPoint, "contentPoint");
            r.h(gravity, "gravity");
            r.h(params, "params");
            this.displayFrame = displayFrame;
            this.arrowPoint = arrowPoint;
            this.centerPoint = centerPoint;
            this.contentPoint = contentPoint;
            this.gravity = gravity;
            this.params = params;
        }

        public static /* synthetic */ Positions copy$default(Positions positions, Rect rect, PointF pointF, PointF pointF2, PointF pointF3, Gravity gravity, WindowManager.LayoutParams layoutParams, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                rect = positions.displayFrame;
            }
            if ((i10 & 2) != 0) {
                pointF = positions.arrowPoint;
            }
            PointF pointF4 = pointF;
            if ((i10 & 4) != 0) {
                pointF2 = positions.centerPoint;
            }
            PointF pointF5 = pointF2;
            if ((i10 & 8) != 0) {
                pointF3 = positions.contentPoint;
            }
            PointF pointF6 = pointF3;
            if ((i10 & 16) != 0) {
                gravity = positions.gravity;
            }
            Gravity gravity2 = gravity;
            if ((i10 & 32) != 0) {
                layoutParams = positions.params;
            }
            return positions.copy(rect, pointF4, pointF5, pointF6, gravity2, layoutParams);
        }

        public final Rect component1() {
            return this.displayFrame;
        }

        public final PointF component2() {
            return this.arrowPoint;
        }

        public final PointF component3() {
            return this.centerPoint;
        }

        public final PointF component4() {
            return this.contentPoint;
        }

        public final Gravity component5() {
            return this.gravity;
        }

        public final WindowManager.LayoutParams component6() {
            return this.params;
        }

        public final Positions copy(Rect displayFrame, PointF arrowPoint, PointF centerPoint, PointF contentPoint, Gravity gravity, WindowManager.LayoutParams params) {
            r.h(displayFrame, "displayFrame");
            r.h(arrowPoint, "arrowPoint");
            r.h(centerPoint, "centerPoint");
            r.h(contentPoint, "contentPoint");
            r.h(gravity, "gravity");
            r.h(params, "params");
            return new Positions(displayFrame, arrowPoint, centerPoint, contentPoint, gravity, params);
        }

        public boolean equals(Object obj) {
            if (this != obj) {
                if (obj instanceof Positions) {
                    Positions positions = (Positions) obj;
                    if (!r.b(this.displayFrame, positions.displayFrame) || !r.b(this.arrowPoint, positions.arrowPoint) || !r.b(this.centerPoint, positions.centerPoint) || !r.b(this.contentPoint, positions.contentPoint) || !r.b(this.gravity, positions.gravity) || !r.b(this.params, positions.params)) {
                        return false;
                    }
                    return true;
                }
                return false;
            }
            return true;
        }

        public final PointF getArrowPoint() {
            return this.arrowPoint;
        }

        public final float getArrowPointX() {
            return this.arrowPoint.x + this.mOffsetX;
        }

        public final float getArrowPointY() {
            return this.arrowPoint.y + this.mOffsetY;
        }

        public final PointF getCenterPoint() {
            return this.centerPoint;
        }

        public final float getCenterPointX() {
            return this.centerPoint.x + this.mOffsetX;
        }

        public final float getCenterPointY() {
            return this.centerPoint.y + this.mOffsetY;
        }

        public final PointF getContentPoint() {
            return this.contentPoint;
        }

        public final float getContentPointX() {
            return this.contentPoint.x + this.mOffsetX;
        }

        public final float getContentPointY() {
            return this.contentPoint.y + this.mOffsetY;
        }

        public final Rect getDisplayFrame() {
            return this.displayFrame;
        }

        public final Gravity getGravity() {
            return this.gravity;
        }

        public final float getMOffsetX() {
            return this.mOffsetX;
        }

        public final float getMOffsetY() {
            return this.mOffsetY;
        }

        public final WindowManager.LayoutParams getParams() {
            return this.params;
        }

        public int hashCode() {
            int i10;
            int i11;
            int i12;
            int i13;
            int i14;
            Rect rect = this.displayFrame;
            int i15 = 0;
            if (rect != null) {
                i10 = rect.hashCode();
            } else {
                i10 = 0;
            }
            int i16 = i10 * 31;
            PointF pointF = this.arrowPoint;
            if (pointF != null) {
                i11 = pointF.hashCode();
            } else {
                i11 = 0;
            }
            int i17 = (i16 + i11) * 31;
            PointF pointF2 = this.centerPoint;
            if (pointF2 != null) {
                i12 = pointF2.hashCode();
            } else {
                i12 = 0;
            }
            int i18 = (i17 + i12) * 31;
            PointF pointF3 = this.contentPoint;
            if (pointF3 != null) {
                i13 = pointF3.hashCode();
            } else {
                i13 = 0;
            }
            int i19 = (i18 + i13) * 31;
            Gravity gravity = this.gravity;
            if (gravity != null) {
                i14 = gravity.hashCode();
            } else {
                i14 = 0;
            }
            int i20 = (i19 + i14) * 31;
            WindowManager.LayoutParams layoutParams = this.params;
            if (layoutParams != null) {
                i15 = layoutParams.hashCode();
            }
            return i20 + i15;
        }

        public final void offsetBy(float f10, float f11) {
            this.mOffsetX += f10;
            this.mOffsetY += f11;
        }

        public final void offsetTo(float f10, float f11) {
            this.mOffsetX = f10;
            this.mOffsetY = f11;
        }

        public final void setArrowPointX(float f10) {
            this.arrowPointX = f10;
        }

        public final void setArrowPointY(float f10) {
            this.arrowPointY = f10;
        }

        public final void setCenterPointX(float f10) {
            this.centerPointX = f10;
        }

        public final void setCenterPointY(float f10) {
            this.centerPointY = f10;
        }

        public final void setContentPointX(float f10) {
            this.contentPointX = f10;
        }

        public final void setContentPointY(float f10) {
            this.contentPointY = f10;
        }

        public final void setMOffsetX(float f10) {
            this.mOffsetX = f10;
        }

        public final void setMOffsetY(float f10) {
            this.mOffsetY = f10;
        }

        public String toString() {
            return "Positions(displayFrame=" + this.displayFrame + ", arrowPoint=" + this.arrowPoint + ", centerPoint=" + this.centerPoint + ", contentPoint=" + this.contentPoint + ", gravity=" + this.gravity + ", params=" + this.params + ")";
        }
    }

    /* compiled from: Tooltip.kt */
    /* loaded from: classes5.dex */
    public final class TooltipViewContainer extends FrameLayout {
        private HashMap _$_findViewCache;
        private p<? super Integer, ? super Integer, e0> sizeChange;
        final /* synthetic */ Tooltip this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TooltipViewContainer(Tooltip tooltip, Context context) {
            super(context);
            r.h(context, "context");
            this.this$0 = tooltip;
            setClipChildren(false);
            setClipToPadding(false);
        }

        public void _$_clearFindViewByIdCache() {
            HashMap hashMap = this._$_findViewCache;
            if (hashMap != null) {
                hashMap.clear();
            }
        }

        public View _$_findCachedViewById(int i10) {
            if (this._$_findViewCache == null) {
                this._$_findViewCache = new HashMap();
            }
            View view = (View) this._$_findViewCache.get(Integer.valueOf(i10));
            if (view == null) {
                View findViewById = findViewById(i10);
                this._$_findViewCache.put(Integer.valueOf(i10), findViewById);
                return findViewById;
            }
            return view;
        }

        @Override // android.view.ViewGroup, android.view.View
        public boolean dispatchKeyEvent(KeyEvent event) {
            KeyEvent.DispatcherState keyDispatcherState;
            r.h(event, "event");
            if (this.this$0.isShowing() && this.this$0.isVisible && this.this$0.mActivated) {
                if (event.getKeyCode() == 4) {
                    if (getKeyDispatcherState() == null) {
                        return super.dispatchKeyEvent(event);
                    }
                    if (event.getAction() == 0 && event.getRepeatCount() == 0) {
                        KeyEvent.DispatcherState keyDispatcherState2 = getKeyDispatcherState();
                        if (keyDispatcherState2 != null) {
                            keyDispatcherState2.startTracking(event, this);
                        }
                        return true;
                    } else if (event.getAction() == 1 && (keyDispatcherState = getKeyDispatcherState()) != null && keyDispatcherState.isTracking(event) && !event.isCanceled()) {
                        a.d("Back pressed, close the tooltip", new Object[0]);
                        this.this$0.hide();
                        return true;
                    } else {
                        return super.dispatchKeyEvent(event);
                    }
                }
                return super.dispatchKeyEvent(event);
            }
            return super.dispatchKeyEvent(event);
        }

        @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
        protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
            super.onLayout(z10, i10, i11, i12, i13);
            if (z10) {
                int[] iArr = {-1, -1};
                getLocationOnScreen(iArr);
                a.d("globalVisibleRect: " + iArr[0] + ", " + iArr[1], new Object[0]);
                offsetTopAndBottom(-iArr[1]);
            }
        }

        @Override // android.view.View
        protected void onSizeChanged(int i10, int i11, int i12, int i13) {
            super.onSizeChanged(i10, i11, i12, i13);
            p<? super Integer, ? super Integer, e0> pVar = this.sizeChange;
            if (pVar != null) {
                pVar.invoke(Integer.valueOf(i10), Integer.valueOf(i11));
            }
        }

        @Override // android.view.View
        public boolean onTouchEvent(MotionEvent event) {
            r.h(event, "event");
            if (!this.this$0.isShowing() || !this.this$0.isVisible || !this.this$0.mActivated) {
                return false;
            }
            a.c("onTouchEvent: " + event, new Object[0]);
            a.a("event position: " + event.getX() + ", " + event.getY(), new Object[0]);
            Rect rect = new Rect();
            Tooltip.access$getMTextView$p(this.this$0).getGlobalVisibleRect(rect);
            boolean contains = rect.contains((int) event.getX(), (int) event.getY());
            if (this.this$0.mClosePolicy.anywhere()) {
                this.this$0.hide();
            } else if (this.this$0.mClosePolicy.inside() && contains) {
                this.this$0.hide();
            } else if (this.this$0.mClosePolicy.outside() && !contains) {
                this.this$0.hide();
            }
            return this.this$0.mClosePolicy.consume();
        }
    }

    /* loaded from: classes5.dex */
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;

        static {
            int[] iArr = new int[Gravity.values().length];
            $EnumSwitchMapping$0 = iArr;
            Gravity gravity = Gravity.LEFT;
            iArr[gravity.ordinal()] = 1;
            Gravity gravity2 = Gravity.RIGHT;
            iArr[gravity2.ordinal()] = 2;
            Gravity gravity3 = Gravity.TOP;
            iArr[gravity3.ordinal()] = 3;
            Gravity gravity4 = Gravity.BOTTOM;
            iArr[gravity4.ordinal()] = 4;
            Gravity gravity5 = Gravity.CENTER;
            iArr[gravity5.ordinal()] = 5;
            int[] iArr2 = new int[Gravity.values().length];
            $EnumSwitchMapping$1 = iArr2;
            iArr2[gravity.ordinal()] = 1;
            iArr2[gravity3.ordinal()] = 2;
            iArr2[gravity2.ordinal()] = 3;
            iArr2[gravity4.ordinal()] = 4;
            iArr2[gravity5.ordinal()] = 5;
            int[] iArr3 = new int[Gravity.values().length];
            $EnumSwitchMapping$2 = iArr3;
            iArr3[gravity.ordinal()] = 1;
            iArr3[gravity2.ordinal()] = 2;
            iArr3[gravity3.ordinal()] = 3;
            iArr3[gravity4.ordinal()] = 4;
            iArr3[gravity5.ordinal()] = 5;
        }
    }

    private Tooltip(Context context, Builder builder) {
        int resourceId;
        this.context = context;
        Object systemService = context.getSystemService("window");
        if (systemService != null) {
            this.windowManager = (WindowManager) systemService;
            Gravity[] values = Gravity.values();
            ArrayList arrayList = new ArrayList();
            int length = values.length;
            boolean z10 = false;
            int i10 = 0;
            while (true) {
                if (i10 >= length) {
                    break;
                }
                Gravity gravity = values[i10];
                if (gravity != Gravity.CENTER) {
                    arrayList.add(gravity);
                }
                i10++;
            }
            this.mGravities = arrayList;
            Resources resources = this.context.getResources();
            r.c(resources, "context.resources");
            this.mSizeTolerance = resources.getDisplayMetrics().density * 10;
            this.mLayoutInsetDecor = true;
            this.mWindowLayoutType = 1000;
            this.mSoftInputMode = 2;
            this.mHandler = new Handler();
            this.mTooltipLayoutIdRes = R.layout.textview;
            this.mTextViewIdRes = 16908308;
            this.hideRunnable = new Tooltip$hideRunnable$1(this);
            this.activateRunnable = new Tooltip$activateRunnable$1(this);
            this.predrawListener = new Tooltip$predrawListener$1(this);
            TypedArray obtainStyledAttributes = this.context.getTheme().obtainStyledAttributes(null, R.styleable.TooltipLayout, builder.getDefStyleAttr$xtooltip_release(), builder.getDefStyleRes$xtooltip_release());
            this.mPadding = obtainStyledAttributes.getDimensionPixelSize(R.styleable.TooltipLayout_ttlm_padding, 30);
            this.mOverlayStyle = obtainStyledAttributes.getResourceId(R.styleable.TooltipLayout_ttlm_overlayStyle, R.style.ToolTipOverlayDefaultStyle);
            if (builder.getAnimationStyle$xtooltip_release() != null) {
                Integer animationStyle$xtooltip_release = builder.getAnimationStyle$xtooltip_release();
                if (animationStyle$xtooltip_release == null) {
                    r.r();
                }
                resourceId = animationStyle$xtooltip_release.intValue();
            } else {
                resourceId = obtainStyledAttributes.getResourceId(R.styleable.TooltipLayout_ttlm_animationStyle, 16973828);
            }
            this.mAnimationStyleResId = resourceId;
            TypedArray obtainStyledAttributes2 = this.context.getTheme().obtainStyledAttributes(this.mAnimationStyleResId, new int[]{16842932, 16842933});
            this.mEnterAnimation = obtainStyledAttributes2.getResourceId(obtainStyledAttributes2.getIndex(0), 0);
            this.mExitAnimation = obtainStyledAttributes2.getResourceId(obtainStyledAttributes2.getIndex(1), 0);
            obtainStyledAttributes2.recycle();
            String string = obtainStyledAttributes.getString(R.styleable.TooltipLayout_ttlm_font);
            this.mTextStyleResId = obtainStyledAttributes.getResourceId(R.styleable.TooltipLayout_ttlm_textStyle, 0);
            obtainStyledAttributes.recycle();
            this.mText = builder.getText$xtooltip_release();
            this.mActivateDelay = builder.getActivateDelay$xtooltip_release();
            Point point$xtooltip_release = builder.getPoint$xtooltip_release();
            if (point$xtooltip_release == null) {
                r.r();
            }
            this.mAnchorPoint = point$xtooltip_release;
            this.mClosePolicy = builder.getClosePolicy$xtooltip_release();
            this.mMaxWidth = builder.getMaxWidth$xtooltip_release();
            this.mFloatingAnimation = builder.getFloatingAnimation$xtooltip_release();
            this.mShowDuration = builder.getShowDuration$xtooltip_release();
            this.mShowOverlay = builder.getOverlay$xtooltip_release();
            if (builder.getShowArrow$xtooltip_release() && builder.getLayoutId$xtooltip_release() == null) {
                z10 = true;
            }
            this.mShowArrow = z10;
            View anchorView$xtooltip_release = builder.getAnchorView$xtooltip_release();
            if (anchorView$xtooltip_release != null) {
                this.mAnchorView = new WeakReference<>(anchorView$xtooltip_release);
                this.mHasAnchorView = true;
                this.mFollowAnchor = builder.getFollowAnchor$xtooltip_release();
            }
            Integer layoutId$xtooltip_release = builder.getLayoutId$xtooltip_release();
            if (layoutId$xtooltip_release != null) {
                layoutId$xtooltip_release.intValue();
                Integer textId$xtooltip_release = builder.getTextId$xtooltip_release();
                if (textId$xtooltip_release == null) {
                    r.r();
                }
                this.mTextViewIdRes = textId$xtooltip_release.intValue();
                Integer layoutId$xtooltip_release2 = builder.getLayoutId$xtooltip_release();
                if (layoutId$xtooltip_release2 == null) {
                    r.r();
                }
                this.mTooltipLayoutIdRes = layoutId$xtooltip_release2.intValue();
                this.mIsCustomView = true;
            } else {
                this.mDrawable = new TooltipTextDrawable(this.context, builder);
            }
            Typeface typeface$xtooltip_release = builder.getTypeface$xtooltip_release();
            if (typeface$xtooltip_release != null) {
                this.mTypeface = typeface$xtooltip_release;
            } else if (string != null) {
                this.mTypeface = Typefaces.INSTANCE.get(this.context, string);
            }
            this.mNewLocation = new int[]{0, 0};
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type android.view.WindowManager");
    }

    public static final /* synthetic */ TextView access$getMTextView$p(Tooltip tooltip) {
        TextView textView = tooltip.mTextView;
        if (textView == null) {
            r.x("mTextView");
        }
        return textView;
    }

    private final int computeFlags(int i10) {
        int i11;
        int i12 = i10 | 32;
        if (!this.mClosePolicy.inside() && !this.mClosePolicy.outside()) {
            i11 = i12 | 8;
        } else {
            i11 = i12 & (-9);
        }
        if (!this.mClosePolicy.consume()) {
            i11 |= 16;
        }
        return i11 | 131072 | MediaHttpUploader.MINIMUM_CHUNK_SIZE | 512 | 256 | ImageSize.MAX_IMAGE_SIDE_DIMENSION;
    }

    private final WindowManager.LayoutParams createPopupLayoutParams(IBinder iBinder) {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.gravity = 51;
        layoutParams.width = -1;
        layoutParams.height = -1;
        layoutParams.format = -3;
        layoutParams.flags = computeFlags(layoutParams.flags);
        layoutParams.type = this.mWindowLayoutType;
        layoutParams.token = iBinder;
        layoutParams.softInputMode = this.mSoftInputMode;
        layoutParams.setTitle("ToolTip:" + Integer.toHexString(hashCode()));
        return layoutParams;
    }

    private final void fadeIn() {
        if (this.isShowing && !this.isVisible) {
            if (this.mEnterAnimation != 0) {
                TextView textView = this.mTextView;
                if (textView == null) {
                    r.x("mTextView");
                }
                textView.clearAnimation();
                TextView textView2 = this.mTextView;
                if (textView2 == null) {
                    r.x("mTextView");
                }
                textView2.startAnimation(AnimationUtils.loadAnimation(this.context, this.mEnterAnimation));
            }
            this.isVisible = true;
            l<? super Tooltip, e0> lVar = this.mShownFunc;
            if (lVar != null) {
                lVar.invoke(this);
            }
        }
    }

    private final void fadeOut() {
        if (this.isShowing && this.isVisible) {
            int i10 = this.mExitAnimation;
            if (i10 != 0) {
                android.view.animation.Animation animation = AnimationUtils.loadAnimation(this.context, i10);
                r.c(animation, "animation");
                AnimationListener animationListener = new AnimationListener();
                animationListener.onAnimationEnd(new Tooltip$fadeOut$$inlined$setListener$lambda$1(this));
                animation.setAnimationListener(animationListener);
                animation.start();
                TextView textView = this.mTextView;
                if (textView == null) {
                    r.x("mTextView");
                }
                textView.clearAnimation();
                TextView textView2 = this.mTextView;
                if (textView2 == null) {
                    r.x("mTextView");
                }
                textView2.startAnimation(animation);
                return;
            }
            this.isVisible = false;
            removeCallbacks();
            dismiss();
        }
    }

    private final Positions findPosition(View view, View view2, Point point, ArrayList<Gravity> arrayList, WindowManager.LayoutParams layoutParams, boolean z10) {
        int i10;
        TooltipOverlay tooltipOverlay;
        if (this.mPopupView == null || arrayList.isEmpty()) {
            return null;
        }
        int i11 = 0;
        Gravity remove = arrayList.remove(0);
        r.c(remove, "gravities.removeAt(0)");
        Gravity gravity = remove;
        a.c("findPosition. " + gravity + ", offset: " + point, new Object[0]);
        Rect rect = new Rect();
        int[] iArr = {0, 0};
        PointF pointF = new PointF(point);
        view.getWindowVisibleDisplayFrame(rect);
        if (view2 != null) {
            view2.getLocationOnScreen(iArr);
            pointF.x += iArr[0] + (view2.getWidth() / 2);
            pointF.y += iArr[1] + (view2.getHeight() / 2);
            int i12 = WhenMappings.$EnumSwitchMapping$0[gravity.ordinal()];
            if (i12 != 1) {
                if (i12 != 2) {
                    if (i12 != 3) {
                        if (i12 != 4) {
                            if (i12 == 5) {
                                iArr[0] = iArr[0] + (view2.getWidth() / 2);
                                iArr[1] = iArr[1] + (view2.getHeight() / 2);
                            }
                        } else {
                            iArr[0] = iArr[0] + (view2.getWidth() / 2);
                            iArr[1] = iArr[1] + view2.getHeight();
                        }
                    } else {
                        iArr[0] = iArr[0] + (view2.getWidth() / 2);
                    }
                } else {
                    iArr[0] = iArr[0] + view2.getWidth();
                    iArr[1] = iArr[1] + (view2.getHeight() / 2);
                }
            } else {
                iArr[1] = iArr[1] + (view2.getHeight() / 2);
            }
            i11 = 0;
        }
        iArr[i11] = iArr[i11] + point.x;
        iArr[1] = iArr[1] + point.y;
        a.a("anchorPosition: " + iArr[i11] + ", " + iArr[1], new Object[i11]);
        StringBuilder sb2 = new StringBuilder();
        sb2.append("centerPosition: ");
        sb2.append(pointF);
        a.a(sb2.toString(), new Object[i11]);
        a.a("displayFrame: " + rect, new Object[i11]);
        View view3 = this.mContentView;
        if (view3 == null) {
            r.x("mContentView");
        }
        int measuredWidth = view3.getMeasuredWidth();
        View view4 = this.mContentView;
        if (view4 == null) {
            r.x("mContentView");
        }
        int measuredHeight = view4.getMeasuredHeight();
        a.d("contentView size: " + measuredWidth + ", " + measuredHeight, new Object[0]);
        Point point2 = new Point();
        Point point3 = new Point();
        Animation animation = this.mFloatingAnimation;
        if (animation != null) {
            i10 = animation.getRadius();
        } else {
            i10 = 0;
        }
        int i13 = WhenMappings.$EnumSwitchMapping$1[gravity.ordinal()];
        if (i13 != 1) {
            if (i13 != 2) {
                if (i13 != 3) {
                    if (i13 != 4) {
                        if (i13 == 5) {
                            point2.x = iArr[0] - (measuredWidth / 2);
                            point2.y = iArr[1] - (measuredHeight / 2);
                        }
                    } else {
                        int i14 = measuredWidth / 2;
                        point2.x = iArr[0] - i14;
                        point2.y = iArr[1];
                        point3.x = (i14 - (this.mPadding / 2)) - i10;
                    }
                } else {
                    point2.x = iArr[0];
                    int i15 = measuredHeight / 2;
                    point2.y = iArr[1] - i15;
                    point3.y = (i15 - (this.mPadding / 2)) - i10;
                }
            } else {
                int i16 = measuredWidth / 2;
                point2.x = iArr[0] - i16;
                point2.y = iArr[1] - measuredHeight;
                point3.x = (i16 - (this.mPadding / 2)) - i10;
            }
        } else {
            point2.x = iArr[0] - measuredWidth;
            int i17 = measuredHeight / 2;
            point2.y = iArr[1] - i17;
            point3.y = (i17 - (this.mPadding / 2)) - i10;
        }
        if (view2 == null && (tooltipOverlay = this.mViewOverlay) != null) {
            int i18 = WhenMappings.$EnumSwitchMapping$2[gravity.ordinal()];
            if (i18 != 1) {
                if (i18 != 2) {
                    if (i18 != 3) {
                        if (i18 == 4) {
                            point2.y += tooltipOverlay.getMeasuredHeight() / 2;
                        }
                    } else {
                        point2.y -= tooltipOverlay.getMeasuredHeight() / 2;
                    }
                } else {
                    point2.x += tooltipOverlay.getMeasuredWidth() / 2;
                }
            } else {
                point2.x -= tooltipOverlay.getMeasuredWidth() / 2;
            }
        }
        a.a("arrowPosition: " + point3, new Object[0]);
        a.a("centerPosition: " + pointF, new Object[0]);
        a.a("contentPosition: " + point2, new Object[0]);
        if (z10) {
            int i19 = point2.x;
            int i20 = point2.y;
            Rect rect2 = new Rect(i19, i20, measuredWidth + i19, measuredHeight + i20);
            int i21 = (int) this.mSizeTolerance;
            if (!rect.contains(rect2.left + i21, rect2.top + i21, rect2.right - i21, rect2.bottom - i21)) {
                a.b("content won't fit! " + rect + ", " + rect2, new Object[0]);
                return findPosition(view, view2, point, arrayList, layoutParams, z10);
            }
        }
        return new Positions(rect, new PointF(point3), pointF, new PointF(point2), gravity, layoutParams);
    }

    static /* synthetic */ Positions findPosition$default(Tooltip tooltip, View view, View view2, Point point, ArrayList arrayList, WindowManager.LayoutParams layoutParams, boolean z10, int i10, Object obj) {
        if ((i10 & 32) != 0) {
            z10 = false;
        }
        return tooltip.findPosition(view, view2, point, arrayList, layoutParams, z10);
    }

    private final Tooltip invokePopup(Positions positions) {
        int i10;
        View view;
        PointF pointF = null;
        if (positions != null) {
            this.isShowing = true;
            this.mCurrentPosition = positions;
            setupAnimation(positions.getGravity());
            if (this.mHasAnchorView) {
                WeakReference<View> weakReference = this.mAnchorView;
                if (weakReference != null) {
                    view = weakReference.get();
                } else {
                    view = null;
                }
                if (view != null) {
                    WeakReference<View> weakReference2 = this.mAnchorView;
                    if (weakReference2 == null) {
                        r.r();
                    }
                    View view2 = weakReference2.get();
                    if (view2 == null) {
                        r.r();
                    }
                    r.c(view2, "mAnchorView!!.get()!!");
                    setupListeners(view2);
                }
            }
            TooltipTextDrawable tooltipTextDrawable = this.mDrawable;
            if (tooltipTextDrawable != null) {
                Gravity gravity = positions.getGravity();
                boolean z10 = this.mShowArrow;
                if (!z10) {
                    i10 = 0;
                } else {
                    i10 = this.mPadding / 2;
                }
                if (z10) {
                    pointF = new PointF(positions.getArrowPointX(), positions.getArrowPointY());
                }
                tooltipTextDrawable.setAnchor(gravity, i10, pointF);
            }
            offsetBy(0.0f, 0.0f);
            positions.getParams().packageName = this.context.getPackageName();
            TooltipViewContainer tooltipViewContainer = this.mPopupView;
            if (tooltipViewContainer != null) {
                tooltipViewContainer.setFitsSystemWindows(this.mLayoutInsetDecor);
            }
            this.windowManager.addView(this.mPopupView, positions.getParams());
            fadeIn();
            return this;
        }
        l<? super Tooltip, e0> lVar = this.mFailureFunc;
        if (lVar != null) {
            lVar.invoke(this);
        }
        return null;
    }

    private final void preparePopup(WindowManager.LayoutParams layoutParams, Gravity gravity) {
        TooltipViewContainer tooltipViewContainer = this.mPopupView;
        if (tooltipViewContainer != null) {
            TooltipOverlay tooltipOverlay = this.mViewOverlay;
            if (tooltipOverlay != null && gravity == Gravity.CENTER) {
                tooltipViewContainer.removeView(tooltipOverlay);
                this.mViewOverlay = null;
                return;
            }
            return;
        }
        TooltipViewContainer tooltipViewContainer2 = new TooltipViewContainer(this, this.context);
        if (this.mShowOverlay && this.mViewOverlay == null) {
            TooltipOverlay tooltipOverlay2 = new TooltipOverlay(this.context, 0, this.mOverlayStyle);
            this.mViewOverlay = tooltipOverlay2;
            tooltipOverlay2.setAdjustViewBounds(true);
            tooltipOverlay2.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        }
        View contentView = LayoutInflater.from(this.context).inflate(this.mTooltipLayoutIdRes, (ViewGroup) tooltipViewContainer2, false);
        if (!this.mIsCustomView) {
            AppCompatTextView appCompatTextView = new AppCompatTextView(new d(this.context, this.mTextStyleResId));
            this.mTextView = appCompatTextView;
            appCompatTextView.setId(16908308);
            if (contentView != null) {
                ViewGroup viewGroup = (ViewGroup) contentView;
                TextView textView = this.mTextView;
                if (textView == null) {
                    r.x("mTextView");
                }
                viewGroup.addView(textView);
            } else {
                throw new TypeCastException("null cannot be cast to non-null type android.view.ViewGroup");
            }
        }
        Animation animation = this.mFloatingAnimation;
        if (animation != null) {
            r.c(contentView, "contentView");
            int radius = animation.getRadius();
            contentView.setPadding(radius, radius, radius, radius);
        }
        View findViewById = contentView.findViewById(this.mTextViewIdRes);
        r.c(findViewById, "contentView.findViewById(mTextViewIdRes)");
        TextView textView2 = (TextView) findViewById;
        this.mTextView = textView2;
        if (textView2 == null) {
            r.x("mTextView");
        }
        TooltipTextDrawable tooltipTextDrawable = this.mDrawable;
        if (tooltipTextDrawable != null) {
            textView2.setBackground(tooltipTextDrawable);
        }
        if (this.mShowArrow) {
            int i10 = this.mPadding;
            textView2.setPadding(i10, i10, i10, i10);
        } else {
            int i11 = this.mPadding;
            textView2.setPadding(i11 / 2, i11 / 2, i11 / 2, i11 / 2);
        }
        CharSequence charSequence = this.mText;
        if (!(charSequence instanceof Spannable)) {
            if (charSequence != null) {
                charSequence = Html.fromHtml((String) charSequence);
            } else {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.String");
            }
        }
        textView2.setText(charSequence);
        Integer num = this.mMaxWidth;
        if (num != null) {
            textView2.setMaxWidth(num.intValue());
        }
        Typeface typeface = this.mTypeface;
        if (typeface != null) {
            textView2.setTypeface(typeface);
        }
        TooltipOverlay tooltipOverlay3 = this.mViewOverlay;
        if (tooltipOverlay3 != null) {
            tooltipViewContainer2.addView(tooltipOverlay3, new FrameLayout.LayoutParams(-2, -2));
        }
        tooltipViewContainer2.addView(contentView, new FrameLayout.LayoutParams(-2, -2));
        tooltipViewContainer2.setMeasureAllChildren(true);
        tooltipViewContainer2.measure(0, 0);
        a.c("viewContainer size: " + tooltipViewContainer2.getMeasuredWidth() + ", " + tooltipViewContainer2.getMeasuredHeight(), new Object[0]);
        StringBuilder sb2 = new StringBuilder();
        sb2.append("contentView size: ");
        r.c(contentView, "contentView");
        sb2.append(contentView.getMeasuredWidth());
        sb2.append(", ");
        sb2.append(contentView.getMeasuredHeight());
        a.c(sb2.toString(), new Object[0]);
        TextView textView3 = this.mTextView;
        if (textView3 == null) {
            r.x("mTextView");
        }
        AttachStateChangeListener attachStateChangeListener = new AttachStateChangeListener();
        attachStateChangeListener.onViewAttachedToWindow(new Tooltip$$special$$inlined$addOnAttachStateChangeListener$lambda$1(this));
        attachStateChangeListener.onViewDetachedFromWindow(new Tooltip$$special$$inlined$addOnAttachStateChangeListener$lambda$2(this));
        textView3.addOnAttachStateChangeListener(attachStateChangeListener);
        this.mContentView = contentView;
        this.mPopupView = tooltipViewContainer2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void removeCallbacks() {
        this.mHandler.removeCallbacks(this.hideRunnable);
        this.mHandler.removeCallbacks(this.activateRunnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void removeListeners(View view) {
        ViewTreeObserver viewTreeObserver;
        if (this.mFollowAnchor && view != null && (viewTreeObserver = view.getViewTreeObserver()) != null) {
            viewTreeObserver.removeOnPreDrawListener(this.predrawListener);
        }
    }

    private final void setupAnimation(Gravity gravity) {
        Animation animation;
        int direction;
        String str;
        TextView textView = this.mTextView;
        if (textView == null) {
            r.x("mTextView");
        }
        View view = this.mContentView;
        if (view == null) {
            r.x("mContentView");
        }
        if (textView != view && (animation = this.mFloatingAnimation) != null) {
            if (animation == null) {
                r.r();
            }
            int radius = animation.getRadius();
            Animation animation2 = this.mFloatingAnimation;
            if (animation2 == null) {
                r.r();
            }
            long duration = animation2.getDuration();
            Animation animation3 = this.mFloatingAnimation;
            if (animation3 == null) {
                r.r();
            }
            if (animation3.getDirection() == 0) {
                if (gravity != Gravity.TOP && gravity != Gravity.BOTTOM) {
                    direction = 1;
                } else {
                    direction = 2;
                }
            } else {
                Animation animation4 = this.mFloatingAnimation;
                if (animation4 == null) {
                    r.r();
                }
                direction = animation4.getDirection();
            }
            if (direction == 2) {
                str = "translationY";
            } else {
                str = "translationX";
            }
            TextView textView2 = this.mTextView;
            if (textView2 == null) {
                r.x("mTextView");
            }
            float f10 = radius;
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(textView2, str, -f10, f10);
            this.mAnimator = ofFloat;
            if (ofFloat == null) {
                r.r();
            }
            ofFloat.setDuration(duration);
            ofFloat.setInterpolator(new AccelerateDecelerateInterpolator());
            ofFloat.setRepeatCount(-1);
            ofFloat.setRepeatMode(2);
        }
    }

    private final void setupListeners(View view) {
        AttachStateChangeListener attachStateChangeListener = new AttachStateChangeListener();
        attachStateChangeListener.onViewDetachedFromWindow(new Tooltip$setupListeners$$inlined$addOnAttachStateChangeListener$lambda$1(this));
        view.addOnAttachStateChangeListener(attachStateChangeListener);
        if (this.mFollowAnchor) {
            view.getViewTreeObserver().addOnPreDrawListener(this.predrawListener);
        }
    }

    public static /* synthetic */ void show$default(Tooltip tooltip, View view, Gravity gravity, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        tooltip.show(view, gravity, z10);
    }

    public final void dismiss() {
        View view;
        if (this.isShowing && this.mPopupView != null) {
            WeakReference<View> weakReference = this.mAnchorView;
            if (weakReference != null) {
                view = weakReference.get();
            } else {
                view = null;
            }
            removeListeners(view);
            removeCallbacks();
            this.windowManager.removeView(this.mPopupView);
            a.d("dismiss: " + this.mPopupView, new Object[0]);
            this.mPopupView = null;
            this.isShowing = false;
            this.isVisible = false;
            l<? super Tooltip, e0> lVar = this.mHiddenFunc;
            if (lVar != null) {
                lVar.invoke(this);
            }
        }
    }

    public final Tooltip doOnFailure(l<? super Tooltip, e0> lVar) {
        this.mFailureFunc = lVar;
        return this;
    }

    public final Tooltip doOnHidden(l<? super Tooltip, e0> lVar) {
        this.mHiddenFunc = lVar;
        return this;
    }

    public final Tooltip doOnPrepare(l<? super Tooltip, e0> lVar) {
        this.mPrepareFun = lVar;
        return this;
    }

    public final Tooltip doOnShown(l<? super Tooltip, e0> lVar) {
        this.mShownFunc = lVar;
        return this;
    }

    public final View getContentView() {
        View view = this.mContentView;
        if (view == null) {
            r.x("mContentView");
        }
        return view;
    }

    public final Gravity getGravity() {
        Positions positions = this.mCurrentPosition;
        if (positions != null) {
            return positions.getGravity();
        }
        return null;
    }

    public final float getOffsetX() {
        Positions positions = this.mCurrentPosition;
        if (positions != null) {
            return positions.getMOffsetX();
        }
        return 0.0f;
    }

    public final float getOffsetY() {
        Positions positions = this.mCurrentPosition;
        if (positions != null) {
            return positions.getMOffsetY();
        }
        return 0.0f;
    }

    public final CharSequence getText() {
        return this.mText;
    }

    public final void hide() {
        a.c("hide", new Object[0]);
        if (!this.isShowing) {
            return;
        }
        fadeOut();
    }

    public final boolean isShowing() {
        return this.isShowing;
    }

    public final void offsetBy(float f10, float f11) {
        if (this.isShowing && this.mPopupView != null && this.mCurrentPosition != null) {
            a.c("offsetBy(" + f10 + ", " + f11 + ')', new Object[0]);
            Positions positions = this.mCurrentPosition;
            if (positions == null) {
                r.r();
            }
            positions.offsetBy(f10, f11);
            View view = this.mContentView;
            if (view == null) {
                r.x("mContentView");
            }
            Positions positions2 = this.mCurrentPosition;
            if (positions2 == null) {
                r.r();
            }
            view.setTranslationX(positions2.getContentPointX());
            View view2 = this.mContentView;
            if (view2 == null) {
                r.x("mContentView");
            }
            Positions positions3 = this.mCurrentPosition;
            if (positions3 == null) {
                r.r();
            }
            view2.setTranslationY(positions3.getContentPointY());
            TooltipOverlay tooltipOverlay = this.mViewOverlay;
            if (tooltipOverlay != null) {
                Positions positions4 = this.mCurrentPosition;
                if (positions4 == null) {
                    r.r();
                }
                tooltipOverlay.setTranslationX(positions4.getCenterPointX() - (tooltipOverlay.getMeasuredWidth() / 2));
                Positions positions5 = this.mCurrentPosition;
                if (positions5 == null) {
                    r.r();
                }
                tooltipOverlay.setTranslationY(positions5.getCenterPointY() - (tooltipOverlay.getMeasuredHeight() / 2));
            }
        }
    }

    public final void offsetTo(float f10, float f11) {
        if (this.isShowing && this.mPopupView != null && this.mCurrentPosition != null) {
            a.c("offsetTo(" + f10 + ", " + f11 + ')', new Object[0]);
            Positions positions = this.mCurrentPosition;
            if (positions == null) {
                r.r();
            }
            positions.offsetTo(f10, f11);
            View view = this.mContentView;
            if (view == null) {
                r.x("mContentView");
            }
            Positions positions2 = this.mCurrentPosition;
            if (positions2 == null) {
                r.r();
            }
            view.setTranslationX(positions2.getContentPointX());
            View view2 = this.mContentView;
            if (view2 == null) {
                r.x("mContentView");
            }
            Positions positions3 = this.mCurrentPosition;
            if (positions3 == null) {
                r.r();
            }
            view2.setTranslationY(positions3.getContentPointY());
            TooltipOverlay tooltipOverlay = this.mViewOverlay;
            if (tooltipOverlay != null) {
                Positions positions4 = this.mCurrentPosition;
                if (positions4 == null) {
                    r.r();
                }
                tooltipOverlay.setTranslationX(positions4.getCenterPointX() - (tooltipOverlay.getMeasuredWidth() / 2));
                Positions positions5 = this.mCurrentPosition;
                if (positions5 == null) {
                    r.r();
                }
                tooltipOverlay.setTranslationY(positions5.getCenterPointY() - (tooltipOverlay.getMeasuredHeight() / 2));
            }
        }
    }

    public final void setOffsetX(float f10) {
        this.offsetX = f10;
    }

    public final void setOffsetY(float f10) {
        this.offsetY = f10;
    }

    public final void show(View parent, Gravity gravity, boolean z10) {
        Collection f02;
        View view;
        r.h(parent, "parent");
        r.h(gravity, "gravity");
        if (!this.isShowing) {
            View view2 = null;
            if (this.mHasAnchorView) {
                WeakReference<View> weakReference = this.mAnchorView;
                if (weakReference != null) {
                    view = weakReference.get();
                } else {
                    view = null;
                }
                if (view == null) {
                    return;
                }
            }
            this.isVisible = false;
            IBinder windowToken = parent.getWindowToken();
            r.c(windowToken, "parent.windowToken");
            WindowManager.LayoutParams createPopupLayoutParams = createPopupLayoutParams(windowToken);
            preparePopup(createPopupLayoutParams, gravity);
            f02 = z.f0(this.mGravities, new ArrayList());
            ArrayList<Gravity> arrayList = (ArrayList) f02;
            arrayList.remove(gravity);
            arrayList.add(0, gravity);
            l<? super Tooltip, e0> lVar = this.mPrepareFun;
            if (lVar != null) {
                lVar.invoke(this);
            }
            WeakReference<View> weakReference2 = this.mAnchorView;
            if (weakReference2 != null) {
                view2 = weakReference2.get();
            }
            invokePopup(findPosition(parent, view2, this.mAnchorPoint, arrayList, createPopupLayoutParams, z10));
        }
    }

    public final void update(CharSequence charSequence) {
        this.mText = charSequence;
        if (!this.isShowing || this.mPopupView == null) {
            return;
        }
        TextView textView = this.mTextView;
        if (textView == null) {
            r.x("mTextView");
        }
        if (!(charSequence instanceof Spannable)) {
            if (charSequence != null) {
                charSequence = Html.fromHtml((String) charSequence);
            } else {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.String");
            }
        }
        textView.setText(charSequence);
    }

    public final void update(int i10) {
        update(this.context.getResources().getString(i10));
    }

    public /* synthetic */ Tooltip(Context context, Builder builder, j jVar) {
        this(context, builder);
    }
}
