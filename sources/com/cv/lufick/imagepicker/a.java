package com.cv.lufick.imagepicker;

import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.fragment.app.e;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.cv.docscanner.R;
import com.cv.lufick.common.helper.k2;
import com.cv.lufick.imagepicker.NewGalleryActivity;
import com.google.android.material.chip.Chip;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
import com.mikepenz.iconics.view.IconicsImageView;
import h8.a0;
import h8.b0;
import h8.c0;
import i8.d;
import i8.e;
import i8.g;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.r;
/* compiled from: PickerFullScreenDialog.kt */
/* loaded from: classes2.dex */
public final class a extends e {

    /* renamed from: a */
    private NewGalleryActivity f15016a;

    /* renamed from: b */
    private int f15017b;

    /* renamed from: c */
    private NewGalleryActivity.ImageSourceType f15018c;

    /* renamed from: d */
    public RecyclerView f15019d;

    /* renamed from: e */
    private ViewPager2 f15020e;

    /* renamed from: f */
    private Chip f15021f;

    /* renamed from: g */
    private ImageView f15022g;

    /* renamed from: h */
    private ImageView f15023h;

    /* renamed from: i */
    private ug.a<g> f15024i;

    /* compiled from: PickerFullScreenDialog.kt */
    /* renamed from: com.cv.lufick.imagepicker.a$a */
    /* loaded from: classes2.dex */
    public /* synthetic */ class C0298a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f15025a;

