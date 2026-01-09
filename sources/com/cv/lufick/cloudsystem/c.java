package com.cv.lufick.cloudsystem;

import a6.g;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.j;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.afollestad.materialdialogs.DialogAction;
import com.afollestad.materialdialogs.MaterialDialog;
import com.cv.docscanner.R;
import com.cv.lufick.cloudsystem.CloudSyncSetting;
import com.cv.lufick.common.db.CVDatabaseHandler;
import com.cv.lufick.common.db.LocalDatabase;
import com.cv.lufick.common.exceptions.DSException;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.common.misc.SType;
import com.cv.lufick.common.misc.j0;
import com.cv.lufick.common.misc.r0;
import com.cv.lufick.common.model.i;
import java.util.ArrayList;
import java.util.List;
import m2.e;
import sg.l;
import z5.n;
import z5.o;
import z5.p;
import z5.q;
import z5.q0;
import z5.r;
import z5.s;
import z5.t;
import z5.u;
import z5.v;
import z5.w;
/* compiled from: CloudStorageDialog.java */
/* loaded from: classes2.dex */
public class c {

    /* compiled from: CloudStorageDialog.java */
    /* loaded from: classes2.dex */
    public class a implements DialogInterface.OnClickListener {

        /* renamed from: a */
        final /* synthetic */ i f13072a;

        /* renamed from: b */
        final /* synthetic */ CloudSyncSetting.a f13073b;

        /* renamed from: c */
        final /* synthetic */ Activity f13074c;

