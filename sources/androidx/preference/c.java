package androidx.preference;

import android.content.DialogInterface;
import android.os.Bundle;
import androidx.appcompat.app.c;
import com.ironsource.b9;
/* compiled from: ListPreferenceDialogFragmentCompat.java */
/* loaded from: classes.dex */
public class c extends g {

    /* renamed from: i  reason: collision with root package name */
    int f5902i;

    /* renamed from: j  reason: collision with root package name */
    private CharSequence[] f5903j;

    /* renamed from: k  reason: collision with root package name */
    private CharSequence[] f5904k;

    /* compiled from: ListPreferenceDialogFragmentCompat.java */
    /* loaded from: classes.dex */
    class a implements DialogInterface.OnClickListener {
        a() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            c cVar = c.this;
            cVar.f5902i = i10;
            cVar.onClick(dialogInterface, -1);
            dialogInterface.dismiss();
        }
    }

    private ListPreference y() {
        return (ListPreference) q();
    }

    public static c z(String str) {
        c cVar = new c();
        Bundle bundle = new Bundle(1);
        bundle.putString(b9.h.W, str);
        cVar.setArguments(bundle);
        return cVar;
    }

    @Override // androidx.preference.g, androidx.fragment.app.e, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            ListPreference y10 = y();
            if (y10.R0() != null && y10.T0() != null) {
                this.f5902i = y10.Q0(y10.U0());
                this.f5903j = y10.R0();
                this.f5904k = y10.T0();
                return;
            }
            throw new IllegalStateException("ListPreference requires an entries array and an entryValues array.");
        }
        this.f5902i = bundle.getInt("ListPreferenceDialogFragment.index", 0);
        this.f5903j = bundle.getCharSequenceArray("ListPreferenceDialogFragment.entries");
        this.f5904k = bundle.getCharSequenceArray("ListPreferenceDialogFragment.entryValues");
    }

    @Override // androidx.preference.g, androidx.fragment.app.e, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("ListPreferenceDialogFragment.index", this.f5902i);
        bundle.putCharSequenceArray("ListPreferenceDialogFragment.entries", this.f5903j);
        bundle.putCharSequenceArray("ListPreferenceDialogFragment.entryValues", this.f5904k);
    }

    @Override // androidx.preference.g
    public void u(boolean z10) {
        int i10;
        if (z10 && (i10 = this.f5902i) >= 0) {
            String charSequence = this.f5904k[i10].toString();
            ListPreference y10 = y();
            if (y10.d(charSequence)) {
                y10.Y0(charSequence);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.preference.g
    public void v(c.a aVar) {
        super.v(aVar);
        aVar.s(this.f5903j, this.f5902i, new a());
        aVar.q(null, null);
    }
}
