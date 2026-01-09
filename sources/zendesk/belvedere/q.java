package zendesk.belvedere;

import android.app.Activity;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import okhttp3.internal.http2.Http2;
/* compiled from: KeyboardHelper.java */
/* loaded from: classes5.dex */
public class q extends FrameLayout {

    /* renamed from: a  reason: collision with root package name */
    private final int f56013a;

    /* renamed from: b  reason: collision with root package name */
    private int f56014b;

    /* renamed from: c  reason: collision with root package name */
    private int f56015c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f56016d;

    /* renamed from: e  reason: collision with root package name */
    private List<WeakReference<c>> f56017e;

    /* renamed from: f  reason: collision with root package name */
    private d f56018f;

    /* renamed from: g  reason: collision with root package name */
    private EditText f56019g;

    /* compiled from: KeyboardHelper.java */
    /* loaded from: classes5.dex */
    static class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ EditText f56020a;

        a(EditText editText) {
            this.f56020a = editText;
        }

        @Override // java.lang.Runnable
        public void run() {
            InputMethodManager inputMethodManager;
            if (this.f56020a.requestFocus() && (inputMethodManager = (InputMethodManager) this.f56020a.getContext().getSystemService("input_method")) != null) {
                inputMethodManager.showSoftInput(this.f56020a, 1);
            }
        }
    }

    /* compiled from: KeyboardHelper.java */
    /* loaded from: classes5.dex */
    private class b implements ViewTreeObserver.OnGlobalLayoutListener {

        /* renamed from: a  reason: collision with root package name */
        private final Activity f56021a;

        /* synthetic */ b(q qVar, Activity activity, a aVar) {
            this(activity);
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            boolean z10;
            int j10 = q.this.j(this.f56021a);
            q qVar = q.this;
            if (j10 > 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            qVar.f56016d = z10;
            if (j10 > 0 && q.this.f56015c != j10) {
                q.this.f56015c = j10;
                if (q.this.f56018f != null) {
                    q.this.f56018f.a(j10);
                }
            }
            if (q.this.f56017e == null || j10 <= 0) {
                q.this.m();
            } else {
                q.this.n();
            }
        }

        private b(Activity activity) {
            this.f56021a = activity;
        }
    }

    /* compiled from: KeyboardHelper.java */
    /* loaded from: classes5.dex */
    public interface c {
        void onKeyboardDismissed();

        void onKeyboardVisible();
    }

    /* compiled from: KeyboardHelper.java */
    /* loaded from: classes5.dex */
    interface d {
        void a(int i10);
    }

    private q(Activity activity) {
        super(activity);
        this.f56014b = -1;
        this.f56015c = -1;
        this.f56016d = false;
        this.f56017e = new ArrayList();
        this.f56013a = getStatusBarHeight();
        int dimensionPixelSize = activity.getResources().getDimensionPixelSize(zendesk.belvedere.ui.R$dimen.belvedere_dummy_edit_text_size);
        setLayoutParams(new ViewGroup.LayoutParams(dimensionPixelSize, dimensionPixelSize));
        EditText editText = new EditText(activity);
        this.f56019g = editText;
        editText.setFocusable(true);
        this.f56019g.setFocusableInTouchMode(true);
        this.f56019g.setVisibility(0);
        this.f56019g.setImeOptions(268435456);
        this.f56019g.setInputType(Http2.INITIAL_MAX_FRAME_SIZE);
        addView(this.f56019g);
        activity.getWindow().getDecorView().findViewById(16908290).getViewTreeObserver().addOnGlobalLayoutListener(new b(this, activity, null));
    }

    private int getCachedInset() {
        if (this.f56014b == -1) {
            this.f56014b = getViewInset();
        }
        return this.f56014b;
    }

    private int getStatusBarHeight() {
        int identifier = getResources().getIdentifier("status_bar_height", "dimen", "android");
        if (identifier > 0) {
            return getResources().getDimensionPixelSize(identifier);
        }
        return 0;
    }

    private int getViewInset() {
        try {
            Field declaredField = View.class.getDeclaredField("mAttachInfo");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(this);
            if (obj != null) {
                Field declaredField2 = obj.getClass().getDeclaredField("mStableInsets");
                declaredField2.setAccessible(true);
                return ((Rect) declaredField2.get(obj)).bottom;
            }
            return 0;
        } catch (Exception unused) {
            return 0;
        }
    }

    private int getViewPortHeight() {
        return (getRootView().getHeight() - this.f56013a) - getCachedInset();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int j(Activity activity) {
        Rect rect = new Rect();
        activity.getWindow().getDecorView().getWindowVisibleDisplayFrame(rect);
        return getViewPortHeight() - (rect.bottom - rect.top);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void k(Activity activity) {
        InputMethodManager inputMethodManager;
        View currentFocus = activity.getCurrentFocus();
        if (currentFocus != null && (inputMethodManager = (InputMethodManager) currentFocus.getContext().getSystemService("input_method")) != null) {
            inputMethodManager.hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
        }
    }

    public static q l(Activity activity) {
        ViewGroup viewGroup = (ViewGroup) activity.getWindow().getDecorView();
        int childCount = viewGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            if (viewGroup.getChildAt(i10) instanceof q) {
                return (q) viewGroup.getChildAt(i10);
            }
        }
        q qVar = new q(activity);
        viewGroup.addView(qVar);
        return qVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m() {
        for (WeakReference<c> weakReference : this.f56017e) {
            if (weakReference.get() != null) {
                weakReference.get().onKeyboardDismissed();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n() {
        for (WeakReference<c> weakReference : this.f56017e) {
            if (weakReference.get() != null) {
                weakReference.get().onKeyboardVisible();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void o(EditText editText) {
        editText.post(new a(editText));
    }

    public EditText getInputTrap() {
        return this.f56019g;
    }

    public int getKeyboardHeight() {
        return this.f56015c;
    }

    public void i(c cVar) {
        this.f56017e.add(new WeakReference<>(cVar));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setKeyboardHeightListener(d dVar) {
        this.f56018f = dVar;
    }
}
