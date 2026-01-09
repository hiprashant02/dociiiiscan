package bp;

import android.app.Activity;
import android.content.DialogInterface;
import androidx.fragment.app.Fragment;
import bp.b;
import java.util.Arrays;
/* compiled from: RationaleDialogClickListener.java */
/* loaded from: classes5.dex */
class d implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    private Object f7801a;

    /* renamed from: b  reason: collision with root package name */
    private e f7802b;

    /* renamed from: c  reason: collision with root package name */
    private b.a f7803c;

    /* renamed from: d  reason: collision with root package name */
    private b.InterfaceC0120b f7804d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(h hVar, e eVar, b.a aVar, b.InterfaceC0120b interfaceC0120b) {
        Object activity;
        if (hVar.getParentFragment() != null) {
            activity = hVar.getParentFragment();
        } else {
            activity = hVar.getActivity();
        }
        this.f7801a = activity;
        this.f7802b = eVar;
        this.f7803c = aVar;
        this.f7804d = interfaceC0120b;
    }

    private void a() {
        b.a aVar = this.f7803c;
        if (aVar != null) {
            e eVar = this.f7802b;
            aVar.a(eVar.f7808d, Arrays.asList(eVar.f7810f));
        }
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i10) {
        e eVar = this.f7802b;
        int i11 = eVar.f7808d;
        if (i10 == -1) {
            String[] strArr = eVar.f7810f;
            b.InterfaceC0120b interfaceC0120b = this.f7804d;
            if (interfaceC0120b != null) {
                interfaceC0120b.onRationaleAccepted(i11);
            }
            Object obj = this.f7801a;
            if (obj instanceof Fragment) {
                cp.d.e((Fragment) obj).a(i11, strArr);
                return;
            } else if (obj instanceof Activity) {
                cp.d.d((Activity) obj).a(i11, strArr);
                return;
            } else {
                throw new RuntimeException("Host must be an Activity or Fragment!");
            }
        }
        b.InterfaceC0120b interfaceC0120b2 = this.f7804d;
        if (interfaceC0120b2 != null) {
            interfaceC0120b2.onRationaleDenied(i11);
        }
        a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(g gVar, e eVar, b.a aVar, b.InterfaceC0120b interfaceC0120b) {
        this.f7801a = gVar.getActivity();
        this.f7802b = eVar;
        this.f7803c = aVar;
        this.f7804d = interfaceC0120b;
    }
}
