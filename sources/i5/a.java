package i5;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.g;
import androidx.recyclerview.widget.l;
import com.cv.docscanner.R;
import com.cv.docscanner.activity.BatchEditorActivity;
import com.cv.docscanner.common.t;
import com.cv.lufick.common.db.CVDatabaseHandler;
import com.cv.lufick.common.helper.k2;
import com.cv.lufick.common.misc.y0;
import com.cv.lufick.imagepicker.GalleryActivity;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
import com.mikepenz.iconics.view.IconicsImageView;
import i5.b;
/* compiled from: MovableFragment.java */
/* loaded from: classes2.dex */
public class a extends Fragment implements b.InterfaceC0569b {

    /* renamed from: a  reason: collision with root package name */
    RecyclerView f44884a;

    /* renamed from: b  reason: collision with root package name */
    b f44885b;

    /* renamed from: c  reason: collision with root package name */
    public IconicsImageView f44886c;

    /* compiled from: MovableFragment.java */
    /* renamed from: i5.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    class View$OnClickListenerC0568a implements View.OnClickListener {
        View$OnClickListenerC0568a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (a.this.getActivity() != null) {
                a.this.getActivity().onBackPressed();
            }
        }
    }

    public static int r(Context context) {
        int i10;
        try {
            i10 = h6.a.n(sh.a.f(context)) / IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED;
        } catch (Exception e10) {
            o6.a.h(e10);
            i10 = 0;
        }
        return Math.max(i10, 3);
    }

    @Override // i5.b.InterfaceC0569b
    public void c() {
        if (q() != null) {
            CVDatabaseHandler.c2().X2(q().f11104a);
            CVDatabaseHandler.c2().R0(q().f11104a.get(0).f13845a.z(), "manual_sorting");
            to.c.d().p(new y0());
        }
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f44884a.setLayoutManager(new GridLayoutManager(getContext(), r(getContext())));
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.movable_fragement, (ViewGroup) null);
        setHasOptionsMenu(true);
        IconicsImageView iconicsImageView = (IconicsImageView) inflate.findViewById(R.id.hint_icon);
        this.f44886c = iconicsImageView;
        iconicsImageView.setIcon(k2.q(CommunityMaterial.Icon.cmd_cursor_pointer));
        this.f44884a = (RecyclerView) inflate.findViewById(R.id.recycle_movable);
        this.f44884a.setLayoutManager(new GridLayoutManager(getContext(), GalleryActivity.T()));
        this.f44884a.setItemAnimator(new g());
        b bVar = new b(getContext(), this);
        this.f44885b = bVar;
        bVar.l(q().f11104a);
        new l(new t(this.f44885b)).g(this.f44884a);
        this.f44884a.setAdapter(this.f44885b);
        inflate.findViewById(R.id.close_page).setOnClickListener(new View$OnClickListenerC0568a());
        return inflate;
    }

    @Override // androidx.fragment.app.Fragment
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == 16908332) {
            getActivity().onBackPressed();
        }
        return super.onOptionsItemSelected(menuItem);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        b bVar = this.f44885b;
        if (bVar != null) {
            bVar.l(q().f11104a);
            this.f44885b.notifyDataSetChanged();
        }
    }

    public BatchEditorActivity q() {
        return (BatchEditorActivity) getActivity();
    }
}
