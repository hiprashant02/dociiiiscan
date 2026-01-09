package com.ironsource.lifecycle;

import android.app.Activity;
import android.app.Fragment;
import android.app.FragmentManager;
import android.os.Bundle;
/* loaded from: classes4.dex */
public class a extends Fragment {

    /* renamed from: b  reason: collision with root package name */
    private static final String f25166b = "com.ironsource.lifecycle.IronsourceLifecycleFragment";

    /* renamed from: a  reason: collision with root package name */
    private InterfaceC0406a f25167a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.ironsource.lifecycle.a$a  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    public interface InterfaceC0406a {
        void a(Activity activity);

        void b(Activity activity);

        void onResume(Activity activity);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static a a(Activity activity) {
        return (a) activity.getFragmentManager().findFragmentByTag(f25166b);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void b(Activity activity) {
        FragmentManager fragmentManager = activity.getFragmentManager();
        if (fragmentManager == null || fragmentManager.findFragmentByTag(f25166b) != null) {
            return;
        }
        fragmentManager.beginTransaction().add(new a(), f25166b).commit();
        fragmentManager.executePendingTransactions();
    }

    private void c(InterfaceC0406a interfaceC0406a) {
        if (interfaceC0406a != null) {
            interfaceC0406a.a(getActivity());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void d(InterfaceC0406a interfaceC0406a) {
        this.f25167a = interfaceC0406a;
    }

    @Override // android.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        a(this.f25167a);
    }

    @Override // android.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.f25167a = null;
    }

    @Override // android.app.Fragment
    public void onPause() {
        super.onPause();
    }

    @Override // android.app.Fragment
    public void onResume() {
        super.onResume();
        b(this.f25167a);
    }

    @Override // android.app.Fragment
    public void onStart() {
        super.onStart();
        c(this.f25167a);
    }

    @Override // android.app.Fragment
    public void onStop() {
        super.onStop();
    }

    private void a(InterfaceC0406a interfaceC0406a) {
        if (interfaceC0406a != null) {
            interfaceC0406a.b(getActivity());
        }
    }

    private void b(InterfaceC0406a interfaceC0406a) {
        if (interfaceC0406a != null) {
            interfaceC0406a.onResume(getActivity());
        }
    }
}
