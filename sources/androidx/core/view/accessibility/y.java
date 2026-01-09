package androidx.core.view.accessibility;

import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.core.R$id;
import androidx.core.view.accessibility.b0;
import com.facebook.spectrum.image.ImageSize;
import com.google.api.client.googleapis.media.MediaHttpUploader;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import com.ironsource.b9;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import okhttp3.internal.http2.Http2;
/* compiled from: AccessibilityNodeInfoCompat.java */
/* loaded from: classes.dex */
public class y {

    /* renamed from: d  reason: collision with root package name */
    private static int f4811d;

    /* renamed from: a  reason: collision with root package name */
    private final AccessibilityNodeInfo f4812a;

    /* renamed from: b  reason: collision with root package name */
    public int f4813b = -1;

    /* renamed from: c  reason: collision with root package name */
    private int f4814c = -1;

    /* compiled from: AccessibilityNodeInfoCompat.java */
    /* loaded from: classes.dex */
    public static class a {
        public static final a A;
        public static final a B;
        public static final a C;
        public static final a D;
        public static final a E;
        public static final a F;
        public static final a G;
        public static final a H;
        public static final a I;
        public static final a J;
        public static final a K;
        public static final a L;
        public static final a M;
        public static final a N;
        public static final a O;
        public static final a P;
        public static final a Q;
        public static final a R;
        public static final a S;
        public static final a T;
        public static final a U;

        /* renamed from: e  reason: collision with root package name */
        public static final a f4815e = new a(1, null);

        /* renamed from: f  reason: collision with root package name */
        public static final a f4816f = new a(2, null);

        /* renamed from: g  reason: collision with root package name */
        public static final a f4817g = new a(4, null);

        /* renamed from: h  reason: collision with root package name */
        public static final a f4818h = new a(8, null);

        /* renamed from: i  reason: collision with root package name */
        public static final a f4819i = new a(16, null);

        /* renamed from: j  reason: collision with root package name */
        public static final a f4820j = new a(32, null);

        /* renamed from: k  reason: collision with root package name */
        public static final a f4821k = new a(64, null);

        /* renamed from: l  reason: collision with root package name */
        public static final a f4822l = new a(128, null);

        /* renamed from: m  reason: collision with root package name */
        public static final a f4823m = new a(256, (CharSequence) null, b0.b.class);

        /* renamed from: n  reason: collision with root package name */
        public static final a f4824n = new a(512, (CharSequence) null, b0.b.class);

        /* renamed from: o  reason: collision with root package name */
        public static final a f4825o = new a(1024, (CharSequence) null, b0.c.class);

        /* renamed from: p  reason: collision with root package name */
        public static final a f4826p = new a(2048, (CharSequence) null, b0.c.class);

        /* renamed from: q  reason: collision with root package name */
        public static final a f4827q = new a(4096, null);

        /* renamed from: r  reason: collision with root package name */
        public static final a f4828r = new a(UserMetadata.MAX_INTERNAL_KEY_SIZE, null);

        /* renamed from: s  reason: collision with root package name */
        public static final a f4829s = new a(Http2.INITIAL_MAX_FRAME_SIZE, null);

        /* renamed from: t  reason: collision with root package name */
        public static final a f4830t = new a(32768, null);

        /* renamed from: u  reason: collision with root package name */
        public static final a f4831u = new a(ImageSize.MAX_IMAGE_SIDE_DIMENSION, null);

        /* renamed from: v  reason: collision with root package name */
        public static final a f4832v = new a(131072, (CharSequence) null, b0.g.class);

        /* renamed from: w  reason: collision with root package name */
        public static final a f4833w = new a(MediaHttpUploader.MINIMUM_CHUNK_SIZE, null);

        /* renamed from: x  reason: collision with root package name */
        public static final a f4834x = new a(524288, null);

        /* renamed from: y  reason: collision with root package name */
        public static final a f4835y = new a(1048576, null);

