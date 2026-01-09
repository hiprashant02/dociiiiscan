package bp;

import android.app.Dialog;
import android.app.DialogFragment;
import android.app.FragmentManager;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import bp.b;
/* compiled from: RationaleDialogFragment.java */
/* loaded from: classes5.dex */
public class g extends DialogFragment {

    /* renamed from: a  reason: collision with root package name */
    private b.a f7811a;

    /* renamed from: b  reason: collision with root package name */
    private b.InterfaceC0120b f7812b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f7813c = false;

    public static g a(String str, String str2, String str3, int i10, int i11, String[] strArr) {
        g gVar = new g();
        gVar.setArguments(new e(str, str2, str3, i10, i11, strArr).c());
        return gVar;
    }

    public void b(FragmentManager fragmentManager, String str) {
        boolean isStateSaved;
        if (Build.VERSION.SDK_INT >= 26) {
            isStateSaved = fragmentManager.isStateSaved();
            if (isStateSaved) {
                return;
            }
        }
        if (this.f7813c) {
            return;
        }
        show(fragmentManager, str);
    }

    @Override // android.app.DialogFragment, android.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        if (getParentFragment() != null) {
            if (getParentFragment() instanceof b.a) {
                this.f7811a = (b.a) getParentFragment();
            }
            if (getParentFragment() instanceof b.InterfaceC0120b) {
                this.f7812b = (b.InterfaceC0120b) getParentFragment();
            }
        }
        if (context instanceof b.a) {
            this.f7811a = (b.a) context;
        }
        if (context instanceof b.InterfaceC0120b) {
            this.f7812b = (b.InterfaceC0120b) context;
        }
    }

    @Override // android.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        setCancelable(false);
        e eVar = new e(getArguments());
        return eVar.a(getActivity(), new d(this, eVar, this.f7811a, this.f7812b));
    }

    @Override // android.app.DialogFragment, android.app.Fragment
    public void onDetach() {
        super.onDetach();
        this.f7811a = null;
    }

    @Override // android.app.DialogFragment, android.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        this.f7813c = true;
        super.onSaveInstanceState(bundle);
    }
}
