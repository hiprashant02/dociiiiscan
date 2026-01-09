package com.hbb20;

import android.content.Context;
import android.telephony.PhoneNumberUtils;
import android.text.Editable;
import android.text.Selection;
import android.text.TextUtils;
import android.text.TextWatcher;
import io.michaelrocks.libphonenumber.android.PhoneNumberUtil;
/* compiled from: InternationalPhoneTextWatcher.java */
/* loaded from: classes2.dex */
public class g implements TextWatcher {

    /* renamed from: a  reason: collision with root package name */
    PhoneNumberUtil f20671a;

    /* renamed from: c  reason: collision with root package name */
    private boolean f20673c;

    /* renamed from: d  reason: collision with root package name */
    private io.michaelrocks.libphonenumber.android.b f20674d;

    /* renamed from: e  reason: collision with root package name */
    private String f20675e;

    /* renamed from: g  reason: collision with root package name */
    private int f20677g;

    /* renamed from: i  reason: collision with root package name */
    private boolean f20679i;

    /* renamed from: b  reason: collision with root package name */
    private boolean f20672b = false;

    /* renamed from: f  reason: collision with root package name */
    Editable f20676f = null;

    /* renamed from: h  reason: collision with root package name */
    private boolean f20678h = false;

    public g(Context context, String str, int i10, boolean z10) {
        if (str != null && str.length() != 0) {
            this.f20671a = PhoneNumberUtil.f(context);
            d(str, i10);
            this.f20679i = z10;
            return;
        }
        throw new IllegalArgumentException();
    }

    private boolean a(CharSequence charSequence, int i10, int i11) {
        for (int i12 = i10; i12 < i10 + i11; i12++) {
            if (!PhoneNumberUtils.isNonSeparator(charSequence.charAt(i12))) {
                return true;
            }
        }
        return false;
    }

    private String b(CharSequence charSequence) {
        this.f20674d.h();
        String str = "+" + this.f20677g;
        if (this.f20679i || (charSequence.length() > 0 && charSequence.charAt(0) != '0')) {
            charSequence = str + ((Object) charSequence);
        }
        int length = charSequence.length();
        char c10 = 0;
        String str2 = "";
        for (int i10 = 0; i10 < length; i10++) {
            char charAt = charSequence.charAt(i10);
            if (PhoneNumberUtils.isNonSeparator(charAt)) {
                if (c10 != 0) {
                    str2 = this.f20674d.n(c10);
                }
                c10 = charAt;
            }
        }
        if (c10 != 0) {
            str2 = this.f20674d.n(c10);
        }
        String trim = str2.trim();
        if (this.f20679i || charSequence.length() == 0 || charSequence.charAt(0) != '0') {
            if (trim.length() <= str.length()) {
                trim = "";
            } else if (trim.charAt(str.length()) == ' ') {
                trim = trim.substring(str.length() + 1);
            } else {
                trim = trim.substring(str.length());
            }
        }
        if (TextUtils.isEmpty(trim)) {
            return "";
        }
        return trim;
    }

    private void c() {
        this.f20673c = true;
        this.f20674d.h();
    }

    @Override // android.text.TextWatcher
    public synchronized void afterTextChanged(Editable editable) {
        boolean z10;
        boolean z11 = true;
        if (this.f20673c) {
            if (editable.length() == 0) {
                z11 = false;
            }
            this.f20673c = z11;
        } else if (!this.f20672b) {
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (selectionEnd == editable.length()) {
                z10 = true;
            } else {
                z10 = false;
            }
            String b10 = b(editable);
            if (!b10.equals(editable.toString())) {
                if (z10) {
                    selectionEnd = b10.length();
                } else {
                    int i10 = 0;
                    for (int i11 = 0; i11 < editable.length() && i11 < selectionEnd; i11++) {
                        if (PhoneNumberUtils.isNonSeparator(editable.charAt(i11))) {
                            i10++;
                        }
                    }
                    selectionEnd = 0;
                    int i12 = 0;
                    while (true) {
                        if (selectionEnd < b10.length()) {
                            if (i12 == i10) {
                                break;
                            }
                            if (PhoneNumberUtils.isNonSeparator(b10.charAt(selectionEnd))) {
                                i12++;
                            }
                            selectionEnd++;
                        } else {
                            selectionEnd = 0;
                            break;
                        }
                    }
                }
            }
            if (!z10) {
                while (true) {
                    int i13 = selectionEnd - 1;
                    if (i13 > 0 && !PhoneNumberUtils.isNonSeparator(b10.charAt(i13))) {
                        selectionEnd--;
                    }
                }
            }
            try {
                this.f20672b = true;
                editable.replace(0, editable.length(), b10, 0, b10.length());
                this.f20672b = false;
                this.f20676f = editable;
                Selection.setSelection(editable, selectionEnd);
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        if (!this.f20672b && !this.f20673c && i11 > 0 && a(charSequence, i10, i11) && !this.f20678h) {
            c();
        }
    }

    public void d(String str, int i10) {
        this.f20675e = str;
        this.f20677g = i10;
        io.michaelrocks.libphonenumber.android.b r10 = this.f20671a.r(str);
        this.f20674d = r10;
        r10.h();
        Editable editable = this.f20676f;
        if (editable != null) {
            this.f20678h = true;
            String Y = PhoneNumberUtil.Y(editable);
            Editable editable2 = this.f20676f;
            editable2.replace(0, editable2.length(), Y, 0, Y.length());
            this.f20678h = false;
        }
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        if (!this.f20672b && !this.f20673c && i12 > 0 && a(charSequence, i10, i12)) {
            c();
        }
    }
}
