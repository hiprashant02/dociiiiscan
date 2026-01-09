package com.cv.lufick.common.helper;

import android.text.TextUtils;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
/* compiled from: SoftKeyboardHelper.java */
/* loaded from: classes2.dex */
public class r4 {

    /* renamed from: a  reason: collision with root package name */
    InputMethodManager f13571a;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(EditText editText) {
        editText.requestFocus();
        editText.selectAll();
        this.f13571a.showSoftInput(editText, 2);
    }

    public void b(EditText editText) {
        try {
            InputMethodManager inputMethodManager = this.f13571a;
            if (inputMethodManager != null && editText != null) {
                inputMethodManager.hideSoftInputFromWindow(editText.getWindowToken(), 0);
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public void d(EditText editText) {
        try {
            if (!TextUtils.isEmpty(String.valueOf(editText.getText()))) {
                editText.selectAll();
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public void e(final EditText editText) {
        try {
            this.f13571a = (InputMethodManager) c.d().getSystemService("input_method");
            if (editText != null) {
                editText.postDelayed(new Runnable() { // from class: com.cv.lufick.common.helper.q4
                    @Override // java.lang.Runnable
                    public final void run() {
                        r4.this.c(editText);
                    }
                }, 300L);
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }
}
