package bp;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import androidx.appcompat.app.q;
import androidx.fragment.app.w;
import bp.b;
/* compiled from: RationaleDialogFragmentCompat.java */
/* loaded from: classes5.dex */
public class h extends q {

    /* renamed from: a  reason: collision with root package name */
    private b.a f7814a;

    /* renamed from: b  reason: collision with root package name */
    private b.InterfaceC0120b f7815b;

    public static h q(String str, String str2, String str3, int i10, int i11, String[] strArr) {
        h hVar = new h();
        hVar.setArguments(new e(str2, str3, str, i10, i11, strArr).c());
        return hVar;
    }

    @Override // androidx.fragment.app.e, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        if (getParentFragment() != null) {
            if (getParentFragment() instanceof b.a) {
                this.f7814a = (b.a) getParentFragment();
            }
            if (getParentFragment() instanceof b.InterfaceC0120b) {
                this.f7815b = (b.InterfaceC0120b) getParentFragment();
            }
        }
        if (context instanceof b.a) {
            this.f7814a = (b.a) context;
        }
        if (context instanceof b.InterfaceC0120b) {
            this.f7815b = (b.InterfaceC0120b) context;
        }
    }

    @Override // androidx.appcompat.app.q, androidx.fragment.app.e
    public Dialog onCreateDialog(Bundle bundle) {
        setCancelable(false);
        e eVar = new e(getArguments());
        return eVar.b(getContext(), new d(this, eVar, this.f7814a, this.f7815b));
    }

    @Override // androidx.fragment.app.e, androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        this.f7814a = null;
        this.f7815b = null;
    }

    public void r(w wVar, String str) {
        if (wVar.R0()) {
            return;
        }
        show(wVar, str);
    }
}
