package wf;

import android.text.SpannableStringBuilder;
/* compiled from: BillingUtility.java */
/* loaded from: classes4.dex */
public class c0 {
    public static void a(SpannableStringBuilder spannableStringBuilder) {
        try {
            if (spannableStringBuilder.toString().endsWith("\n")) {
                spannableStringBuilder.replace(spannableStringBuilder.length() - 1, spannableStringBuilder.length(), "");
            }
        } catch (Exception unused) {
        }
    }
}