        static {
            int[] iArr = new int[NewGalleryActivity.ImageSourceType.values().length];
            try {
                iArr[NewGalleryActivity.ImageSourceType.SELECTED_IMAGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[NewGalleryActivity.ImageSourceType.GALLERY_IMAGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f15025a = iArr;
        }
    }

    /* compiled from: PickerFullScreenDialog.kt */
    /* loaded from: classes2.dex */
    public static final class b extends xg.a<i8.e> {
        b() {
            a.this = r1;
        }

        @Override // xg.a, xg.c
        public View a(RecyclerView.e0 viewHolder) {
            r.g(viewHolder, "viewHolder");
            if (viewHolder instanceof e.a) {
                return ((e.a) viewHolder).d();
            }
            return null;
        }

        @Override // xg.a
        /* renamed from: d */
        public void c(View v10, int i10, sg.b<i8.e> fastAdapter, i8.e item) {
            r.g(v10, "v");
            r.g(fastAdapter, "fastAdapter");
            r.g(item, "item");
            a.this.u().W0(i10);
            a aVar = a.this;
            ViewPager2 viewPager2 = aVar.f15020e;
            if (viewPager2 == null) {
                r.x("imageViewPager");
                viewPager2 = null;
            }
            aVar.B(viewPager2.getCurrentItem());
        }
    }

    /* compiled from: PickerFullScreenDialog.kt */
    /* loaded from: classes2.dex */
    public static final class c extends ViewPager2.i {
        c() {
            a.this = r1;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.i
        public void onPageSelected(int i10) {
            super.onPageSelected(i10);
            a.this.B(i10);
        }
    }

    public a(NewGalleryActivity activity, int i10, NewGalleryActivity.ImageSourceType sourceType) {
        r.g(activity, "activity");
        r.g(sourceType, "sourceType");
        this.f15016a = activity;
        this.f15017b = i10;
        this.f15018c = sourceType;
    }

    private final boolean w(Uri uri) {
        boolean z10;
        if (uri == null) {
            return false;
        }
        List<i8.e> I0 = this.f15016a.x0().I0();
        r.f(I0, "getAdapterItems(...)");
        List<i8.e> list = I0;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            for (i8.e eVar : list) {
                if (r.b(eVar.f(), uri)) {
                    z10 = true;
                    break;
                }
            }
        }
        z10 = false;
        if (!z10) {
            return false;
        }
        return true;
    }

    public static final void x(a aVar, View view) {
        aVar.dismiss();
    }

    public static final void y(a aVar, View view) {
        ug.a<g> aVar2 = aVar.f15024i;
        ViewPager2 viewPager2 = null;
        if (aVar2 == null) {
            r.x("imagePickerAdapter");
            aVar2 = null;
        }
        ViewPager2 viewPager22 = aVar.f15020e;
        if (viewPager22 == null) {
            r.x("imageViewPager");
            viewPager22 = null;
        }
        g G0 = aVar2.G0(viewPager22.getCurrentItem());
        if (G0 != null) {
            Uri f10 = G0.f();
            List<i8.e> I0 = aVar.f15016a.x0().I0();
            r.f(I0, "getAdapterItems(...)");
            Iterator<i8.e> it2 = I0.iterator();
            int i10 = 0;
            while (true) {
                if (it2.hasNext()) {
                    if (r.b(it2.next().f(), f10)) {
                        break;
                    }
                    i10++;
                } else {
                    i10 = -1;
                    break;
                }
            }
            if (i10 != -1) {
                aVar.f15016a.W0(i10);
            } else {
                NewGalleryActivity newGalleryActivity = aVar.f15016a;
                ViewPager2 viewPager23 = aVar.f15020e;
                if (viewPager23 == null) {
                    r.x("imageViewPager");
                    viewPager23 = null;
                }
                newGalleryActivity.j0(f10, viewPager23.getCurrentItem());
                aVar.v().t1(aVar.f15016a.x0().I0().size() - 1);
                aVar.f15016a.V0();
            }
            ViewPager2 viewPager24 = aVar.f15020e;
            if (viewPager24 == null) {
                r.x("imageViewPager");
            } else {
                viewPager2 = viewPager24;
            }
            aVar.B(viewPager2.getCurrentItem());
        }
    }

    public static final boolean z(a aVar, View view, sg.c cVar, i8.e eVar, int i10) {
        int i11 = 0;
        if (!aVar.f15016a.P0()) {
            return false;
        }
        Uri f10 = eVar.f();
        ug.a<g> aVar2 = aVar.f15024i;
        ViewPager2 viewPager2 = null;
        if (aVar2 == null) {
            r.x("imagePickerAdapter");
            aVar2 = null;
        }
        List<g> I0 = aVar2.I0();
        r.f(I0, "getAdapterItems(...)");
        Iterator<g> it2 = I0.iterator();
        while (true) {
            if (it2.hasNext()) {
                if (r.b(it2.next().f(), f10)) {
                    break;
                }
                i11++;
            } else {
                i11 = -1;
                break;
            }
        }
        if (i11 != -1) {
            aVar.B(i11);
            ViewPager2 viewPager22 = aVar.f15020e;
            if (viewPager22 == null) {
                r.x("imageViewPager");
            } else {
                viewPager2 = viewPager22;
            }
            viewPager2.setCurrentItem(i11);
        }
        return true;
    }

    public final void B(int i10) {
        Uri uri;
        int i11;
        int i12 = i10 + 1;
        ug.a<g> aVar = this.f15024i;
        ImageView imageView = null;
        if (aVar == null) {
            r.x("imagePickerAdapter");
            aVar = null;
        }
        int size = aVar.I0().size();
        Chip chip = this.f15021f;
        if (chip == null) {
            r.x("imageChipCount");
            chip = null;
        }
        chip.setText(' ' + i12 + " / " + size + ' ');
        ViewPager2 viewPager2 = this.f15020e;
        if (viewPager2 == null) {
            r.x("imageViewPager");
            viewPager2 = null;
        }
        viewPager2.j(i10, true);
        ug.a<g> aVar2 = this.f15024i;
        if (aVar2 == null) {
            r.x("imagePickerAdapter");
            aVar2 = null;
        }
        g G0 = aVar2.G0(i10);
        if (G0 != null) {
            uri = G0.f();
        } else {
            uri = null;
        }
        boolean w10 = w(uri);
        ImageView imageView2 = this.f15022g;
        if (imageView2 == null) {
            r.x("selectedRadioView");
            imageView2 = null;
        }
        int i13 = 0;
        if (w10) {
            i11 = 0;
        } else {
            i11 = 8;
        }
        imageView2.setVisibility(i11);
        ImageView imageView3 = this.f15023h;
        if (imageView3 == null) {
            r.x("emptyRadioView");
        } else {
            imageView = imageView3;
        }
        if (w10) {
            i13 = 8;
        }
        imageView.setVisibility(i13);
    }

    public final void C(RecyclerView recyclerView) {
        r.g(recyclerView, "<set-?>");
        this.f15019d = recyclerView;
    }

    @Override // androidx.fragment.app.e, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R.style.NewFullScreenDialog);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        r.g(inflater, "inflater");
        View inflate = inflater.inflate(R.layout.activity_new_picker_full_image, viewGroup, false);
        r.f(inflate, "inflate(...)");
        View findViewById = inflate.findViewById(R.id.exit_img_preview);
        r.f(findViewById, "findViewById(...)");
        IconicsImageView iconicsImageView = (IconicsImageView) findViewById;
        View findViewById2 = inflate.findViewById(R.id.selection);
        r.f(findViewById2, "findViewById(...)");
        RelativeLayout relativeLayout = (RelativeLayout) findViewById2;
        this.f15021f = (Chip) inflate.findViewById(R.id.image_count_chip);
        this.f15020e = (ViewPager2) inflate.findViewById(R.id.image_view_pager);
        this.f15022g = (ImageView) inflate.findViewById(R.id.selected);
        this.f15023h = (ImageView) inflate.findViewById(R.id.unselected);
        iconicsImageView.setIcon(k2.i(CommunityMaterial.Icon.cmd_close).k(androidx.core.content.b.getColor(iconicsImageView.getContext(), 17170443)));
        iconicsImageView.setOnClickListener(new a0(this));
        this.f15024i = new ug.a<>();
        ViewPager2 viewPager2 = this.f15020e;
        ViewPager2 viewPager22 = null;
        if (viewPager2 == null) {
            r.x("imageViewPager");
            viewPager2 = null;
        }
        ug.a<g> aVar = this.f15024i;
        if (aVar == null) {
            r.x("imagePickerAdapter");
            aVar = null;
        }
        viewPager2.setAdapter(aVar);
        C((RecyclerView) inflate.findViewById(R.id.dialog_selected_recycleView));
        v().setLayoutManager(new LinearLayoutManager(requireContext(), 0, false));
        v().setAdapter(this.f15016a.x0());
        ImageView imageView = this.f15022g;
        if (imageView == null) {
            r.x("selectedRadioView");
            imageView = null;
        }
        imageView.setImageDrawable(new dh.c(com.cv.lufick.common.helper.c.d()).v(CommunityMaterial.Icon.cmd_check_circle).k(com.lufick.globalappsmodule.theme.b.f30219c));
        int i10 = C0298a.f15025a[this.f15018c.ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                for (d dVar : this.f15016a.f14997s.I0()) {
                    ug.a<g> aVar2 = this.f15024i;
                    if (aVar2 == null) {
                        r.x("imagePickerAdapter");
                        aVar2 = null;
                    }
                    aVar2.D0(new g(this, dVar.h()));
                }
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            for (i8.e eVar : this.f15016a.x0().I0()) {
                ug.a<g> aVar3 = this.f15024i;
                if (aVar3 == null) {
                    r.x("imagePickerAdapter");
                    aVar3 = null;
                }
                aVar3.D0(new g(this, eVar.f()));
            }
        }
        relativeLayout.setOnClickListener(new b0(this));
        this.f15016a.x0().n0(new b());
        this.f15016a.x0().q0(new c0(this));
        B(this.f15017b);
        ViewPager2 viewPager23 = this.f15020e;
        if (viewPager23 == null) {
            r.x("imageViewPager");
            viewPager23 = null;
        }
        viewPager23.j(this.f15017b, false);
        ViewPager2 viewPager24 = this.f15020e;
        if (viewPager24 == null) {
            r.x("imageViewPager");
        } else {
            viewPager22 = viewPager24;
        }
        viewPager22.g(new c());
        return inflate;
    }

    public final NewGalleryActivity u() {
        return this.f15016a;
    }

    public final RecyclerView v() {
        RecyclerView recyclerView = this.f15019d;
        if (recyclerView != null) {
            return recyclerView;
        }
        r.x("recyclerView");
        return null;
    }
}
