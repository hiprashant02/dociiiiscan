package androidx.preference;

import android.content.Context;
import android.util.AttributeSet;
import androidx.preference.k;
/* loaded from: classes.dex */
public final class PreferenceScreen extends PreferenceGroup {
    private boolean X;

    public PreferenceScreen(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, androidx.core.content.res.l.a(context, R$attr.preferenceScreenStyle, 16842891));
        this.X = true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.preference.PreferenceGroup
    public boolean R0() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.preference.Preference
    public void T() {
        k.b e10;
        if (p() == null && n() == null && Q0() != 0 && (e10 = A().e()) != null) {
            e10.e(this);
        }
    }

    public boolean W0() {
        return this.X;
    }
}
