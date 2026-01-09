package androidx.preference;

import android.content.DialogInterface;
import android.os.Bundle;
import androidx.appcompat.app.c;
import com.ironsource.b9;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;
/* compiled from: MultiSelectListPreferenceDialogFragmentCompat.java */
/* loaded from: classes.dex */
public class d extends g {

    /* renamed from: i  reason: collision with root package name */
    Set<String> f5906i = new HashSet();

    /* renamed from: j  reason: collision with root package name */
    boolean f5907j;

    /* renamed from: k  reason: collision with root package name */
    CharSequence[] f5908k;

    /* renamed from: l  reason: collision with root package name */
    CharSequence[] f5909l;

    /* compiled from: MultiSelectListPreferenceDialogFragmentCompat.java */
    /* loaded from: classes.dex */
    class a implements DialogInterface.OnMultiChoiceClickListener {
        a() {
        }

        @Override // android.content.DialogInterface.OnMultiChoiceClickListener
        public void onClick(DialogInterface dialogInterface, int i10, boolean z10) {
            if (z10) {
                d dVar = d.this;
                dVar.f5907j = dVar.f5906i.add(dVar.f5909l[i10].toString()) | dVar.f5907j;
                return;
            }
            d dVar2 = d.this;
            dVar2.f5907j = dVar2.f5906i.remove(dVar2.f5909l[i10].toString()) | dVar2.f5907j;
        }
    }

    private MultiSelectListPreference y() {
        return (MultiSelectListPreference) q();
    }

    public static d z(String str) {
        d dVar = new d();
        Bundle bundle = new Bundle(1);
        bundle.putString(b9.h.W, str);
        dVar.setArguments(bundle);
        return dVar;
    }

    @Override // androidx.preference.g, androidx.fragment.app.e, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            MultiSelectListPreference y10 = y();
            if (y10.Q0() != null && y10.R0() != null) {
                this.f5906i.clear();
                this.f5906i.addAll(y10.S0());
                this.f5907j = false;
                this.f5908k = y10.Q0();
                this.f5909l = y10.R0();
                return;
            }
            throw new IllegalStateException("MultiSelectListPreference requires an entries array and an entryValues array.");
        }
        this.f5906i.clear();
        this.f5906i.addAll(bundle.getStringArrayList("MultiSelectListPreferenceDialogFragmentCompat.values"));
        this.f5907j = bundle.getBoolean("MultiSelectListPreferenceDialogFragmentCompat.changed", false);
        this.f5908k = bundle.getCharSequenceArray("MultiSelectListPreferenceDialogFragmentCompat.entries");
        this.f5909l = bundle.getCharSequenceArray("MultiSelectListPreferenceDialogFragmentCompat.entryValues");
    }

    @Override // androidx.preference.g, androidx.fragment.app.e, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putStringArrayList("MultiSelectListPreferenceDialogFragmentCompat.values", new ArrayList<>(this.f5906i));
        bundle.putBoolean("MultiSelectListPreferenceDialogFragmentCompat.changed", this.f5907j);
        bundle.putCharSequenceArray("MultiSelectListPreferenceDialogFragmentCompat.entries", this.f5908k);
        bundle.putCharSequenceArray("MultiSelectListPreferenceDialogFragmentCompat.entryValues", this.f5909l);
    }

    @Override // androidx.preference.g
    public void u(boolean z10) {
        if (z10 && this.f5907j) {
            MultiSelectListPreference y10 = y();
            if (y10.d(this.f5906i)) {
                y10.T0(this.f5906i);
            }
        }
        this.f5907j = false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.preference.g
    public void v(c.a aVar) {
        super.v(aVar);
        int length = this.f5909l.length;
        boolean[] zArr = new boolean[length];
        for (int i10 = 0; i10 < length; i10++) {
            zArr[i10] = this.f5906i.contains(this.f5909l[i10].toString());
        }
        aVar.j(this.f5908k, zArr, new a());
    }
}
