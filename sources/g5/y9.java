package g5;

import android.app.Activity;
import android.content.Intent;
import com.afollestad.materialdialogs.DialogAction;
import com.afollestad.materialdialogs.MaterialDialog;
import com.cv.docscanner.R;
import com.cv.docscanner.activity.SignaturePreviewActivity;
import com.cv.lufick.common.app_enums.BSMenu;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
/* compiled from: SignatureHelper.java */
/* loaded from: classes2.dex */
public class y9 {

    /* renamed from: a */
    Activity f43644a;

    /* compiled from: SignatureHelper.java */
    /* loaded from: classes2.dex */
    public class a implements MaterialDialog.k {

        /* renamed from: a */
        final /* synthetic */ d8.b f43645a;

        a(d8.b bVar) {
            y9.this = r1;
            this.f43645a = bVar;
        }

        @Override // com.afollestad.materialdialogs.MaterialDialog.k
        public void a(MaterialDialog materialDialog, DialogAction dialogAction) {
            if (new File(this.f43645a.f()).delete()) {
                to.c.d().p(new com.cv.lufick.common.misc.t0());
            }
        }
    }

    public y9(Activity activity) {
        this.f43644a = activity;
    }

    public static ArrayList<File> e(Activity activity) {
        ArrayList<File> arrayList = new ArrayList<>();
        try {
            File E0 = com.cv.lufick.common.helper.w4.E0(activity);
            if (E0 != null) {
                File[] listFiles = E0.listFiles();
                if (listFiles != null) {
                    Arrays.sort(listFiles, new v9());
                }
                if (listFiles != null && listFiles.length > 0) {
                    for (File file : listFiles) {
                        arrayList.add(file);
                    }
                }
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
        return arrayList;
    }

    public static /* synthetic */ int f(File file, File file2) {
        return Long.compare(file2.lastModified(), file.lastModified());
    }

    public /* synthetic */ void g(int i10, d8.b bVar, l6.c cVar) {
        k(cVar.f48275a, i10, bVar);
    }

    private void j(d8.b bVar) {
        new MaterialDialog.e(this.f43644a).S(R.string.delete).m(com.cv.lufick.common.helper.q3.e(R.string.delete_confirm)).M(com.cv.lufick.common.helper.q3.e(R.string.delete)).K(new a(bVar)).F(com.cv.lufick.common.helper.q3.e(R.string.close)).I(new x9()).P();
    }

    private void k(BSMenu bSMenu, int i10, d8.b bVar) {
        if (bSMenu == BSMenu.SAVE_OR_SHARE_TO_GALLERY) {
            l(this.f43644a, i10, true);
        } else if (bSMenu == BSMenu.DELETE) {
            j(bVar);
        }
    }

    public static void l(Activity activity, int i10, boolean z10) {
        Intent intent = new Intent(activity, SignaturePreviewActivity.class);
        intent.putExtra("SIGNATURE_POSITION_FOR_VIEW_PAGER_ACTIVITY", i10);
        intent.putExtra("SIGNATURE_SINGLE_IMAGE_VIEW_PAGER_ACTIVITY", z10);
        activity.startActivity(intent);
    }

    public ArrayList<d8.b> d(boolean z10) {
        ArrayList<d8.b> arrayList = new ArrayList<>();
        try {
            Iterator<File> it2 = e(this.f43644a).iterator();
            while (it2.hasNext()) {
                File next = it2.next();
                d8.b bVar = new d8.b();
                if (z10) {
                    bVar.h(true);
                }
                bVar.i(next.getPath());
                arrayList.add(bVar);
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
        return arrayList;
    }

    public void i(String str, int i10, d8.b bVar) {
        j6.j jVar = new j6.j(this.f43644a, str);
        jVar.f47003a = true;
        jVar.H(null, m6.e.k(CommunityMaterial.Icon.cmd_draw).k(com.cv.lufick.common.helper.q3.b(R.color.orange_500)));
        jVar.j(BSMenu.SAVE_OR_SHARE_TO_GALLERY, m6.e.l(CommunityMaterial.Icon3.cmd_share).k(com.cv.lufick.common.helper.q3.b(R.color.blue)), true);
        jVar.j(BSMenu.DELETE, m6.e.l(CommunityMaterial.Icon.cmd_delete).k(com.cv.lufick.common.helper.q3.b(R.color.red_900)), true);
        jVar.E(new w9(this, i10, bVar));
        jVar.s().show();
    }
}
