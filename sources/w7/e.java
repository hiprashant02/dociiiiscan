package w7;

import android.app.Activity;
import com.afollestad.materialdialogs.MaterialDialog;
import org.greenrobot.eventbus.ThreadMode;
import to.l;
/* compiled from: EditorProgressDialog.java */
/* loaded from: classes2.dex */
public class e {

    /* renamed from: a  reason: collision with root package name */
    Activity f54152a;

    /* renamed from: b  reason: collision with root package name */
    MaterialDialog f54153b;

    /* compiled from: EditorProgressDialog.java */
    /* loaded from: classes2.dex */
    public static class a {
    }

    /* compiled from: EditorProgressDialog.java */
    /* loaded from: classes2.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public int f54154a;

        /* renamed from: b  reason: collision with root package name */
        public int f54155b;

        public b(int i10, int i11) {
            this.f54154a = i10;
            this.f54155b = i11;
        }
    }

    /* compiled from: EditorProgressDialog.java */
    /* loaded from: classes2.dex */
    public static class c {
    }

    /* compiled from: EditorProgressDialog.java */
    /* loaded from: classes2.dex */
    public static class d {

        /* renamed from: a  reason: collision with root package name */
        public int f54156a;

        /* renamed from: b  reason: collision with root package name */
        public int f54157b;

        public d(int i10, int i11) {
            this.f54156a = i10;
            this.f54157b = i11;
        }
    }

    public e(Activity activity) {
        this.f54152a = activity;
    }

    @l(threadMode = ThreadMode.MAIN)
    public void finishProgressDialog(a aVar) {
        MaterialDialog materialDialog = this.f54153b;
        if (materialDialog == null) {
            return;
        }
        materialDialog.C(100);
        this.f54153b.dismiss();
        this.f54153b = null;
    }

    @l(threadMode = ThreadMode.MAIN)
    public void updateProgressDialog(d dVar) {
        MaterialDialog materialDialog;
        if (dVar == null || (materialDialog = this.f54153b) == null) {
            return;
        }
        materialDialog.C(dVar.f54157b);
        this.f54153b.y(dVar.f54156a);
    }

    @l(threadMode = ThreadMode.MAIN)
    public void updateProgressDialog(b bVar) {
        MaterialDialog materialDialog;
        if (bVar == null || (materialDialog = this.f54153b) == null) {
            return;
        }
        materialDialog.p(bVar.f54155b);
        int i10 = bVar.f54154a;
        if (i10 != -1) {
            this.f54153b.y(i10);
        }
    }

    @l(threadMode = ThreadMode.MAIN)
    public void showProgressDialog(c cVar) {
    }
}
