package com.cv.lufick.qrgenratorpro.history_fragment;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Toast;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.afollestad.materialdialogs.DialogAction;
import com.afollestad.materialdialogs.MaterialDialog;
import com.cv.docscanner.R;
import com.cv.docscanner.activity.AppMainActivity;
import com.cv.lufick.common.helper.k3;
import com.cv.lufick.common.helper.m0;
import com.cv.lufick.common.helper.n3;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.r4;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.qrgenratorpro.my_qr_db.MyQRData;
import com.cv.lufick.qrgenratorpro.my_qr_db.MyQRDbHandler;
import com.cv.lufick.qrgenratorpro.saved_qr.QRCodeSavedActivity;
import com.cv.lufick.qrgenratorpro.util.QRUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import sg.b;
/* loaded from: classes2.dex */
public class HistoryFragment extends Fragment implements HistoryItemMenuOptionListener, DeleteItemsInterface {
    public androidx.appcompat.view.b actionMode;
    private ah.a actionModeHelper;
    LinearLayout emptyQRLayout;
    public ug.a<HistoryItem> fastItemAdapter;
    HistoryItem historyItem;
    Boolean isNotInFragment;
    MyQRData myQRData;
    RecyclerView recyclerView;
    yg.a selectExtension;
    public n3 selectionListener;
    Toolbar toolbar;
    private ah.c<HistoryItem> undoHelper;

    private void deleteAlertDialog() {
        new MaterialDialog.e(requireActivity()).T(q3.e(R.string.confirmation)).m(q3.e(R.string.delete_confirm)).f(false).M(q3.e(R.string.delete)).K(new m(this)).F(q3.e(R.string.cancel)).I(new n()).h(q3.e(R.string.move_to_trash), com.cv.lufick.common.helper.c.d().f().d(AppMainActivity.N, true), null).P();
    }

