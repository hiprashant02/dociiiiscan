package com.cv.docscanner.cameraX;

import android.content.DialogInterface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import com.afollestad.materialdialogs.DialogAction;
import com.afollestad.materialdialogs.MaterialDialog;
import com.cv.docscanner.R;
import com.cv.lufick.common.enums.CameraCropOptionItems;
import com.cv.lufick.common.helper.q3;
import com.mikepenz.iconics.view.IconicsImageView;
import g5.f8;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
/* compiled from: CameraDialogHelper.java */
/* loaded from: classes2.dex */
public class j {

    /* renamed from: a  reason: collision with root package name */
    private NewCameraXActivity f11618a;

    /* renamed from: b  reason: collision with root package name */
    androidx.appcompat.app.c f11619b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public j(NewCameraXActivity newCameraXActivity) {
        this.f11618a = newCameraXActivity;
    }

    private int j() {
        if (k() == CameraCropOptionItems.BACKGROUND_FILTER_AND_CROP) {
            return 0;
        }
        if (k() == CameraCropOptionItems.DISPLAY_DIALOG) {
            return 1;
        }
        if (k() == CameraCropOptionItems.BACKGROUND_FILTER_ONLY) {
            return 2;
        }
        if (k() != CameraCropOptionItems.DO_NOT) {
            return 1;
        }
        return 3;
    }

    public static CameraCropOptionItems k() {
        try {
            return CameraCropOptionItems.valueOf(com.cv.lufick.common.helper.c.d().f().j(com.cv.docscanner.common.e.f11996a, CameraCropOptionItems.DISPLAY_DIALOG.name()));
        } catch (Exception e10) {
            o6.a.h(e10);
            return CameraCropOptionItems.DISPLAY_DIALOG;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean l(List list, f8 f8Var, MaterialDialog materialDialog, View view, int i10, CharSequence charSequence) {
        com.cv.lufick.common.helper.c.d().f().o(com.cv.docscanner.common.e.f11996a, ((CameraCropOptionItems) list.get(i10)).name());
        if (f8Var != null) {
            f8Var.a();
            return true;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void o(DialogInterface.OnClickListener onClickListener, DialogInterface dialogInterface) {
        this.f11619b = null;
        onClickListener.onClick(dialogInterface, -1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void p(MaterialDialog materialDialog, DialogAction dialogAction) {
        this.f11618a.f11503t.c(false);
        this.f11618a.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object q() {
        synchronized (this.f11618a.D) {
            synchronized (this.f11618a.E) {
                this.f11618a.f11503t.E();
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object r(m2.e eVar) {
        this.f11618a.f11503t.c(true);
        this.f11618a.finish();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void s(MaterialDialog materialDialog, DialogAction dialogAction) {
        materialDialog.dismiss();
        m2.e.d(new Callable() { // from class: com.cv.docscanner.cameraX.f
            @Override // java.util.concurrent.Callable
            public final Object call() {
                Object q10;
                q10 = j.this.q();
                return q10;
            }
        }).g(new m2.d() { // from class: com.cv.docscanner.cameraX.g
            @Override // m2.d
            public final Object a(m2.e eVar) {
                Object r10;
                r10 = j.this.r(eVar);
                return r10;
            }
        }, m2.e.f48664k);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void t(MaterialDialog materialDialog, View view) {
        if (materialDialog != null) {
            materialDialog.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void u(final f8 f8Var) {
        final ArrayList arrayList = new ArrayList();
        arrayList.add(CameraCropOptionItems.BACKGROUND_FILTER_AND_CROP);
        arrayList.add(CameraCropOptionItems.DISPLAY_DIALOG);
        arrayList.add(CameraCropOptionItems.BACKGROUND_FILTER_ONLY);
        arrayList.add(CameraCropOptionItems.DO_NOT);
        new MaterialDialog.e(this.f11618a).S(R.string.crop_dialog).f(false).y(arrayList).C(j(), new MaterialDialog.j() { // from class: com.cv.docscanner.cameraX.h
            @Override // com.afollestad.materialdialogs.MaterialDialog.j
            public final boolean a(MaterialDialog materialDialog, View view, int i10, CharSequence charSequence) {
                boolean l10;
                l10 = j.l(arrayList, f8Var, materialDialog, view, i10, charSequence);
                return l10;
            }
        }).L(R.string.select).E(R.string.close).I(new MaterialDialog.k() { // from class: com.cv.docscanner.cameraX.i
            @Override // com.afollestad.materialdialogs.MaterialDialog.k
            public final void a(MaterialDialog materialDialog, DialogAction dialogAction) {
                materialDialog.dismiss();
            }
        }).p(new b()).P();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void v(DialogInterface.OnClickListener onClickListener, final DialogInterface.OnClickListener onClickListener2) {
        androidx.appcompat.app.c cVar = this.f11619b;
        if (cVar != null && cVar.isShowing()) {
            return;
        }
        androidx.appcompat.app.c w10 = new bb.b(this.f11618a, R.style.RoundShapeAppearance).u(q3.e(R.string.confirmation)).i(q3.e(R.string.confirm_discard_image)).q(q3.e(R.string.delete), onClickListener).L(q3.e(R.string.cancel), new DialogInterface.OnClickListener() { // from class: com.cv.docscanner.cameraX.d
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                dialogInterface.dismiss();
            }
        }).w();
        this.f11619b = w10;
        w10.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.cv.docscanner.cameraX.e
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                j.this.o(onClickListener2, dialogInterface);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void w() {
        if (this.f11618a.x0()) {
            Toast.makeText(this.f11618a, q3.e(R.string.please_wait_processing), 0).show();
            return;
        }
        View inflate = LayoutInflater.from(this.f11618a).inflate(R.layout.inflate_camerax_exit_custom_view, (ViewGroup) null);
        final MaterialDialog P = new MaterialDialog.e(this.f11618a).o(inflate, false).f(false).M(q3.e(R.string.save_and_close)).K(new MaterialDialog.k() { // from class: com.cv.docscanner.cameraX.a
            @Override // com.afollestad.materialdialogs.MaterialDialog.k
            public final void a(MaterialDialog materialDialog, DialogAction dialogAction) {
                j.this.p(materialDialog, dialogAction);
            }
        }).H(q3.e(R.string.delete_and_exit)).J(new MaterialDialog.k() { // from class: com.cv.docscanner.cameraX.b
            @Override // com.afollestad.materialdialogs.MaterialDialog.k
            public final void a(MaterialDialog materialDialog, DialogAction dialogAction) {
                j.this.s(materialDialog, dialogAction);
            }
        }).P();
        P.setOnDismissListener(new a());
        ((IconicsImageView) inflate.findViewById(R.id.close_img)).setOnClickListener(new View.OnClickListener() { // from class: com.cv.docscanner.cameraX.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                j.t(MaterialDialog.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CameraDialogHelper.java */
    /* loaded from: classes2.dex */
    public class a implements DialogInterface.OnDismissListener {
        a() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialogInterface) {
        }
    }

    /* compiled from: CameraDialogHelper.java */
    /* loaded from: classes2.dex */
    class b implements DialogInterface.OnDismissListener {
        b() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialogInterface) {
        }
    }
}