        a(i iVar, CloudSyncSetting.a aVar, Activity activity) {
            this.f13072a = iVar;
            this.f13073b = aVar;
            this.f13074c = activity;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            c.o(this.f13072a, this.f13073b, this.f13074c);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CloudStorageDialog.java */
    /* loaded from: classes2.dex */
    public class b implements DialogInterface.OnClickListener {

        /* renamed from: a */
        final /* synthetic */ Activity f13075a;

        b(Activity activity) {
            this.f13075a = activity;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            com.cv.lufick.cloudsystem.sync.a.d(this.f13075a, true);
        }
    }

    public static void A() {
        CVDatabaseHandler.c2().d3(0);
        CVDatabaseHandler.c2().U2(0);
        to.c.d().p(new r0());
    }

    public static void B(Activity activity, q0 q0Var) {
        if (activity == null) {
            return;
        }
        List<i> a12 = CVDatabaseHandler.c2().a1();
        if (a12.size() == 0) {
            l(activity);
            return;
        }
        View inflate = activity.getLayoutInflater().inflate(R.layout.cloud_setting_remove_layout, (ViewGroup) null);
        RecyclerView recyclerView = (RecyclerView) inflate.findViewById(R.id.recycler_view);
        ug.a aVar = new ug.a();
        ArrayList<com.mikepenz.fastadapter.items.a> p10 = p(activity, a12, false);
        p10.add(new e6.a());
        aVar.C0(p10);
        aVar.z0(true);
        recyclerView.setLayoutManager(new LinearLayoutManager(com.cv.lufick.common.helper.c.d()));
        recyclerView.setAdapter(aVar);
        aVar.q0(new n(new bb.b(activity, R.style.dialog_center_style).t(R.string.select_sync_account).v(inflate).w(), activity, q0Var));
    }

    public static void C(CloudSyncSetting.a aVar) {
        j activity = aVar.getActivity();
        if (activity == null) {
            return;
        }
        List<i> a12 = CVDatabaseHandler.c2().a1();
        View inflate = activity.getLayoutInflater().inflate(R.layout.cloud_setting_remove_layout, (ViewGroup) null);
        ((TextView) inflate.findViewById(R.id.extra_info_view)).setText(R.string.logout_info);
        RecyclerView recyclerView = (RecyclerView) inflate.findViewById(R.id.recycler_view);
        ug.a aVar2 = new ug.a();
        aVar2.C0(p(activity, a12, true));
        aVar2.z0(true);
        recyclerView.setLayoutManager(new LinearLayoutManager(com.cv.lufick.common.helper.c.d()));
        recyclerView.setAdapter(aVar2);
        aVar2.q0(new o(new bb.b(activity, R.style.dialog_center_style).t(R.string.remove_account).v(inflate).w(), aVar));
    }

    public static void l(Context context) {
        new MaterialDialog.e(context).S(R.string.sign_in_to_cloud_storage).x(R.array.cloud_connections).k(R.string.cloud_sync_info_txt).C(-1, new p()).L(R.string.select).Q(new q()).K(new r(context)).E(R.string.close).I(new s()).P();
    }

    public static void m(i iVar, CloudSyncSetting.a aVar) {
        j activity = aVar.getActivity();
        if (activity == null) {
            return;
        }
        bb.b t10 = new bb.b(activity).t(R.string.logout_confirmation);
        t10.i(activity.getString(R.string.account) + " : " + iVar.a()).p(R.string.yes, new a(iVar, aVar, activity)).k(R.string.f11023no, new t()).w();
    }

    public static void n(Activity activity) {
        if (activity == null) {
            return;
        }
        new bb.b(activity).t(R.string.sync_now).h(R.string.sync_now_confirmation).p(R.string.yes, new b(activity)).k(R.string.f11023no, new u()).w();
    }

    public static void o(i iVar, CloudSyncSetting.a aVar, Activity activity) {
        e.d(new v(iVar, activity)).g(new w(w4.B1(activity), activity, aVar), e.f48664k);
    }

    private static ArrayList<com.mikepenz.fastadapter.items.a> p(Activity activity, List<i> list, boolean z10) {
        ArrayList<com.mikepenz.fastadapter.items.a> arrayList = new ArrayList<>();
        for (i iVar : list) {
            arrayList.add(new com.cv.lufick.cloudsystem.a(iVar, w4.L(com.cv.lufick.common.helper.c.d().f().i("DEFAULT_ACCOUNT"), iVar.e())));
        }
        return arrayList;
    }

    public static /* synthetic */ boolean q(MaterialDialog materialDialog, View view, int i10, CharSequence charSequence) {
        return false;
    }

    public static /* synthetic */ void r(DialogInterface dialogInterface) {
        if (dialogInterface instanceof MaterialDialog) {
            try {
                AppCompatTextView appCompatTextView = (AppCompatTextView) ((MaterialDialog) dialogInterface).h();
                if (appCompatTextView == null) {
                    return;
                }
                appCompatTextView.setTextSize(2, 14.0f);
            } catch (Exception e10) {
                o6.a.h(e10);
            }
        }
    }

    public static /* synthetic */ void s(Context context, MaterialDialog materialDialog, DialogAction dialogAction) {
        int n10 = materialDialog.n();
        if (n10 >= 0) {
            Intent intent = new Intent(context, CloudLoginActivity.class);
            if (n10 == 0) {
                intent.putExtra("CLOUD_SELECTED", "GOOGLE_DRIVE");
                context.startActivity(intent);
                return;
            } else if (n10 == 1) {
                intent.putExtra("CLOUD_SELECTED", "DROP_BOX");
                context.startActivity(intent);
                return;
            } else if (n10 == 2) {
                int i10 = 0;
                for (i iVar : CVDatabaseHandler.c2().a1()) {
                    if (iVar.j() == SType.ONE_DRIVE) {
                        i10++;
                    }
                }
                if (i10 > 0) {
                    Toast.makeText(context, q3.e(R.string.logout_existing_account_info), 0).show();
                    return;
                }
                intent.putExtra("CLOUD_SELECTED", "ONE_DRIVE");
                context.startActivity(intent);
                return;
            } else if (n10 == 3) {
                intent.putExtra("CLOUD_SELECTED", "BOX_DRIVE");
                context.startActivity(intent);
                return;
            } else {
                return;
            }
        }
        Toast.makeText(context, (int) R.string.pls_select_cloud_storage, 0).show();
    }

    public static /* synthetic */ Integer w(i iVar, Activity activity) {
        if (w4.U0()) {
            SType j10 = iVar.j();
            SType sType = SType.ONE_DRIVE;
            if (j10 == sType) {
                new g6.p().j(activity);
                CloudFileSystem.e(sType);
            } else {
                SType j11 = iVar.j();
                SType sType2 = SType.GOOGLE_DRIVE;
                if (j11 == sType2) {
                    b6.e.j(iVar);
                    CloudFileSystem.e(sType2);
                } else {
                    SType j12 = iVar.j();
                    SType sType3 = SType.BOX_DRIVE;
                    if (j12 == sType3) {
                        g.o(activity);
                        CloudFileSystem.e(sType3);
                    } else {
                        SType j13 = iVar.j();
                        SType sType4 = SType.DROP_BOX;
                        if (j13 == sType4) {
                            CloudFileSystem.e(sType4);
                            LocalDatabase.I0().n();
                        }
                    }
                }
            }
            if (com.cv.lufick.common.helper.c.d().f().j("DEFAULT_ACCOUNT", "").equals(iVar.e())) {
                com.cv.lufick.common.helper.c.d().f().k("auto_sync", false);
                com.cv.lufick.common.helper.c.d().f().o("DEFAULT_ACCOUNT", "");
                com.cv.lufick.common.helper.c.d().f().o("SYNC_STATUS_MSG", "");
                com.cv.lufick.common.helper.c.d().f().o("LAST_SYNC_TIME_KEY", "");
                com.cv.lufick.cloudsystem.sync.a.a();
            }
            int a02 = CVDatabaseHandler.c2().a0(iVar);
            LocalDatabase.I0().n();
            if (a02 == 1) {
                return Integer.valueOf(a02);
            }
            return 0;
        }
        throw new DSException(q3.e(R.string.no_network), false);
    }

    public static /* synthetic */ Object x(MaterialDialog materialDialog, Activity activity, CloudSyncSetting.a aVar, e eVar) {
        if (materialDialog != null) {
            w4.k(materialDialog);
        }
        if (!eVar.m() && ((Integer) eVar.j()).intValue() == 1) {
            Toast.makeText(activity, activity.getString(R.string.logout_success), 0).show();
            aVar.u0(false);
        } else {
            Toast.makeText(activity, o6.a.h(eVar.i()), 1).show();
        }
        to.c.d().p(new j0());
        return null;
    }

    public static /* synthetic */ boolean y(androidx.appcompat.app.c cVar, Activity activity, q0 q0Var, View view, sg.c cVar2, l lVar, int i10) {
        cVar.dismiss();
        if (lVar instanceof com.cv.lufick.cloudsystem.a) {
            i iVar = ((com.cv.lufick.cloudsystem.a) lVar).f13057a;
            if (iVar == null) {
                return false;
            }
            if (w4.L(com.cv.lufick.common.helper.c.d().f().i("DEFAULT_ACCOUNT"), iVar.e())) {
                Toast.makeText(activity, q3.e(R.string.this_account_has_alreay_selected), 0).show();
            } else {
                com.cv.lufick.common.helper.c.d().f().o("DEFAULT_ACCOUNT", iVar.e());
                com.cv.lufick.common.helper.c.d().f().k("auto_sync", true);
                A();
                if (q0Var != null) {
                    q0Var.a();
                }
            }
        } else if (lVar instanceof e6.a) {
            l(activity);
        }
        return false;
    }

    public static /* synthetic */ boolean z(androidx.appcompat.app.c cVar, CloudSyncSetting.a aVar, View view, sg.c cVar2, l lVar, int i10) {
        cVar.dismiss();
        if (lVar instanceof com.cv.lufick.cloudsystem.a) {
            m(((com.cv.lufick.cloudsystem.a) lVar).f13057a, aVar);
            return false;
        }
        return false;
    }

    public static /* synthetic */ void t(MaterialDialog materialDialog, DialogAction dialogAction) {
    }
}