    public /* synthetic */ void lambda$deleteAlertDialog$9(MaterialDialog materialDialog, DialogAction dialogAction) {
        com.cv.lufick.common.helper.c.d().f().k(AppMainActivity.N, materialDialog.s());
        try {
            if (com.cv.lufick.common.helper.c.d().f().c(AppMainActivity.N)) {
                moveToTrashQR(this.myQRData.getQrNo());
            } else if (m0.g(this.myQRData)) {
                Toast.makeText(requireActivity(), "File deleted from storage successfully", 0).show();
            }
            this.fastItemAdapter.E0();
            addQRListInAdapter();
            hideAndShowEmptyView();
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public static /* synthetic */ Object lambda$moveToTrashQR$13(long j10) {
        MyQRDbHandler.getInstance().moveToTrashMYQR(j10);
        return null;
    }

    public static /* synthetic */ Object lambda$moveToTrashQR$14(MaterialDialog materialDialog, m2.e eVar) {
        w4.k(materialDialog);
        if (!eVar.m()) {
            Toast.makeText(com.cv.lufick.common.helper.c.d(), q3.e(R.string.moved_to_trash), 1).show();
            return null;
        }
        o6.a.h(eVar.i());
        return null;
    }

    public /* synthetic */ boolean lambda$onCreateView$0(View view, sg.c cVar, HistoryItem historyItem, int i10) {
        if (this.fastItemAdapter.Q().size() == 0) {
            this.myQRData = historyItem.myQRData;
            viewQRCode();
            return false;
        }
        return false;
    }

    public /* synthetic */ boolean lambda$onCreateView$1(View view, sg.c cVar, HistoryItem historyItem, int i10) {
        Boolean k10 = this.actionModeHelper.k(historyItem);
        if (k10 != null) {
            return k10.booleanValue();
        }
        return false;
    }

    public /* synthetic */ boolean lambda$onCreateView$2(View view, sg.c cVar, HistoryItem historyItem, int i10) {
        this.selectExtension.I(true);
        this.actionMode = this.actionModeHelper.l((com.cv.lufick.common.activity.b) requireActivity(), i10);
        androidx.appcompat.view.b g10 = this.actionModeHelper.g((com.cv.lufick.common.activity.b) requireActivity());
        this.actionMode = g10;
        if (g10 != null) {
            return true;
        }
        return false;
    }

    public /* synthetic */ void lambda$onCreateView$3(Set set, ArrayList arrayList) {
        for (int i10 = 0; i10 < set.size(); i10++) {
            if (MyQRDbHandler.getInstance().deleteMyQR(((HistoryItem) ((b.e) arrayList.get(i10)).f52480b).myQRData.getQrNo()) > 0) {
                new File(((HistoryItem) ((b.e) arrayList.get(i10)).f52480b).myQRData.getQrImagePath()).delete();
                hideAndShowEmptyView();
            }
        }
    }

    public /* synthetic */ void lambda$onDeleteItems$11(MaterialDialog materialDialog, DialogAction dialogAction) {
        com.cv.lufick.common.helper.c.d().f().k(AppMainActivity.N, materialDialog.s());
        try {
            if (com.cv.lufick.common.helper.c.d().f().c(AppMainActivity.N)) {
                for (HistoryItem historyItem : this.fastItemAdapter.P()) {
                    moveToTrashQR(historyItem.myQRData.getQrNo());
                }
            } else {
                this.undoHelper.f(requireActivity().findViewById(16908290), "Item removed", "Undo", 1, this.fastItemAdapter.Q());
            }
            this.actionMode.c();
            this.fastItemAdapter.E0();
            addQRListInAdapter();
            hideAndShowEmptyView();
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public static /* synthetic */ Object lambda$renameQR$15(long j10, String str) {
        MyQRDbHandler.getInstance().renameMYQR(j10, str);
        return null;
    }

    public static /* synthetic */ Object lambda$renameQR$16(MaterialDialog materialDialog, m2.e eVar) {
        w4.k(materialDialog);
        if (!eVar.m()) {
            Toast.makeText(com.cv.lufick.common.helper.c.d(), q3.e(R.string.rename), 1).show();
            return null;
        }
        o6.a.h(eVar.i());
        return null;
    }

    public /* synthetic */ boolean lambda$showMenu$4(MenuItem menuItem) {
        switch (menuItem.getItemId()) {
            case R.id.action_delete /* 2131361942 */:
                deleteAlertDialog();
                return true;
            case R.id.action_rename /* 2131361951 */:
                showQRHistoryRenameDialog();
                return true;
            case R.id.action_share /* 2131361953 */:
                QRUtils.shareImageToSocialMedia(requireActivity(), this.myQRData.getQrImagePath(), null);
                return true;
            case R.id.action_view /* 2131361955 */:
                viewQRCode();
                return true;
            default:
                return false;
        }
    }

    public /* synthetic */ void lambda$showQRHistoryRenameDialog$5(EditText editText, r4 r4Var, MaterialDialog materialDialog, DialogAction dialogAction) {
        String obj = editText.getText().toString();
        if (TextUtils.isEmpty(obj)) {
            Toast.makeText(getActivity(), (int) R.string.qr_empty_text, 0).show();
        } else {
            startQRRenameProcess(this.myQRData.getQrNo(), obj);
        }
        r4Var.b(editText);
    }

    public static /* synthetic */ void lambda$showQRHistoryRenameDialog$6(r4 r4Var, EditText editText, MaterialDialog materialDialog, DialogAction dialogAction) {
        r4Var.b(editText);
        materialDialog.dismiss();
    }

    public static /* synthetic */ Exception lambda$startQRRenameProcess$7(long j10, String str) {
        try {
            MyQRDbHandler.getInstance().renameMYQR(j10, str);
            return null;
        } catch (Exception e10) {
            return e10;
        }
    }

    public /* synthetic */ Object lambda$startQRRenameProcess$8(k3 k3Var, m2.e eVar) {
        k3Var.e();
        if (eVar.m()) {
            Toast.makeText(getActivity(), o6.a.h(eVar.i()), 0).show();
            return null;
        }
        Toast.makeText(getActivity(), q3.e(R.string.rename), 1).show();
        this.fastItemAdapter.E0();
        addQRListInAdapter();
        hideAndShowEmptyView();
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0098, code lost:
        r4.setAccessible(true);
        r1 = r4.get(r0);
        java.lang.Class.forName(r1.getClass().getName()).getMethod("setForceShowIcon", java.lang.Boolean.TYPE).invoke(r1, java.lang.Boolean.TRUE);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void showMenu(android.view.View r8) {
        /*
            r7 = this;
            androidx.appcompat.widget.d1 r0 = new androidx.appcompat.widget.d1
            androidx.fragment.app.j r1 = r7.requireActivity()
            r0.<init>(r1, r8)
            r8 = 2131689489(0x7f0f0011, float:1.9007995E38)
            r0.c(r8)
            android.view.Menu r8 = r0.a()
            r1 = 2131361955(0x7f0a00a3, float:1.8343677E38)
            android.view.MenuItem r8 = r8.findItem(r1)
            androidx.fragment.app.j r1 = r7.requireActivity()
            int r2 = com.lufick.globalappsmodule.theme.b.f30222f
            com.mikepenz.community_material_typeface_library.CommunityMaterial$Icon2 r3 = com.mikepenz.community_material_typeface_library.CommunityMaterial.Icon2.cmd_image_search
            android.graphics.drawable.Drawable r1 = com.cv.lufick.qrgenratorpro.util.QRUtils.getIcons(r1, r2, r3)
            r8.setIcon(r1)
            android.view.Menu r8 = r0.a()
            r1 = 2131361942(0x7f0a0096, float:1.834365E38)
            android.view.MenuItem r8 = r8.findItem(r1)
            androidx.fragment.app.j r1 = r7.requireActivity()
            int r2 = com.lufick.globalappsmodule.theme.b.f30222f
            com.mikepenz.community_material_typeface_library.CommunityMaterial$Icon r3 = com.mikepenz.community_material_typeface_library.CommunityMaterial.Icon.cmd_delete
            android.graphics.drawable.Drawable r1 = com.cv.lufick.qrgenratorpro.util.QRUtils.getIcons(r1, r2, r3)
            r8.setIcon(r1)
            android.view.Menu r8 = r0.a()
            r1 = 2131361953(0x7f0a00a1, float:1.8343673E38)
            android.view.MenuItem r8 = r8.findItem(r1)
            androidx.fragment.app.j r1 = r7.requireActivity()
            int r2 = com.lufick.globalappsmodule.theme.b.f30222f
            com.mikepenz.community_material_typeface_library.CommunityMaterial$Icon3 r3 = com.mikepenz.community_material_typeface_library.CommunityMaterial.Icon3.cmd_share_variant
            android.graphics.drawable.Drawable r1 = com.cv.lufick.qrgenratorpro.util.QRUtils.getIcons(r1, r2, r3)
            r8.setIcon(r1)
            android.view.Menu r8 = r0.a()
            r1 = 2131361951(0x7f0a009f, float:1.8343669E38)
            android.view.MenuItem r8 = r8.findItem(r1)
            androidx.fragment.app.j r1 = r7.requireActivity()
            int r2 = com.lufick.globalappsmodule.theme.b.f30222f
            com.mikepenz.community_material_typeface_library.CommunityMaterial$Icon3 r3 = com.mikepenz.community_material_typeface_library.CommunityMaterial.Icon3.cmd_pencil_outline
            android.graphics.drawable.Drawable r1 = com.cv.lufick.qrgenratorpro.util.QRUtils.getIcons(r1, r2, r3)
            r8.setIcon(r1)
            com.cv.lufick.qrgenratorpro.history_fragment.a r8 = new com.cv.lufick.qrgenratorpro.history_fragment.a
            r8.<init>(r7)
            r0.e(r8)
            java.lang.Class<androidx.appcompat.widget.d1> r8 = androidx.appcompat.widget.d1.class
            java.lang.reflect.Field[] r8 = r8.getDeclaredFields()     // Catch: java.lang.Exception -> Lc5
            int r1 = r8.length     // Catch: java.lang.Exception -> Lc5
            r2 = 0
            r3 = r2
        L88:
            if (r3 >= r1) goto Lc9
            r4 = r8[r3]     // Catch: java.lang.Exception -> Lc5
            java.lang.String r5 = "mPopup"
            java.lang.String r6 = r4.getName()     // Catch: java.lang.Exception -> Lc5
            boolean r5 = r5.equals(r6)     // Catch: java.lang.Exception -> Lc5
            if (r5 == 0) goto Lc2
            r8 = 1
            r4.setAccessible(r8)     // Catch: java.lang.Exception -> Lc5
            java.lang.Object r1 = r4.get(r0)     // Catch: java.lang.Exception -> Lc5
            java.lang.Class r3 = r1.getClass()     // Catch: java.lang.Exception -> Lc5
            java.lang.String r3 = r3.getName()     // Catch: java.lang.Exception -> Lc5
            java.lang.Class r3 = java.lang.Class.forName(r3)     // Catch: java.lang.Exception -> Lc5
            java.lang.String r4 = "setForceShowIcon"
            java.lang.Class[] r5 = new java.lang.Class[r8]     // Catch: java.lang.Exception -> Lc5
            java.lang.Class r6 = java.lang.Boolean.TYPE     // Catch: java.lang.Exception -> Lc5
            r5[r2] = r6     // Catch: java.lang.Exception -> Lc5
            java.lang.reflect.Method r3 = r3.getMethod(r4, r5)     // Catch: java.lang.Exception -> Lc5
            java.lang.Object[] r8 = new java.lang.Object[r8]     // Catch: java.lang.Exception -> Lc5
            java.lang.Boolean r4 = java.lang.Boolean.TRUE     // Catch: java.lang.Exception -> Lc5
            r8[r2] = r4     // Catch: java.lang.Exception -> Lc5
            r3.invoke(r1, r8)     // Catch: java.lang.Exception -> Lc5
            goto Lc9
        Lc2:
            int r3 = r3 + 1
            goto L88
        Lc5:
            r8 = move-exception
            o6.a.h(r8)
        Lc9:
            r0.f()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cv.lufick.qrgenratorpro.history_fragment.HistoryFragment.showMenu(android.view.View):void");
    }

    private void showQRHistoryRenameDialog() {
        View inflate = LayoutInflater.from(getActivity()).inflate(R.layout.input_dialog_rename, (ViewGroup) null);
        EditText editText = (EditText) inflate.findViewById(R.id.edittext);
        r4 r4Var = new r4();
        r4Var.e(editText);
        new MaterialDialog.e(requireActivity()).f(false).T(q3.e(R.string.rename)).o(inflate, false).M(q3.e(R.string.f11025ok)).K(new i(this, editText, r4Var)).F(q3.e(R.string.cancel)).I(new j(r4Var, editText)).P();
    }

    private void viewQRCode() {
        Intent intent = new Intent(requireActivity(), QRCodeSavedActivity.class);
        intent.putExtra("QR_CODE_FILE_LOCATION", this.myQRData.getQrImagePath());
        startActivity(intent);
    }

    public void addQRListInAdapter() {
        ArrayList<MyQRData> allMyQR = MyQRDbHandler.getInstance().getAllMyQR(0);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator<MyQRData> it2 = allMyQR.iterator();
        while (it2.hasNext()) {
            HistoryItem historyItem = new HistoryItem(requireActivity(), it2.next(), this);
            if (!new File(historyItem.myQRData.getQrImagePath()).exists()) {
                arrayList.add(historyItem);
            } else {
                arrayList2.add(historyItem);
            }
        }
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            MyQRDbHandler.getInstance().deleteMyQR(((HistoryItem) it3.next()).myQRData.getQrNo());
        }
        this.fastItemAdapter.C0(arrayList2);
    }

    public void hideAndShowEmptyView() {
        if (this.fastItemAdapter.I0().size() == 0) {
            this.emptyQRLayout.setVisibility(0);
            this.recyclerView.setVisibility(8);
            return;
        }
        this.emptyQRLayout.setVisibility(8);
        this.recyclerView.setVisibility(0);
    }

    public void moveToTrashQR(long j10) {
        m2.e.d(new k(j10)).g(new l(w4.B1(getActivity())), m2.e.f48664k);
    }

    @Override // com.cv.lufick.qrgenratorpro.history_fragment.HistoryItemMenuOptionListener
    public void onClickMoreOption(View view, HistoryItem historyItem) {
        if (this.fastItemAdapter.Q().size() == 0) {
            this.myQRData = historyItem.myQRData;
            this.historyItem = historyItem;
            showMenu(view);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        setHasOptionsMenu(true);
        View inflate = layoutInflater.inflate(R.layout.fragment_history, (ViewGroup) null);
        this.emptyQRLayout = (LinearLayout) inflate.findViewById(R.id.empty_qr_list);
        this.toolbar = (Toolbar) inflate.findViewById(R.id.history_toolbar);
        ((com.cv.lufick.common.activity.b) getActivity()).setSupportActionBar(this.toolbar);
        ((com.cv.lufick.common.activity.b) getActivity()).getSupportActionBar().t(false);
        this.recyclerView = (RecyclerView) inflate.findViewById(R.id.saved_qr_recycler_view);
        Boolean valueOf = Boolean.valueOf(requireActivity().getIntent().getBooleanExtra("HISTORY_NOT_IN_FRAGMENT", false));
        this.isNotInFragment = valueOf;
        if (valueOf.booleanValue()) {
            ((com.cv.lufick.common.activity.b) getActivity()).getSupportActionBar().k();
        }
        ug.a<HistoryItem> aVar = new ug.a<>();
        this.fastItemAdapter = aVar;
        aVar.z0(true);
        this.fastItemAdapter.setHasStableIds(true);
        this.fastItemAdapter.p0(true);
        this.fastItemAdapter.x0(true);
        this.fastItemAdapter.y0(true);
        this.actionModeHelper = new ah.a(this.fastItemAdapter, R.menu.delete_menu, new DeleteItemActionBarCallBack(requireActivity(), this));
        addQRListInAdapter();
        this.selectionListener = new n3();
        yg.a aVar2 = (yg.a) this.fastItemAdapter.A(yg.a.class);
        this.selectExtension = aVar2;
        aVar2.J(this.selectionListener);
        this.recyclerView.setAdapter(this.fastItemAdapter);
        this.fastItemAdapter.q0(new o(this));
        this.fastItemAdapter.s0(new p(this));
        this.fastItemAdapter.t0(new q(this));
        this.undoHelper = new ah.c<>(this.fastItemAdapter, new b(this));
        hideAndShowEmptyView();
        return inflate;
    }

    @Override // com.cv.lufick.qrgenratorpro.history_fragment.DeleteItemsInterface
    public void onDeleteItems() {
        new MaterialDialog.e(requireActivity()).T(q3.e(R.string.confirmation)).m(q3.e(R.string.delete_confirm)).f(false).M(q3.e(R.string.delete)).K(new c(this)).F(q3.e(R.string.cancel)).I(new d()).h(q3.e(R.string.move_to_trash), com.cv.lufick.common.helper.c.d().f().d(AppMainActivity.N, true), null).P();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        androidx.appcompat.view.b bVar = this.actionMode;
        if (bVar != null) {
            bVar.c();
        }
        super.onDestroy();
    }

    public void renameQR(long j10, String str) {
        m2.e.d(new g(j10, str)).g(new h(w4.B1(getActivity())), m2.e.f48664k);
    }

    public void startQRRenameProcess(long j10, String str) {
        m2.e.d(new e(j10, str)).g(new f(this, new k3(getActivity()).j()), m2.e.f48664k);
    }
}