        /* renamed from: z  reason: collision with root package name */
        public static final a f4836z = new a(2097152, (CharSequence) null, b0.h.class);

        /* renamed from: a  reason: collision with root package name */
        final Object f4837a;

        /* renamed from: b  reason: collision with root package name */
        private final int f4838b;

        /* renamed from: c  reason: collision with root package name */
        private final Class<? extends b0.a> f4839c;

        /* renamed from: d  reason: collision with root package name */
        protected final b0 f4840d;

        static {
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction2;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction3;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction4;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction5;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction6;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction7;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction8;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction9;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction10;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction11;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction12;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction13;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction14;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction15;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction16;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction17;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction18;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction19;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction20;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction21;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction22;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction23;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction24;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction25 = null;
            int i10 = Build.VERSION.SDK_INT;
            A = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_ON_SCREEN, 16908342, null, null, null);
            B = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_TO_POSITION, 16908343, null, null, b0.e.class);
            C = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_UP, 16908344, null, null, null);
            D = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_LEFT, 16908345, null, null, null);
            E = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_DOWN, 16908346, null, null, null);
            F = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_RIGHT, 16908347, null, null, null);
            if (i10 >= 29) {
                accessibilityAction24 = AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_UP;
                accessibilityAction = accessibilityAction24;
            } else {
                accessibilityAction = null;
            }
            G = new a(accessibilityAction, 16908358, null, null, null);
            if (i10 >= 29) {
                accessibilityAction23 = AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_DOWN;
                accessibilityAction2 = accessibilityAction23;
            } else {
                accessibilityAction2 = null;
            }
            H = new a(accessibilityAction2, 16908359, null, null, null);
            if (i10 >= 29) {
                accessibilityAction22 = AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_LEFT;
                accessibilityAction3 = accessibilityAction22;
            } else {
                accessibilityAction3 = null;
            }
            I = new a(accessibilityAction3, 16908360, null, null, null);
            if (i10 >= 29) {
                accessibilityAction21 = AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_RIGHT;
                accessibilityAction4 = accessibilityAction21;
            } else {
                accessibilityAction4 = null;
            }
            J = new a(accessibilityAction4, 16908361, null, null, null);
            K = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_CONTEXT_CLICK, 16908348, null, null, null);
            L = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SET_PROGRESS, 16908349, null, null, b0.f.class);
            if (i10 >= 26) {
                accessibilityAction20 = AccessibilityNodeInfo.AccessibilityAction.ACTION_MOVE_WINDOW;
                accessibilityAction5 = accessibilityAction20;
            } else {
                accessibilityAction5 = null;
            }
            M = new a(accessibilityAction5, 16908354, null, null, b0.d.class);
            if (i10 >= 28) {
                accessibilityAction19 = AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TOOLTIP;
                accessibilityAction6 = accessibilityAction19;
            } else {
                accessibilityAction6 = null;
            }
            N = new a(accessibilityAction6, 16908356, null, null, null);
            if (i10 >= 28) {
                accessibilityAction18 = AccessibilityNodeInfo.AccessibilityAction.ACTION_HIDE_TOOLTIP;
                accessibilityAction7 = accessibilityAction18;
            } else {
                accessibilityAction7 = null;
            }
            O = new a(accessibilityAction7, 16908357, null, null, null);
            if (i10 >= 30) {
                accessibilityAction17 = AccessibilityNodeInfo.AccessibilityAction.ACTION_PRESS_AND_HOLD;
                accessibilityAction8 = accessibilityAction17;
            } else {
                accessibilityAction8 = null;
            }
            P = new a(accessibilityAction8, 16908362, null, null, null);
            if (i10 >= 30) {
                accessibilityAction16 = AccessibilityNodeInfo.AccessibilityAction.ACTION_IME_ENTER;
                accessibilityAction9 = accessibilityAction16;
            } else {
                accessibilityAction9 = null;
            }
            Q = new a(accessibilityAction9, 16908372, null, null, null);
            if (i10 >= 32) {
                accessibilityAction15 = AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_START;
                accessibilityAction10 = accessibilityAction15;
            } else {
                accessibilityAction10 = null;
            }
            R = new a(accessibilityAction10, 16908373, null, null, null);
            if (i10 >= 32) {
                accessibilityAction14 = AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_DROP;
                accessibilityAction11 = accessibilityAction14;
            } else {
                accessibilityAction11 = null;
            }
            S = new a(accessibilityAction11, 16908374, null, null, null);
            if (i10 >= 32) {
                accessibilityAction13 = AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_CANCEL;
                accessibilityAction12 = accessibilityAction13;
            } else {
                accessibilityAction12 = null;
            }
            T = new a(accessibilityAction12, 16908375, null, null, null);
            if (i10 >= 33) {
                accessibilityAction25 = AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TEXT_SUGGESTIONS;
            }
            U = new a(accessibilityAction25, 16908376, null, null, null);
        }

        public a(int i10, CharSequence charSequence) {
            this(null, i10, charSequence, null, null);
        }

        public a a(CharSequence charSequence, b0 b0Var) {
            return new a(null, this.f4838b, charSequence, b0Var, this.f4839c);
        }

        public int b() {
            return ((AccessibilityNodeInfo.AccessibilityAction) this.f4837a).getId();
        }

        public CharSequence c() {
            return ((AccessibilityNodeInfo.AccessibilityAction) this.f4837a).getLabel();
        }

        public boolean d(View view, Bundle bundle) {
            String name;
            b0.a newInstance;
            if (this.f4840d == null) {
                return false;
            }
            Class<? extends b0.a> cls = this.f4839c;
            b0.a aVar = null;
            if (cls != null) {
                try {
                    newInstance = cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                } catch (Exception e10) {
                    e = e10;
                }
                try {
                    newInstance.a(bundle);
                    aVar = newInstance;
                } catch (Exception e11) {
                    e = e11;
                    aVar = newInstance;
                    Class<? extends b0.a> cls2 = this.f4839c;
                    if (cls2 == null) {
                        name = "null";
                    } else {
                        name = cls2.getName();
                    }
                    Log.e("A11yActionCompat", "Failed to execute command with argument class ViewCommandArgument: " + name, e);
                    return this.f4840d.a(view, aVar);
                }
            }
            return this.f4840d.a(view, aVar);
        }

        public boolean equals(Object obj) {
            if (obj == null || !(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            Object obj2 = this.f4837a;
            if (obj2 == null) {
                if (aVar.f4837a != null) {
                    return false;
                }
                return true;
            } else if (!obj2.equals(aVar.f4837a)) {
                return false;
            } else {
                return true;
            }
        }

        public int hashCode() {
            Object obj = this.f4837a;
            if (obj != null) {
                return obj.hashCode();
            }
            return 0;
        }

        public a(int i10, CharSequence charSequence, b0 b0Var) {
            this(null, i10, charSequence, b0Var, null);
        }

        a(Object obj) {
            this(obj, 0, null, null, null);
        }

        private a(int i10, CharSequence charSequence, Class<? extends b0.a> cls) {
            this(null, i10, charSequence, null, cls);
        }

        a(Object obj, int i10, CharSequence charSequence, b0 b0Var, Class<? extends b0.a> cls) {
            this.f4838b = i10;
            this.f4840d = b0Var;
            if (obj == null) {
                this.f4837a = new AccessibilityNodeInfo.AccessibilityAction(i10, charSequence);
            } else {
                this.f4837a = obj;
            }
            this.f4839c = cls;
        }
    }

    /* compiled from: AccessibilityNodeInfoCompat.java */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        final Object f4841a;

        b(Object obj) {
            this.f4841a = obj;
        }

        public static b a(int i10, int i11, boolean z10, int i12) {
            return new b(AccessibilityNodeInfo.CollectionInfo.obtain(i10, i11, z10, i12));
        }
    }

    /* compiled from: AccessibilityNodeInfoCompat.java */
    /* loaded from: classes.dex */
    public static class c {

        /* renamed from: a  reason: collision with root package name */
        final Object f4842a;

        c(Object obj) {
            this.f4842a = obj;
        }

        public static c a(int i10, int i11, int i12, int i13, boolean z10, boolean z11) {
            return new c(AccessibilityNodeInfo.CollectionItemInfo.obtain(i10, i11, i12, i13, z10, z11));
        }
    }

    private y(AccessibilityNodeInfo accessibilityNodeInfo) {
        this.f4812a = accessibilityNodeInfo;
    }

    private int A(ClickableSpan clickableSpan, SparseArray<WeakReference<ClickableSpan>> sparseArray) {
        if (sparseArray != null) {
            for (int i10 = 0; i10 < sparseArray.size(); i10++) {
                if (clickableSpan.equals(sparseArray.valueAt(i10).get())) {
                    return sparseArray.keyAt(i10);
                }
            }
        }
        int i11 = f4811d;
        f4811d = i11 + 1;
        return i11;
    }

    public static y F0(AccessibilityNodeInfo accessibilityNodeInfo) {
        return new y(accessibilityNodeInfo);
    }

    public static y O() {
        return F0(AccessibilityNodeInfo.obtain());
    }

    public static y P(View view) {
        return F0(AccessibilityNodeInfo.obtain(view));
    }

    public static y Q(y yVar) {
        return F0(AccessibilityNodeInfo.obtain(yVar.f4812a));
    }

    private void U(View view) {
        SparseArray<WeakReference<ClickableSpan>> v10 = v(view);
        if (v10 != null) {
            ArrayList arrayList = new ArrayList();
            for (int i10 = 0; i10 < v10.size(); i10++) {
                if (v10.valueAt(i10).get() == null) {
                    arrayList.add(Integer.valueOf(i10));
                }
            }
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                v10.remove(((Integer) arrayList.get(i11)).intValue());
            }
        }
    }

    private void W(int i10, boolean z10) {
        Bundle s10 = s();
        if (s10 != null) {
            int i11 = s10.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & (~i10);
            if (!z10) {
                i10 = 0;
            }
            s10.putInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", i10 | i11);
        }
    }

    private void e(ClickableSpan clickableSpan, Spanned spanned, int i10) {
        h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY").add(Integer.valueOf(spanned.getSpanStart(clickableSpan)));
        h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY").add(Integer.valueOf(spanned.getSpanEnd(clickableSpan)));
        h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY").add(Integer.valueOf(spanned.getSpanFlags(clickableSpan)));
        h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY").add(Integer.valueOf(i10));
    }

    private void g() {
        this.f4812a.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY");
        this.f4812a.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY");
        this.f4812a.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY");
        this.f4812a.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY");
    }

    private List<Integer> h(String str) {
        ArrayList<Integer> integerArrayList = this.f4812a.getExtras().getIntegerArrayList(str);
        if (integerArrayList == null) {
            ArrayList<Integer> arrayList = new ArrayList<>();
            this.f4812a.getExtras().putIntegerArrayList(str, arrayList);
            return arrayList;
        }
        return integerArrayList;
    }

    private static String j(int i10) {
        if (i10 != 1) {
            if (i10 != 2) {
                switch (i10) {
                    case 4:
                        return "ACTION_SELECT";
                    case 8:
                        return "ACTION_CLEAR_SELECTION";
                    case 16:
                        return "ACTION_CLICK";
                    case 32:
                        return "ACTION_LONG_CLICK";
                    case 64:
                        return "ACTION_ACCESSIBILITY_FOCUS";
                    case 128:
                        return "ACTION_CLEAR_ACCESSIBILITY_FOCUS";
                    case 256:
                        return "ACTION_NEXT_AT_MOVEMENT_GRANULARITY";
                    case 512:
                        return "ACTION_PREVIOUS_AT_MOVEMENT_GRANULARITY";
                    case 1024:
                        return "ACTION_NEXT_HTML_ELEMENT";
                    case 2048:
                        return "ACTION_PREVIOUS_HTML_ELEMENT";
                    case 4096:
                        return "ACTION_SCROLL_FORWARD";
                    case UserMetadata.MAX_INTERNAL_KEY_SIZE /* 8192 */:
                        return "ACTION_SCROLL_BACKWARD";
                    case Http2.INITIAL_MAX_FRAME_SIZE /* 16384 */:
                        return "ACTION_COPY";
                    case 32768:
                        return "ACTION_PASTE";
                    case ImageSize.MAX_IMAGE_SIDE_DIMENSION /* 65536 */:
                        return "ACTION_CUT";
                    case 131072:
                        return "ACTION_SET_SELECTION";
                    case MediaHttpUploader.MINIMUM_CHUNK_SIZE /* 262144 */:
                        return "ACTION_EXPAND";
                    case 524288:
                        return "ACTION_COLLAPSE";
                    case 2097152:
                        return "ACTION_SET_TEXT";
                    case 16908354:
                        return "ACTION_MOVE_WINDOW";
                    default:
                        switch (i10) {
                            case 16908342:
                                return "ACTION_SHOW_ON_SCREEN";
                            case 16908343:
                                return "ACTION_SCROLL_TO_POSITION";
                            case 16908344:
                                return "ACTION_SCROLL_UP";
                            case 16908345:
                                return "ACTION_SCROLL_LEFT";
                            case 16908346:
                                return "ACTION_SCROLL_DOWN";
                            case 16908347:
                                return "ACTION_SCROLL_RIGHT";
                            case 16908348:
                                return "ACTION_CONTEXT_CLICK";
                            case 16908349:
                                return "ACTION_SET_PROGRESS";
                            default:
                                switch (i10) {
                                    case 16908356:
                                        return "ACTION_SHOW_TOOLTIP";
                                    case 16908357:
                                        return "ACTION_HIDE_TOOLTIP";
                                    case 16908358:
                                        return "ACTION_PAGE_UP";
                                    case 16908359:
                                        return "ACTION_PAGE_DOWN";
                                    case 16908360:
                                        return "ACTION_PAGE_LEFT";
                                    case 16908361:
                                        return "ACTION_PAGE_RIGHT";
                                    case 16908362:
                                        return "ACTION_PRESS_AND_HOLD";
                                    default:
                                        switch (i10) {
                                            case 16908372:
                                                return "ACTION_IME_ENTER";
                                            case 16908373:
                                                return "ACTION_DRAG_START";
                                            case 16908374:
                                                return "ACTION_DRAG_DROP";
                                            case 16908375:
                                                return "ACTION_DRAG_CANCEL";
                                            default:
                                                return "ACTION_UNKNOWN";
                                        }
                                }
                        }
                }
            }
            return "ACTION_CLEAR_FOCUS";
        }
        return "ACTION_FOCUS";
    }

    private boolean l(int i10) {
        Bundle s10 = s();
        if (s10 == null || (s10.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & i10) != i10) {
            return false;
        }
        return true;
    }

    public static ClickableSpan[] q(CharSequence charSequence) {
        if (charSequence instanceof Spanned) {
            return (ClickableSpan[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), ClickableSpan.class);
        }
        return null;
    }

    private SparseArray<WeakReference<ClickableSpan>> t(View view) {
        SparseArray<WeakReference<ClickableSpan>> v10 = v(view);
        if (v10 == null) {
            SparseArray<WeakReference<ClickableSpan>> sparseArray = new SparseArray<>();
            view.setTag(R$id.tag_accessibility_clickable_spans, sparseArray);
            return sparseArray;
        }
        return v10;
    }

    private SparseArray<WeakReference<ClickableSpan>> v(View view) {
        return (SparseArray) view.getTag(R$id.tag_accessibility_clickable_spans);
    }

    private boolean z() {
        return !h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY").isEmpty();
    }

    public void A0(CharSequence charSequence) {
        if (androidx.core.os.a.b()) {
            this.f4812a.setStateDescription(charSequence);
        } else {
            this.f4812a.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY", charSequence);
        }
    }

    public boolean B() {
        return this.f4812a.isAccessibilityFocused();
    }

    public void B0(CharSequence charSequence) {
        this.f4812a.setText(charSequence);
    }

    public boolean C() {
        return this.f4812a.isCheckable();
    }

    public void C0(View view) {
        this.f4812a.setTraversalAfter(view);
    }

    public boolean D() {
        return this.f4812a.isChecked();
    }

    public void D0(boolean z10) {
        this.f4812a.setVisibleToUser(z10);
    }

    public boolean E() {
        return this.f4812a.isClickable();
    }

    public AccessibilityNodeInfo E0() {
        return this.f4812a;
    }

    public boolean F() {
        return this.f4812a.isEnabled();
    }

    public boolean G() {
        return this.f4812a.isFocusable();
    }

    public boolean H() {
        return this.f4812a.isFocused();
    }

    public boolean I() {
        return this.f4812a.isLongClickable();
    }

    public boolean J() {
        return this.f4812a.isPassword();
    }

    public boolean K() {
        return this.f4812a.isScrollable();
    }

    public boolean L() {
        return this.f4812a.isSelected();
    }

    public boolean M() {
        boolean isShowingHintText;
        if (Build.VERSION.SDK_INT >= 26) {
            isShowingHintText = this.f4812a.isShowingHintText();
            return isShowingHintText;
        }
        return l(4);
    }

    public boolean N() {
        return this.f4812a.isVisibleToUser();
    }

    public boolean R(int i10, Bundle bundle) {
        return this.f4812a.performAction(i10, bundle);
    }

    public void S() {
        this.f4812a.recycle();
    }

    public boolean T(a aVar) {
        return this.f4812a.removeAction((AccessibilityNodeInfo.AccessibilityAction) aVar.f4837a);
    }

    public void V(boolean z10) {
        this.f4812a.setAccessibilityFocused(z10);
    }

    @Deprecated
    public void X(Rect rect) {
        this.f4812a.setBoundsInParent(rect);
    }

    public void Y(Rect rect) {
        this.f4812a.setBoundsInScreen(rect);
    }

    public void Z(boolean z10) {
        this.f4812a.setCheckable(z10);
    }

    public void a(int i10) {
        this.f4812a.addAction(i10);
    }

    public void a0(boolean z10) {
        this.f4812a.setChecked(z10);
    }

    public void b(a aVar) {
        this.f4812a.addAction((AccessibilityNodeInfo.AccessibilityAction) aVar.f4837a);
    }

    public void b0(CharSequence charSequence) {
        this.f4812a.setClassName(charSequence);
    }

    public void c(View view) {
        this.f4812a.addChild(view);
    }

    public void c0(boolean z10) {
        this.f4812a.setClickable(z10);
    }

    public void d(View view, int i10) {
        this.f4812a.addChild(view, i10);
    }

    public void d0(Object obj) {
        AccessibilityNodeInfo.CollectionInfo collectionInfo;
        AccessibilityNodeInfo accessibilityNodeInfo = this.f4812a;
        if (obj == null) {
            collectionInfo = null;
        } else {
            collectionInfo = (AccessibilityNodeInfo.CollectionInfo) ((b) obj).f4841a;
        }
        accessibilityNodeInfo.setCollectionInfo(collectionInfo);
    }

    public void e0(Object obj) {
        AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo;
        AccessibilityNodeInfo accessibilityNodeInfo = this.f4812a;
        if (obj == null) {
            collectionItemInfo = null;
        } else {
            collectionItemInfo = (AccessibilityNodeInfo.CollectionItemInfo) ((c) obj).f4842a;
        }
        accessibilityNodeInfo.setCollectionItemInfo(collectionItemInfo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof y)) {
            return false;
        }
        y yVar = (y) obj;
        AccessibilityNodeInfo accessibilityNodeInfo = this.f4812a;
        if (accessibilityNodeInfo == null) {
            if (yVar.f4812a != null) {
                return false;
            }
        } else if (!accessibilityNodeInfo.equals(yVar.f4812a)) {
            return false;
        }
        if (this.f4814c == yVar.f4814c && this.f4813b == yVar.f4813b) {
            return true;
        }
        return false;
    }

    public void f(CharSequence charSequence, View view) {
        if (Build.VERSION.SDK_INT < 26) {
            g();
            U(view);
            ClickableSpan[] q10 = q(charSequence);
            if (q10 != null && q10.length > 0) {
                s().putInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ACTION_ID_KEY", R$id.accessibility_action_clickable_span);
                SparseArray<WeakReference<ClickableSpan>> t10 = t(view);
                for (int i10 = 0; i10 < q10.length; i10++) {
                    int A = A(q10[i10], t10);
                    t10.put(A, new WeakReference<>(q10[i10]));
                    e(q10[i10], (Spanned) charSequence, A);
                }
            }
        }
    }

    public void f0(CharSequence charSequence) {
        this.f4812a.setContentDescription(charSequence);
    }

    public void g0(boolean z10) {
        this.f4812a.setDismissable(z10);
    }

    public void h0(boolean z10) {
        this.f4812a.setEnabled(z10);
    }

    public int hashCode() {
        AccessibilityNodeInfo accessibilityNodeInfo = this.f4812a;
        if (accessibilityNodeInfo == null) {
            return 0;
        }
        return accessibilityNodeInfo.hashCode();
    }

    public List<a> i() {
        List<AccessibilityNodeInfo.AccessibilityAction> actionList = this.f4812a.getActionList();
        if (actionList != null) {
            ArrayList arrayList = new ArrayList();
            int size = actionList.size();
            for (int i10 = 0; i10 < size; i10++) {
                arrayList.add(new a(actionList.get(i10)));
            }
            return arrayList;
        }
        return Collections.emptyList();
    }

    public void i0(CharSequence charSequence) {
        this.f4812a.setError(charSequence);
    }

    public void j0(boolean z10) {
        this.f4812a.setFocusable(z10);
    }

    @Deprecated
    public int k() {
        return this.f4812a.getActions();
    }

    public void k0(boolean z10) {
        this.f4812a.setFocused(z10);
    }

    public void l0(boolean z10) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f4812a.setHeading(z10);
        } else {
            W(2, z10);
        }
    }

    @Deprecated
    public void m(Rect rect) {
        this.f4812a.getBoundsInParent(rect);
    }

    public void m0(CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 26) {
            this.f4812a.setHintText(charSequence);
        } else {
            this.f4812a.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.HINT_TEXT_KEY", charSequence);
        }
    }

    public void n(Rect rect) {
        this.f4812a.getBoundsInScreen(rect);
    }

    public void n0(View view) {
        this.f4812a.setLabelFor(view);
    }

    public int o() {
        return this.f4812a.getChildCount();
    }

    public void o0(int i10) {
        this.f4812a.setMaxTextLength(i10);
    }

    public CharSequence p() {
        return this.f4812a.getClassName();
    }

    public void p0(CharSequence charSequence) {
        this.f4812a.setPackageName(charSequence);
    }

    public void q0(CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f4812a.setPaneTitle(charSequence);
        } else {
            this.f4812a.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.PANE_TITLE_KEY", charSequence);
        }
    }

    public CharSequence r() {
        return this.f4812a.getContentDescription();
    }

    public void r0(View view) {
        this.f4813b = -1;
        this.f4812a.setParent(view);
    }

    public Bundle s() {
        return this.f4812a.getExtras();
    }

    public void s0(View view, int i10) {
        this.f4813b = i10;
        this.f4812a.setParent(view, i10);
    }

    public void t0(CharSequence charSequence) {
        this.f4812a.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", charSequence);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        Rect rect = new Rect();
        m(rect);
        sb2.append("; boundsInParent: " + rect);
        n(rect);
        sb2.append("; boundsInScreen: " + rect);
        sb2.append("; packageName: ");
        sb2.append(u());
        sb2.append("; className: ");
        sb2.append(p());
        sb2.append("; text: ");
        sb2.append(w());
        sb2.append("; contentDescription: ");
        sb2.append(r());
        sb2.append("; viewId: ");
        sb2.append(y());
        sb2.append("; uniqueId: ");
        sb2.append(x());
        sb2.append("; checkable: ");
        sb2.append(C());
        sb2.append("; checked: ");
        sb2.append(D());
        sb2.append("; focusable: ");
        sb2.append(G());
        sb2.append("; focused: ");
        sb2.append(H());
        sb2.append("; selected: ");
        sb2.append(L());
        sb2.append("; clickable: ");
        sb2.append(E());
        sb2.append("; longClickable: ");
        sb2.append(I());
        sb2.append("; enabled: ");
        sb2.append(F());
        sb2.append("; password: ");
        sb2.append(J());
        sb2.append("; scrollable: " + K());
        sb2.append("; [");
        List<a> i10 = i();
        for (int i11 = 0; i11 < i10.size(); i11++) {
            a aVar = i10.get(i11);
            String j10 = j(aVar.b());
            if (j10.equals("ACTION_UNKNOWN") && aVar.c() != null) {
                j10 = aVar.c().toString();
            }
            sb2.append(j10);
            if (i11 != i10.size() - 1) {
                sb2.append(", ");
            }
        }
        sb2.append(b9.i.f23668e);
        return sb2.toString();
    }

    public CharSequence u() {
        return this.f4812a.getPackageName();
    }

    public void u0(boolean z10) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f4812a.setScreenReaderFocusable(z10);
        } else {
            W(1, z10);
        }
    }

    public void v0(boolean z10) {
        this.f4812a.setScrollable(z10);
    }

    public CharSequence w() {
        if (z()) {
            List<Integer> h10 = h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY");
            List<Integer> h11 = h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY");
            List<Integer> h12 = h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY");
            List<Integer> h13 = h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY");
            SpannableString spannableString = new SpannableString(TextUtils.substring(this.f4812a.getText(), 0, this.f4812a.getText().length()));
            for (int i10 = 0; i10 < h10.size(); i10++) {
                spannableString.setSpan(new androidx.core.view.accessibility.a(h13.get(i10).intValue(), this, s().getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ACTION_ID_KEY")), h10.get(i10).intValue(), h11.get(i10).intValue(), h12.get(i10).intValue());
            }
            return spannableString;
        }
        return this.f4812a.getText();
    }

    public void w0(boolean z10) {
        this.f4812a.setSelected(z10);
    }

    public String x() {
        String uniqueId;
        if (androidx.core.os.a.c()) {
            uniqueId = this.f4812a.getUniqueId();
            return uniqueId;
        }
        return this.f4812a.getExtras().getString("androidx.view.accessibility.AccessibilityNodeInfoCompat.UNIQUE_ID_KEY");
    }

    public void x0(boolean z10) {
        if (Build.VERSION.SDK_INT >= 26) {
            this.f4812a.setShowingHintText(z10);
        } else {
            W(4, z10);
        }
    }

    public String y() {
        return this.f4812a.getViewIdResourceName();
    }

    public void y0(View view) {
        this.f4814c = -1;
        this.f4812a.setSource(view);
    }

    public void z0(View view, int i10) {
        this.f4814c = i10;
        this.f4812a.setSource(view, i10);
    }
}
