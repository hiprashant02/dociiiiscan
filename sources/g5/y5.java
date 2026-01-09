package g5;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Environment;
import android.view.View;
import android.widget.Toast;
import androidx.fragment.app.Fragment;
import com.afollestad.materialdialogs.DialogAction;
import com.afollestad.materialdialogs.MaterialDialog;
import com.cv.docscanner.R;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
/* compiled from: FolderChooserDialogHelper.java */
/* loaded from: classes2.dex */
public class y5 extends androidx.fragment.app.e implements MaterialDialog.h {

    /* renamed from: a  reason: collision with root package name */
    private File f43623a;

    /* renamed from: b  reason: collision with root package name */
    private File[] f43624b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f43625c = false;

    /* renamed from: d  reason: collision with root package name */
    private f f43626d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FolderChooserDialogHelper.java */
    /* loaded from: classes2.dex */
    public class a implements MaterialDialog.k {
        a() {
        }

        @Override // com.afollestad.materialdialogs.MaterialDialog.k
        public void a(MaterialDialog materialDialog, DialogAction dialogAction) {
            materialDialog.dismiss();
        }
    }

    /* compiled from: FolderChooserDialogHelper.java */
    /* loaded from: classes2.dex */
    class b implements MaterialDialog.k {
        b() {
        }

        @Override // com.afollestad.materialdialogs.MaterialDialog.k
        public void a(MaterialDialog materialDialog, DialogAction dialogAction) {
            materialDialog.dismiss();
            f fVar = y5.this.f43626d;
            y5 y5Var = y5.this;
            fVar.b(y5Var, y5Var.f43623a);
        }
    }

    /* compiled from: FolderChooserDialogHelper.java */
    /* loaded from: classes2.dex */
    class c implements MaterialDialog.k {
        c() {
        }

