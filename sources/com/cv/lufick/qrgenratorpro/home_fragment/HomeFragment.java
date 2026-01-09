package com.cv.lufick.qrgenratorpro.home_fragment;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.cv.docscanner.R;
import com.cv.lufick.qrgenratorpro.create_qr_activity.CreateQRActivity;
import com.cv.lufick.qrgenratorpro.util.QRUtils;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes2.dex */
public class HomeFragment extends Fragment {
    ImageView backBtn;
    RelativeLayout backBtnLayout;
    public ug.a<HomeQRItem> fastItemAdapter;
    List<HomeQRItem> list;
    RecyclerView recyclerView;

    public /* synthetic */ void lambda$onCreateView$0(View view) {
        Intent intent = new Intent(requireActivity(), CreateQRActivity.class);
        intent.putExtra("JSON_NAME", "frame_00000.json");
        startActivity(intent);
    }

    public /* synthetic */ void lambda$onCreateView$1(View view) {
        Intent intent = new Intent(requireActivity(), SavedQRActivity.class);
        intent.putExtra("HISTORY_NOT_IN_FRAGMENT", true);
        startActivity(intent);
    }

    public /* synthetic */ void lambda$onCreateView$2(View view) {
        getActivity().onBackPressed();
    }

    public /* synthetic */ boolean lambda$onCreateView$3(View view, sg.c cVar, HomeQRItem homeQRItem, int i10) {
        Intent intent = new Intent(requireActivity(), CreateQRActivity.class);
        intent.putExtra("JSON_NAME", homeQRItem.jsonName);
        startActivity(intent);
        return true;
    }

    public /* synthetic */ boolean lambda$setTemplatesAdapter$4(View view, sg.c cVar, HomeQRItem homeQRItem, int i10) {
        Intent intent = new Intent(requireActivity(), CreateQRActivity.class);
        intent.putExtra("JSON_NAME", homeQRItem.jsonName);
        startActivity(intent);
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.fragment_home, (ViewGroup) null);
        this.recyclerView = (RecyclerView) inflate.findViewById(R.id.home_recycler_view);
        this.backBtn = (ImageView) inflate.findViewById(R.id.back_btn);
        this.backBtnLayout = (RelativeLayout) inflate.findViewById(R.id.back_btn_layout);
        this.backBtn.setImageDrawable(new dh.c(this.backBtn.getContext(), CommunityMaterial.Icon2.cmd_keyboard_backspace).k(com.lufick.globalappsmodule.theme.b.f30222f));
        ((ImageView) inflate.findViewById(R.id.home_fragment_header)).setImageDrawable(QRUtils.getIcons(requireActivity(), com.lufick.globalappsmodule.theme.b.f30219c, CommunityMaterial.Icon3.cmd_view_dashboard));
        ((FrameLayout) inflate.findViewById(R.id.create_qr)).setOnClickListener(new a(this));
        ((FrameLayout) inflate.findViewById(R.id.view_saved_qr)).setOnClickListener(new b(this));
        this.backBtnLayout.setOnClickListener(new c(this));
        this.list = new ArrayList();
        for (int i10 = 1; i10 <= 33; i10++) {
            this.list.add(new HomeQRItem(requireActivity(), "frame_0000" + i10 + ".json", "frame_0000" + i10 + ".webp"));
        }
        setTemplatesAdapter();
        this.fastItemAdapter.q0(new d(this));
        return inflate;
    }

    public void setTemplatesAdapter() {
        this.recyclerView.setLayoutManager(new GridLayoutManager(getActivity(), QRUtils.getColumnCountAtleast3(getActivity())));
        ug.a<HomeQRItem> aVar = new ug.a<>();
        this.fastItemAdapter = aVar;
        aVar.C0(this.list);
        this.recyclerView.setAdapter(this.fastItemAdapter);
        this.fastItemAdapter.q0(new e(this));
    }
}
