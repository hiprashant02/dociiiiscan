package androidx.preference;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
/* loaded from: classes.dex */
public class DropDownPreference extends ListPreference {

    /* renamed from: a0  reason: collision with root package name */
    private final Context f5848a0;

    /* renamed from: b0  reason: collision with root package name */
    private final ArrayAdapter f5849b0;

    /* renamed from: c0  reason: collision with root package name */
    private Spinner f5850c0;

    /* renamed from: d0  reason: collision with root package name */
    private final AdapterView.OnItemSelectedListener f5851d0;

    public DropDownPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.dropdownPreferenceStyle);
    }

    private int a1(String str) {
        CharSequence[] T0 = T0();
        if (str != null && T0 != null) {
            for (int length = T0.length - 1; length >= 0; length--) {
                if (TextUtils.equals(T0[length].toString(), str)) {
                    return length;
                }
            }
            return -1;
        }
        return -1;
    }

    private void b1() {
        this.f5849b0.clear();
        if (R0() != null) {
            for (CharSequence charSequence : R0()) {
                this.f5849b0.add(charSequence.toString());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.preference.Preference
    public void M() {
        super.M();
        ArrayAdapter arrayAdapter = this.f5849b0;
        if (arrayAdapter != null) {
            arrayAdapter.notifyDataSetChanged();
        }
    }

    @Override // androidx.preference.Preference
    public void S(m mVar) {
        Spinner spinner = (Spinner) mVar.itemView.findViewById(R$id.spinner);
        this.f5850c0 = spinner;
        spinner.setAdapter((SpinnerAdapter) this.f5849b0);
        this.f5850c0.setOnItemSelectedListener(this.f5851d0);
        this.f5850c0.setSelection(a1(U0()));
        super.S(mVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.preference.DialogPreference, androidx.preference.Preference
    public void T() {
        this.f5850c0.performClick();
    }

    protected ArrayAdapter Z0() {
        return new ArrayAdapter(this.f5848a0, 17367049);
    }

    public DropDownPreference(Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0);
    }

    public DropDownPreference(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        this.f5851d0 = new a();
        this.f5848a0 = context;
        this.f5849b0 = Z0();
        b1();
    }

    /* loaded from: classes.dex */
    class a implements AdapterView.OnItemSelectedListener {
        a() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView<?> adapterView, View view, int i10, long j10) {
            if (i10 >= 0) {
                String charSequence = DropDownPreference.this.T0()[i10].toString();
                if (!charSequence.equals(DropDownPreference.this.U0()) && DropDownPreference.this.d(charSequence)) {
                    DropDownPreference.this.Y0(charSequence);
                }
            }
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView<?> adapterView) {
        }
    }
}
