package androidx.appcompat.app;

import android.app.Dialog;
import android.os.Bundle;
/* compiled from: AppCompatDialogFragment.java */
/* loaded from: classes.dex */
public class q extends androidx.fragment.app.e {
    @Override // androidx.fragment.app.e
    public Dialog onCreateDialog(Bundle bundle) {
        return new p(getContext(), getTheme());
    }

    @Override // androidx.fragment.app.e
    public void setupDialog(Dialog dialog, int i10) {
        if (dialog instanceof p) {
            p pVar = (p) dialog;
            if (i10 != 1 && i10 != 2) {
                if (i10 == 3) {
                    dialog.getWindow().addFlags(24);
                } else {
                    return;
                }
            }
            pVar.supportRequestWindowFeature(1);
            return;
        }
        super.setupDialog(dialog, i10);
    }
}
