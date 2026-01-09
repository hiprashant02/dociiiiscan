package e1;

import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.TextWatcher;
import android.widget.EditText;
import androidx.emoji2.text.e;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
/* compiled from: EmojiTextWatcher.java */
/* loaded from: classes.dex */
final class g implements TextWatcher {

    /* renamed from: a  reason: collision with root package name */
    private final EditText f41772a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f41773b;

    /* renamed from: c  reason: collision with root package name */
    private e.AbstractC0069e f41774c;

    /* renamed from: d  reason: collision with root package name */
    private int f41775d = Integer.MAX_VALUE;

    /* renamed from: e  reason: collision with root package name */
    private int f41776e = 0;

    /* renamed from: f  reason: collision with root package name */
    private boolean f41777f = true;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: EmojiTextWatcher.java */
    /* loaded from: classes.dex */
    public static class a extends e.AbstractC0069e {

        /* renamed from: a  reason: collision with root package name */
        private final Reference<EditText> f41778a;

        a(EditText editText) {
            this.f41778a = new WeakReference(editText);
        }

        @Override // androidx.emoji2.text.e.AbstractC0069e
        public void b() {
            super.b();
            g.b(this.f41778a.get(), 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public g(EditText editText, boolean z10) {
        this.f41772a = editText;
        this.f41773b = z10;
    }

    private e.AbstractC0069e a() {
        if (this.f41774c == null) {
            this.f41774c = new a(this.f41772a);
        }
        return this.f41774c;
    }

    static void b(EditText editText, int i10) {
        if (i10 == 1 && editText != null && editText.isAttachedToWindow()) {
            Editable editableText = editText.getEditableText();
            int selectionStart = Selection.getSelectionStart(editableText);
            int selectionEnd = Selection.getSelectionEnd(editableText);
            androidx.emoji2.text.e.b().o(editableText);
            d.b(editableText, selectionStart, selectionEnd);
        }
    }

    private boolean d() {
        if (this.f41777f && (this.f41773b || androidx.emoji2.text.e.h())) {
            return false;
        }
        return true;
    }

    public void c(boolean z10) {
        if (this.f41777f != z10) {
            if (this.f41774c != null) {
                androidx.emoji2.text.e.b().t(this.f41774c);
            }
            this.f41777f = z10;
            if (z10) {
                b(this.f41772a, androidx.emoji2.text.e.b().d());
            }
        }
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        if (!this.f41772a.isInEditMode() && !d() && i11 <= i12 && (charSequence instanceof Spannable)) {
            int d10 = androidx.emoji2.text.e.b().d();
            if (d10 != 0) {
                if (d10 != 1) {
                    if (d10 != 3) {
                        return;
                    }
                } else {
                    androidx.emoji2.text.e.b().r((Spannable) charSequence, i10, i10 + i12, this.f41775d, this.f41776e);
                    return;
                }
            }
            androidx.emoji2.text.e.b().s(a());
        }
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
    }
}