        @Override // com.afollestad.materialdialogs.MaterialDialog.k
        public void a(MaterialDialog materialDialog, DialogAction dialogAction) {
            File file = new File(y5.this.f43623a, "lock");
            if (!file.mkdir()) {
                Toast.makeText(y5.this.getActivity(), "Unable to create folder, make sure you have the select root folder.", 1).show();
                return;
            }
            if (file.exists()) {
                file.delete();
            }
            y5.this.w();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FolderChooserDialogHelper.java */
    /* loaded from: classes2.dex */
    public class d implements MaterialDialog.g {
        d() {
        }

        @Override // com.afollestad.materialdialogs.MaterialDialog.g
        public void a(MaterialDialog materialDialog, CharSequence charSequence) {
            File file = new File(y5.this.f43623a, charSequence.toString());
            if (file.mkdir()) {
                y5.this.B();
                return;
            }
            Toast.makeText(y5.this.getActivity(), "Unable to create folder " + file.getAbsolutePath() + ", make sure you have the WRITE_EXTERNAL_STORAGE permission or root permissions.", 1).show();
        }
    }

    /* compiled from: FolderChooserDialogHelper.java */
    /* loaded from: classes2.dex */
    public static class e implements Serializable {

        /* renamed from: a  reason: collision with root package name */
        final transient Context f43631a;

        /* renamed from: e  reason: collision with root package name */
        String f43635e;

        /* renamed from: f  reason: collision with root package name */
        boolean f43636f;

        /* renamed from: g  reason: collision with root package name */
        int f43637g;

        /* renamed from: i  reason: collision with root package name */
        String f43639i;

        /* renamed from: j  reason: collision with root package name */
        String f43640j;

        /* renamed from: b  reason: collision with root package name */
        int f43632b = R.string.md_choose_label;

        /* renamed from: c  reason: collision with root package name */
        int f43633c = 17039360;

        /* renamed from: h  reason: collision with root package name */
        String f43638h = "...";

        /* renamed from: d  reason: collision with root package name */
        String f43634d = Environment.getExternalStorageDirectory().getAbsolutePath();

        public e(Context context) {
            this.f43631a = context;
        }

        public e a(boolean z10, int i10) {
            this.f43636f = z10;
            if (i10 == 0) {
                i10 = R.string.new_folder;
            }
            this.f43637g = i10;
            return this;
        }

        public y5 b() {
            y5 y5Var = new y5();
            Bundle bundle = new Bundle();
            bundle.putSerializable("builder", this);
            y5Var.setArguments(bundle);
            return y5Var;
        }

        public e c(int i10) {
            this.f43632b = i10;
            return this;
        }

        public e d(String str) {
            this.f43638h = str;
            return this;
        }

        public y5 e(androidx.fragment.app.j jVar, f fVar) {
            return f(jVar.getSupportFragmentManager(), fVar);
        }

        public y5 f(androidx.fragment.app.w wVar, f fVar) {
            y5 b10 = b();
            b10.f43626d = fVar;
            b10.C(wVar);
            return b10;
        }
    }

    /* compiled from: FolderChooserDialogHelper.java */
    /* loaded from: classes2.dex */
    public interface f {
        void a(y5 y5Var);

        void b(y5 y5Var, File file);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: FolderChooserDialogHelper.java */
    /* loaded from: classes2.dex */
    public static class g implements Comparator<File> {
        private g() {
        }

        /* synthetic */ g(a aVar) {
            this();
        }

        @Override // java.util.Comparator
        /* renamed from: a */
        public int compare(File file, File file2) {
            return file.getName().compareTo(file2.getName());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void B() {
        this.f43624b = z();
        MaterialDialog materialDialog = (MaterialDialog) getDialog();
        materialDialog.setTitle(this.f43623a.getAbsolutePath());
        getArguments().putString("current_path", this.f43623a.getAbsolutePath());
        materialDialog.B(y());
    }

    private void v() {
        try {
            boolean z10 = true;
            if (this.f43623a.getPath().split("/").length <= 1) {
                z10 = false;
            }
            this.f43625c = z10;
        } catch (IndexOutOfBoundsException unused) {
            this.f43625c = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void w() {
        new MaterialDialog.e(getActivity()).S(x().f43637g).v(0, 0, false, new d()).P();
    }

    private e x() {
        return (e) getArguments().getSerializable("builder");
    }

    public void C(androidx.fragment.app.w wVar) {
        String str = x().f43635e;
        Fragment k02 = wVar.k0(str);
        if (k02 != null) {
            ((androidx.fragment.app.e) k02).dismiss();
            wVar.q().r(k02).i();
        }
        show(wVar, str);
    }

    @Override // com.afollestad.materialdialogs.MaterialDialog.h
    public void a(MaterialDialog materialDialog, View view, int i10, CharSequence charSequence) {
        boolean z10 = this.f43625c;
        boolean z11 = true;
        if (z10 && i10 == 0) {
            File parentFile = this.f43623a.getParentFile();
            this.f43623a = parentFile;
            if (parentFile.getAbsolutePath().equals("/storage/emulated")) {
                this.f43623a = this.f43623a.getParentFile();
            }
            if (this.f43623a.getAbsolutePath().equals("/storage/emulated/0")) {
                this.f43625c = false;
            } else {
                if (this.f43623a.getParent() == null) {
                    z11 = false;
                }
                this.f43625c = z11;
            }
        } else {
            File[] fileArr = this.f43624b;
            if (z10) {
                i10--;
            }
            File file = fileArr[i10];
            this.f43623a = file;
            this.f43625c = true;
            if (file.getAbsolutePath().equals("/storage/emulated")) {
                this.f43623a = Environment.getExternalStorageDirectory();
            }
        }
        B();
    }

    @Override // androidx.fragment.app.e
    public Dialog onCreateDialog(Bundle bundle) {
        if (getArguments() != null && getArguments().containsKey("builder")) {
            if (!getArguments().containsKey("current_path")) {
                getArguments().putString("current_path", x().f43634d);
            }
            this.f43623a = new File(getArguments().getString("current_path"));
            v();
            this.f43624b = z();
            MaterialDialog.e E = new MaterialDialog.e(getActivity()).V(x().f43639i, x().f43640j).T(this.f43623a.getAbsolutePath()).z(y()).A(this).K(new b()).I(new a()).c(false).L(x().f43632b).E(x().f43633c);
            if (x().f43636f) {
                E.G(x().f43637g);
                E.J(new c());
            }
            if ("/".equals(x().f43634d)) {
                this.f43625c = false;
            }
            return E.d();
        }
        throw new IllegalStateException("You must create a FolderChooserDialogHelper using the Builder.");
    }

    @Override // androidx.fragment.app.e, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        f fVar = this.f43626d;
        if (fVar != null) {
            fVar.a(this);
        }
    }

    String[] y() {
        int i10;
        File[] fileArr = this.f43624b;
        int i11 = 0;
        if (fileArr == null) {
            return this.f43625c ? new String[]{x().f43638h} : new String[0];
        }
        int length = fileArr.length;
        boolean z10 = this.f43625c;
        String[] strArr = new String[length + (z10 ? 1 : 0)];
        if (z10) {
            strArr[0] = x().f43638h;
        }
        while (true) {
            File[] fileArr2 = this.f43624b;
            if (i11 < fileArr2.length) {
                if (this.f43625c) {
                    i10 = i11 + 1;
                } else {
                    i10 = i11;
                }
                strArr[i10] = fileArr2[i11].getName();
                i11++;
            } else {
                return strArr;
            }
        }
    }

    File[] z() {
        File[] listFiles = this.f43623a.listFiles();
        ArrayList arrayList = new ArrayList();
        if (listFiles == null) {
            return null;
        }
        for (File file : listFiles) {
            if (file.isDirectory()) {
                arrayList.add(file);
            }
        }
        Collections.sort(arrayList, new g(null));
        return (File[]) arrayList.toArray(new File[arrayList.size()]);
    }
}
