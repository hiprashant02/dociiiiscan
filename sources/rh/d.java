package rh;

import android.widget.TextView;
/* compiled from: StringHolder.java */
/* loaded from: classes2.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    private CharSequence f51926a;

    /* renamed from: b  reason: collision with root package name */
    private int f51927b;

    public d(int i10) {
        this.f51927b = i10;
    }

    public static void b(d dVar, TextView textView) {
        if (dVar != null && textView != null) {
            dVar.a(textView);
        }
    }

    public static boolean d(d dVar, TextView textView) {
        if (dVar != null && textView != null) {
            return dVar.c(textView);
        }
        if (textView != null) {
            textView.setVisibility(8);
        }
        return false;
    }

    public void a(TextView textView) {
        CharSequence charSequence = this.f51926a;
        if (charSequence != null) {
            textView.setText(charSequence);
            return;
        }
        int i10 = this.f51927b;
        if (i10 != -1) {
            textView.setText(i10);
        } else {
            textView.setText("");
        }
    }

    public boolean c(TextView textView) {
        CharSequence charSequence = this.f51926a;
        if (charSequence != null) {
            textView.setText(charSequence);
            textView.setVisibility(0);
            return true;
        }
        int i10 = this.f51927b;
        if (i10 != -1) {
            textView.setText(i10);
            textView.setVisibility(0);
            return true;
        }
        textView.setVisibility(8);
        return false;
    }

    public String toString() {
        CharSequence charSequence = this.f51926a;
        if (charSequence != null) {
            return charSequence.toString();
        }
        if (this.f51927b != -1) {
            return "StringRes:" + this.f51927b;
        }
        return "";
    }
}
