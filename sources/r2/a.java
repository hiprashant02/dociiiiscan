package r2;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.IBinder;
import android.util.TypedValue;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import com.afollestad.materialdialogs.GravityEnum;
import com.afollestad.materialdialogs.MaterialDialog;
/* compiled from: DialogUtils.java */
/* loaded from: classes.dex */
public class a {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DialogUtils.java */
    /* renamed from: r2.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class RunnableC0684a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ MaterialDialog f51311a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ MaterialDialog.e f51312b;

        RunnableC0684a(MaterialDialog materialDialog, MaterialDialog.e eVar) {
            this.f51311a = materialDialog;
            this.f51312b = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f51311a.k().requestFocus();
            InputMethodManager inputMethodManager = (InputMethodManager) this.f51312b.q().getSystemService("input_method");
            if (inputMethodManager != null) {
                inputMethodManager.showSoftInput(this.f51311a.k(), 1);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DialogUtils.java */
    /* loaded from: classes.dex */
    public static /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f51313a;

        static {
            int[] iArr = new int[GravityEnum.values().length];
            f51313a = iArr;
            try {
                iArr[GravityEnum.CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f51313a[GravityEnum.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static int a(int i10, float f10) {
        return Color.argb(Math.round(Color.alpha(i10) * f10), Color.red(i10), Color.green(i10), Color.blue(i10));
    }

    public static ColorStateList b(Context context, int i10) {
        int l10 = l(context, 16842806);
        if (i10 == 0) {
            i10 = l10;
        }
        return new ColorStateList(new int[][]{new int[]{-16842910}, new int[0]}, new int[]{a(i10, 0.4f), i10});
    }

    public static int c(Context context, int i10) {
        return androidx.core.content.b.getColor(context, i10);
    }

    public static int d(Context context) {
        int i10;
        if (g(l(context, 16842806))) {
            i10 = -16777216;
        } else {
            i10 = -1;
        }
        return a(i10, 0.3f);
    }

    private static int e(GravityEnum gravityEnum) {
        int i10 = b.f51313a[gravityEnum.ordinal()];
        int i11 = 1;
        if (i10 != 1) {
            i11 = 2;
            if (i10 != 2) {
                return 0;
            }
        }
        return i11;
    }

    public static void f(DialogInterface dialogInterface, MaterialDialog.e eVar) {
        InputMethodManager inputMethodManager;
        IBinder iBinder;
        MaterialDialog materialDialog = (MaterialDialog) dialogInterface;
        if (materialDialog.k() != null && (inputMethodManager = (InputMethodManager) eVar.q().getSystemService("input_method")) != null) {
            View currentFocus = materialDialog.getCurrentFocus();
            if (currentFocus != null) {
                iBinder = currentFocus.getWindowToken();
            } else if (materialDialog.o() != null) {
                iBinder = materialDialog.o().getWindowToken();
            } else {
                iBinder = null;
            }
            if (iBinder != null) {
                inputMethodManager.hideSoftInputFromWindow(iBinder, 0);
            }
        }
    }

    public static boolean g(int i10) {
        if (1.0d - ((((Color.red(i10) * 0.299d) + (Color.green(i10) * 0.587d)) + (Color.blue(i10) * 0.114d)) / 255.0d) >= 0.5d) {
            return true;
        }
        return false;
    }

    public static <T> boolean h(T t10, T[] tArr) {
        if (tArr != null && tArr.length != 0) {
            for (T t11 : tArr) {
                if (t11.equals(t10)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static ColorStateList i(Context context, int i10, ColorStateList colorStateList) {
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{i10});
        try {
            TypedValue peekValue = obtainStyledAttributes.peekValue(0);
            if (peekValue == null) {
                return colorStateList;
            }
            int i11 = peekValue.type;
            if (i11 >= 28 && i11 <= 31) {
                return b(context, peekValue.data);
            }
            ColorStateList colorStateList2 = obtainStyledAttributes.getColorStateList(0);
            if (colorStateList2 != null) {
                return colorStateList2;
            }
            return colorStateList;
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    public static boolean j(Context context, int i10) {
        return k(context, i10, false);
    }

    public static boolean k(Context context, int i10, boolean z10) {
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{i10});
        try {
            return obtainStyledAttributes.getBoolean(0, z10);
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    public static int l(Context context, int i10) {
        return m(context, i10, 0);
    }

    public static int m(Context context, int i10, int i11) {
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{i10});
        try {
            return obtainStyledAttributes.getColor(0, i11);
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    public static int n(Context context, int i10) {
        return o(context, i10, -1);
    }

    private static int o(Context context, int i10, int i11) {
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{i10});
        try {
            return obtainStyledAttributes.getDimensionPixelSize(0, i11);
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    public static Drawable p(Context context, int i10) {
        return q(context, i10, null);
    }

    private static Drawable q(Context context, int i10, Drawable drawable) {
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{i10});
        try {
            Drawable drawable2 = obtainStyledAttributes.getDrawable(0);
            if (drawable2 != null || drawable == null) {
                drawable = drawable2;
            }
            return drawable;
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    public static GravityEnum r(Context context, int i10, GravityEnum gravityEnum) {
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{i10});
        try {
            int i11 = obtainStyledAttributes.getInt(0, e(gravityEnum));
            if (i11 != 1) {
                if (i11 != 2) {
                    return GravityEnum.START;
                }
                return GravityEnum.END;
            }
            return GravityEnum.CENTER;
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    public static String s(Context context, int i10) {
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(i10, typedValue, true);
        return (String) typedValue.string;
    }

    public static void t(View view, Drawable drawable) {
        view.setBackground(drawable);
    }

    public static void u(DialogInterface dialogInterface, MaterialDialog.e eVar) {
        MaterialDialog materialDialog = (MaterialDialog) dialogInterface;
        if (materialDialog.k() == null) {
            return;
        }
        materialDialog.k().post(new RunnableC0684a(materialDialog, eVar));
    }
}
