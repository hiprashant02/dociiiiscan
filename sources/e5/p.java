package e5;

import android.app.Dialog;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.graphics.PointF;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.cv.docscanner.R;
import com.cv.docscanner.activity.NewBatchEditorActivity;
import com.cv.lufick.common.enums.BottomItemsEnum;
import com.cv.lufick.common.helper.CustomViewPager;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.common.helper.x0;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.cmpview.f0;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.chip.Chip;
import com.microsoft.identity.common.java.authscheme.TokenAuthenticationScheme;
import g5.q7;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
/* compiled from: NewBatchEditorCropDialog.java */
/* loaded from: classes2.dex */
public class p extends androidx.fragment.app.e {

    /* renamed from: a */
    s4.n f41893a;

    /* renamed from: b */
    NewBatchEditorActivity f41894b;

    /* renamed from: c */
    private Dialog f41895c;

    /* renamed from: d */
    public CustomViewPager f41896d;

    /* renamed from: e */
    MaterialCardView f41897e;

    /* renamed from: f */
    MaterialCardView f41898f;

    /* renamed from: g */
    RecyclerView f41899g;

    /* renamed from: h */
    Chip f41900h;

    /* renamed from: i */
    ug.a f41901i;

    /* compiled from: NewBatchEditorCropDialog.java */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class b {

        /* renamed from: a */
        static final /* synthetic */ int[] f41903a;

        static {
            int[] iArr = new int[BottomItemsEnum.values().length];
            f41903a = iArr;
            try {
                iArr[BottomItemsEnum.CLOSE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f41903a[BottomItemsEnum.CROP_FREE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f41903a[BottomItemsEnum.AUTO_DETECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f41903a[BottomItemsEnum.LEFT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f41903a[BottomItemsEnum.RIGHT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f41903a[BottomItemsEnum.CROP_SAVE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f41903a[BottomItemsEnum.MORE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    private q7 B() {
        return this.f41893a.d(this.f41896d.getCurrentItem());
    }

    private NewBatchEditorActivity C() {
        try {
            if (getActivity() != null) {
                return (NewBatchEditorActivity) getActivity();
            }
            return null;
        } catch (Exception e10) {
            o6.a.h(e10);
            return null;
        }
    }

    private void D(View view) {
        this.f41896d = (CustomViewPager) view.findViewById(R.id.viewpager);
        this.f41899g = (RecyclerView) view.findViewById(R.id.menu_recycler_view);
        this.f41897e = (MaterialCardView) view.findViewById(R.id.left_icon);
        this.f41898f = (MaterialCardView) view.findViewById(R.id.right_icon);
        this.f41900h = (Chip) view.findViewById(R.id.page_no_chip);
        this.f41901i = new ug.a();
        this.f41894b.f11274t = true;
    }

    public /* synthetic */ boolean E(View view, sg.c cVar, com.cv.lufick.common.model.b bVar, int i10) {
        w(bVar);
        return true;
    }

    public /* synthetic */ void F(View view) {
        CustomViewPager customViewPager = this.f41896d;
        customViewPager.M(customViewPager.getCurrentItem() - 1, true);
    }

    public /* synthetic */ void G(View view) {
        CustomViewPager customViewPager = this.f41896d;
        customViewPager.M(customViewPager.getCurrentItem() + 1, true);
    }

    private void H() {
        try {
            int i10 = getResources().getConfiguration().orientation;
            if (i10 == 2) {
                requireActivity().setRequestedOrientation(0);
            } else if (i10 == 1) {
                requireActivity().setRequestedOrientation(1);
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    private void I() {
        this.f41901i.C0(z());
        this.f41901i.p0(false);
        this.f41901i.z0(false);
        this.f41901i.y0(true);
        this.f41899g.setAdapter(this.f41901i);
        this.f41899g.setLayoutManager(new GridLayoutManager(C(), z().size()));
        this.f41901i.q0(new n(this));
    }

    public void J() {
        Chip chip = this.f41900h;
        chip.setText(q3.e(R.string.page) + TokenAuthenticationScheme.SCHEME_DELIMITER + (this.f41896d.getCurrentItem() + 1) + " of " + this.f41894b.f11269o.size());
    }

    private void K() {
        this.f41896d.setAdapter(this.f41893a);
        this.f41896d.setCurrentItem(this.f41894b.f11275u);
        this.f41893a.notifyDataSetChanged();
        J();
        if (this.f41896d.getCurrentItem() == 0) {
            this.f41897e.setVisibility(8);
            this.f41898f.setVisibility(0);
        } else if (this.f41896d.getCurrentItem() + 1 == this.f41894b.f11269o.size()) {
            this.f41897e.setVisibility(0);
            this.f41898f.setVisibility(8);
        } else {
            this.f41897e.setVisibility(0);
            this.f41898f.setVisibility(0);
        }
        this.f41896d.c(new a());
        this.f41897e.setOnClickListener(new l(this));
        this.f41898f.setOnClickListener(new m(this));
    }

    private void L() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(getString(R.string.apply_no_crop_to_all_pages));
        arrayList.add(getString(R.string.apply_current_crop_to_all_pages));
        arrayList.add(getString(R.string.apply_auto_crop_to_all_pages));
        x0.n(this.f41894b, getString(R.string.select_crop_options), arrayList, new o(this));
    }

    public void v(int i10) {
        Map<Integer, PointF> e10;
        for (int i11 = 0; i11 < this.f41894b.f11269o.size(); i11++) {
            try {
                try {
                    if (i10 == 0) {
                        this.f41894b.f11269o.get(i11).f43356o.setPreviewPoints(z7.a.e());
                    } else if (1 == i10) {
                        if (B().f43356o.map != null) {
                            e10 = z7.a.b(B().f43356o.map);
                        } else {
                            e10 = z7.a.e();
                        }
                        this.f41894b.f11269o.get(i11).f43356o.setPreviewPoints(e10);
                        this.f41894b.f11269o.get(i11).f43356o.rotation = B().f43356o.rotation;
                    } else if (2 == i10) {
                        NewBatchEditorActivity newBatchEditorActivity = this.f41894b;
                        newBatchEditorActivity.f11273s = true;
                        newBatchEditorActivity.f11269o.get(i11).f43356o.map = null;
                    }
                } catch (Exception e11) {
                    Toast.makeText(this.f41894b, o6.a.h(e11), 0).show();
                }
            } finally {
                this.f41893a.notifyDataSetChanged();
            }
        }
    }

    private void w(com.cv.lufick.common.model.b bVar) {
        q7 B = B();
        switch (b.f41903a[bVar.f13785a.ordinal()]) {
            case 1:
                x();
                return;
            case 2:
                f0 f0Var = B.f43345d;
                if (f0Var != null) {
                    f0Var.O(z7.a.e());
                    B.o(z7.a.e());
                    return;
                }
                return;
            case 3:
                f0 f0Var2 = B.f43345d;
                if (f0Var2 != null) {
                    f0Var2.o(B, true);
                    return;
                }
                return;
            case 4:
                f0 f0Var3 = B.f43345d;
                if (f0Var3 != null) {
                    f0Var3.F();
                    B.f43356o.setPreviewRotation((int) B.f43345d.f14299l);
                    return;
                }
                return;
            case 5:
                f0 f0Var4 = B.f43345d;
                if (f0Var4 != null) {
                    f0Var4.G();
                    B.f43356o.setPreviewRotation((int) B.f43345d.f14299l);
                    return;
                }
                return;
            case 6:
                NewBatchEditorActivity newBatchEditorActivity = this.f41894b;
                if (newBatchEditorActivity != null) {
                    newBatchEditorActivity.Y(B);
                    NewBatchEditorActivity newBatchEditorActivity2 = this.f41894b;
                    newBatchEditorActivity2.f11272r.E(newBatchEditorActivity2.f11269o);
                    this.f41894b.f11280z.R();
                    y();
                    return;
                }
                return;
            case 7:
                L();
                return;
            default:
                return;
        }
    }

    private void x() {
        Iterator<q7> it2 = this.f41894b.f11269o.iterator();
        while (it2.hasNext()) {
            it2.next().a();
        }
        y();
    }

    private void y() {
        this.f41894b.f11274t = false;
        Dialog dialog = this.f41895c;
        if (dialog != null) {
            dialog.dismiss();
        }
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f41893a.notifyDataSetChanged();
    }

    @Override // androidx.fragment.app.e, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(2, R.style.CropDialogTheme);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        super.onCreateView(layoutInflater, viewGroup, bundle);
        View inflate = layoutInflater.inflate(R.layout.inflate_new_batch_editor_crop_dialog, viewGroup, false);
        this.f41894b = C();
        H();
        if (this.f41894b == null) {
            try {
                dismiss();
                Toast.makeText(inflate.getContext(), q3.e(R.string.unable_to_process_request), 0).show();
                Dialog dialog = this.f41895c;
                if (dialog != null) {
                    dialog.dismiss();
                }
            } catch (Exception e10) {
                o6.a.h(e10);
            }
            o6.a.h(new Exception("Found empty data NewBatchEditorCropDialog"));
            return inflate;
        }
        D(inflate);
        NewBatchEditorActivity newBatchEditorActivity = this.f41894b;
        this.f41893a = new s4.n(newBatchEditorActivity, newBatchEditorActivity.f11269o);
        K();
        I();
        return inflate;
    }

    @Override // androidx.fragment.app.e, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        requireActivity().setRequestedOrientation(-1);
    }

    @Override // androidx.fragment.app.e, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        Dialog dialog = getDialog();
        this.f41895c = dialog;
        if (dialog == null) {
            return;
        }
        dialog.getWindow().setLayout(-1, -1);
        this.f41895c.getWindow().setWindowAnimations(R.style.dialog_fade_animation);
        w4.x1(this.f41895c.getWindow(), -16777216);
    }

    public ArrayList<com.mikepenz.fastadapter.items.a> z() {
        ArrayList<com.mikepenz.fastadapter.items.a> arrayList = new ArrayList<>();
        arrayList.add(new com.cv.lufick.common.model.b(BottomItemsEnum.CLOSE, this.f41894b));
        arrayList.add(new com.cv.lufick.common.model.b(BottomItemsEnum.CROP_FREE, this.f41894b));
        arrayList.add(new com.cv.lufick.common.model.b(BottomItemsEnum.AUTO_DETECT, this.f41894b));
        arrayList.add(new com.cv.lufick.common.model.b(BottomItemsEnum.RIGHT, this.f41894b));
        arrayList.add(new com.cv.lufick.common.model.b(BottomItemsEnum.MORE, this.f41894b));
        arrayList.add(new com.cv.lufick.common.model.b(BottomItemsEnum.CROP_SAVE, this.f41894b).withSetSelected(true));
        return arrayList;
    }

    /* compiled from: NewBatchEditorCropDialog.java */
    /* loaded from: classes2.dex */
    public class a implements ViewPager.j {
        a() {
            p.this = r1;
        }

        @Override // androidx.viewpager.widget.ViewPager.j
        public void onPageSelected(int i10) {
            p.this.J();
            if (i10 == 0) {
                p.this.f41897e.setVisibility(8);
            } else {
                p.this.f41897e.setVisibility(0);
            }
            if (i10 + 1 == p.this.f41894b.f11269o.size()) {
                p.this.f41898f.setVisibility(8);
            } else {
                p.this.f41898f.setVisibility(0);
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.j
        public void onPageScrollStateChanged(int i10) {
        }

        @Override // androidx.viewpager.widget.ViewPager.j
        public void onPageScrolled(int i10, float f10, int i11) {
        }
    }
}
