package androidx.appcompat.app;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Button;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.appcompat.R$attr;
import androidx.appcompat.app.AlertController;
import org.opencv.android.LoaderCallbackInterface;
/* compiled from: AlertDialog.java */
/* loaded from: classes.dex */
public class c extends p implements DialogInterface {

    /* renamed from: a  reason: collision with root package name */
    final AlertController f841a;

    /* compiled from: AlertDialog.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private final AlertController.b f842a;

        /* renamed from: b  reason: collision with root package name */
        private final int f843b;

        public a(Context context) {
            this(context, c.e(context, 0));
        }

        public c a() {
            c cVar = new c(this.f842a.f746a, this.f843b);
            this.f842a.a(cVar.f841a);
            cVar.setCancelable(this.f842a.f763r);
            if (this.f842a.f763r) {
                cVar.setCanceledOnTouchOutside(true);
            }
            cVar.setOnCancelListener(this.f842a.f764s);
            cVar.setOnDismissListener(this.f842a.f765t);
            DialogInterface.OnKeyListener onKeyListener = this.f842a.f766u;
            if (onKeyListener != null) {
                cVar.setOnKeyListener(onKeyListener);
            }
            return cVar;
        }

        public Context b() {
            return this.f842a.f746a;
        }

        public a c(ListAdapter listAdapter, DialogInterface.OnClickListener onClickListener) {
            AlertController.b bVar = this.f842a;
            bVar.f768w = listAdapter;
            bVar.f769x = onClickListener;
            return this;
        }

        public a d(boolean z10) {
            this.f842a.f763r = z10;
            return this;
        }

        public a e(View view) {
            this.f842a.f752g = view;
            return this;
        }

        public a f(Drawable drawable) {
            this.f842a.f749d = drawable;
            return this;
        }

        public a g(CharSequence[] charSequenceArr, DialogInterface.OnClickListener onClickListener) {
            AlertController.b bVar = this.f842a;
            bVar.f767v = charSequenceArr;
            bVar.f769x = onClickListener;
            return this;
        }

        public a h(int i10) {
            AlertController.b bVar = this.f842a;
            bVar.f753h = bVar.f746a.getText(i10);
            return this;
        }

        public a i(CharSequence charSequence) {
            this.f842a.f753h = charSequence;
            return this;
        }

        public a j(CharSequence[] charSequenceArr, boolean[] zArr, DialogInterface.OnMultiChoiceClickListener onMultiChoiceClickListener) {
            AlertController.b bVar = this.f842a;
            bVar.f767v = charSequenceArr;
            bVar.J = onMultiChoiceClickListener;
            bVar.F = zArr;
            bVar.G = true;
            return this;
        }

        public a k(int i10, DialogInterface.OnClickListener onClickListener) {
            AlertController.b bVar = this.f842a;
            bVar.f757l = bVar.f746a.getText(i10);
            this.f842a.f759n = onClickListener;
            return this;
        }

        public a l(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            AlertController.b bVar = this.f842a;
            bVar.f757l = charSequence;
            bVar.f759n = onClickListener;
            return this;
        }

        public a m(int i10, DialogInterface.OnClickListener onClickListener) {
            AlertController.b bVar = this.f842a;
            bVar.f760o = bVar.f746a.getText(i10);
            this.f842a.f762q = onClickListener;
            return this;
        }

        public a n(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            AlertController.b bVar = this.f842a;
            bVar.f760o = charSequence;
            bVar.f762q = onClickListener;
            return this;
        }

        public a o(DialogInterface.OnKeyListener onKeyListener) {
            this.f842a.f766u = onKeyListener;
            return this;
        }

        public a p(int i10, DialogInterface.OnClickListener onClickListener) {
            AlertController.b bVar = this.f842a;
            bVar.f754i = bVar.f746a.getText(i10);
            this.f842a.f756k = onClickListener;
            return this;
        }

        public a q(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            AlertController.b bVar = this.f842a;
            bVar.f754i = charSequence;
            bVar.f756k = onClickListener;
            return this;
        }

        public a r(ListAdapter listAdapter, int i10, DialogInterface.OnClickListener onClickListener) {
            AlertController.b bVar = this.f842a;
            bVar.f768w = listAdapter;
            bVar.f769x = onClickListener;
            bVar.I = i10;
            bVar.H = true;
            return this;
        }

        public a s(CharSequence[] charSequenceArr, int i10, DialogInterface.OnClickListener onClickListener) {
            AlertController.b bVar = this.f842a;
            bVar.f767v = charSequenceArr;
            bVar.f769x = onClickListener;
            bVar.I = i10;
            bVar.H = true;
            return this;
        }

        public a t(int i10) {
            AlertController.b bVar = this.f842a;
            bVar.f751f = bVar.f746a.getText(i10);
            return this;
        }

        public a u(CharSequence charSequence) {
            this.f842a.f751f = charSequence;
            return this;
        }

        public a v(View view) {
            AlertController.b bVar = this.f842a;
            bVar.f771z = view;
            bVar.f770y = 0;
            bVar.E = false;
            return this;
        }

        public c w() {
            c a10 = a();
            a10.show();
            return a10;
        }

        public a(Context context, int i10) {
            this.f842a = new AlertController.b(new ContextThemeWrapper(context, c.e(context, i10)));
            this.f843b = i10;
        }
    }

    protected c(Context context, int i10) {
        super(context, e(context, i10));
        this.f841a = new AlertController(getContext(), this, getWindow());
    }

    static int e(Context context, int i10) {
        if (((i10 >>> 24) & LoaderCallbackInterface.INIT_FAILED) >= 1) {
            return i10;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R$attr.alertDialogTheme, typedValue, true);
        return typedValue.resourceId;
    }

    public Button c(int i10) {
        return this.f841a.c(i10);
    }

    public ListView d() {
        return this.f841a.e();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.app.p, androidx.activity.g, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f841a.f();
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i10, KeyEvent keyEvent) {
        if (this.f841a.g(i10, keyEvent)) {
            return true;
        }
        return super.onKeyDown(i10, keyEvent);
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i10, KeyEvent keyEvent) {
        if (this.f841a.h(i10, keyEvent)) {
            return true;
        }
        return super.onKeyUp(i10, keyEvent);
    }

    @Override // androidx.appcompat.app.p, android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        this.f841a.q(charSequence);
    }
}
