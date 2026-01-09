package h6;

import android.content.Context;
import android.view.WindowManager;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.cv.lufick.common.ViewTypeModels.ViewLayout;
import com.cv.lufick.common.helper.e0;
import com.cv.lufick.common.helper.p4;
import com.cv.lufick.common.helper.w4;
/* compiled from: CustomLayoutManager.java */
/* loaded from: classes2.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private ug.a f44185a;

    /* renamed from: b  reason: collision with root package name */
    private RecyclerView f44186b;

    /* renamed from: c  reason: collision with root package name */
    private Context f44187c;

    /* renamed from: d  reason: collision with root package name */
    private String f44188d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CustomLayoutManager.java */
    /* renamed from: h6.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public class C0562a extends GridLayoutManager.c {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ GridLayoutManager f44189e;

        C0562a(GridLayoutManager gridLayoutManager) {
            this.f44189e = gridLayoutManager;
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.c
        public int f(int i10) {
            if (a.this.f44185a.getItemViewType(i10) != 123421) {
                if (a.this.f44185a.G0(i10) instanceof p4) {
                    return this.f44189e.g3();
                }
                return 1;
            }
            return this.f44189e.g3();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CustomLayoutManager.java */
    /* loaded from: classes2.dex */
    public class b extends GridLayoutManager.c {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ GridLayoutManager f44191e;

        b(GridLayoutManager gridLayoutManager) {
            this.f44191e = gridLayoutManager;
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.c
        public int f(int i10) {
            try {
                if (a.this.f44185a.getItemViewType(i10) != 123421) {
                    if (!(a.this.f44185a.G0(i10) instanceof p4)) {
                        return 1;
                    }
                    return this.f44191e.g3();
                }
                return this.f44191e.g3();
            } catch (Exception e10) {
                o6.a.h(e10);
                return 1;
            }
        }
    }

    public a(ug.a aVar, RecyclerView recyclerView, Context context, String str) {
        this.f44185a = aVar;
        this.f44186b = recyclerView;
        this.f44187c = context;
        this.f44188d = str;
    }

    public static int c(Context context) {
        int i10;
        try {
            i10 = n(sh.a.f(context)) / 190;
        } catch (Exception e10) {
            o6.a.h(e10);
            i10 = 0;
        }
        return Math.max(i10, 2);
    }

    public static com.cv.lufick.common.model.p d() {
        return e("IMAGE_ACTIVITY_VIEW_LAYOUT_KEY_V2");
    }

    public static com.cv.lufick.common.model.p e(String str) {
        ViewLayout i10 = i(com.cv.lufick.common.helper.c.d(), str);
        if (i10 != ViewLayout.GRID_VIEW_COMPAT && i10 != ViewLayout.GRID_VIEW && i10 != ViewLayout.GRID_VIEW_3X3 && i10 != ViewLayout.GRID_VIEW_4X4 && i10 != ViewLayout.FULL_PAGE) {
            return new d();
        }
        return new h6.b();
    }

    public static com.cv.lufick.common.model.q f() {
        return h("HOME_ACTIVITY_VIEW_LAYOUT_KEY_V2");
    }

    public static com.cv.lufick.common.model.q g(ViewLayout viewLayout) {
        if (viewLayout != ViewLayout.GRID_VIEW_COMPAT && viewLayout != ViewLayout.GRID_VIEW) {
            return new h();
        }
        return new f();
    }

    public static com.cv.lufick.common.model.q h(String str) {
        return g(i(com.cv.lufick.common.helper.c.d(), str));
    }

    public static ViewLayout i(Context context, String str) {
        try {
            return ViewLayout.toEnum(com.cv.lufick.common.helper.c.d().f().j(str, ViewLayout.LIST_VIEW.name()));
        } catch (Exception unused) {
            return ViewLayout.LIST_VIEW;
        }
    }

    public static int j(Context context) {
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (windowManager == null) {
            return 0;
        }
        int rotation = windowManager.getDefaultDisplay().getRotation();
        if (rotation != 0) {
            if (rotation != 1) {
                if (rotation != 2) {
                    if (rotation != 3) {
                        return 0;
                    }
                }
            }
            return 2;
        }
        return 1;
    }

    private RecyclerView.o k() {
        int i10;
        ViewLayout i11 = i(this.f44187c, this.f44188d);
        if ((i11 == ViewLayout.GRID_VIEW_3X3 || i11 == ViewLayout.GRID_VIEW_COMPAT) && j(this.f44187c) != 2) {
            i10 = 3;
        } else if (i11 == ViewLayout.GRID_VIEW_4X4 && j(this.f44187c) != 2) {
            i10 = 4;
        } else {
            i10 = c(this.f44187c);
        }
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this.f44187c, i10);
        gridLayoutManager.o3(new b(gridLayoutManager));
        return gridLayoutManager;
    }

    public static boolean m() {
        if (!w4.e1() && !e0.O()) {
            return false;
        }
        return true;
    }

    public static int n(int i10) {
        return Math.round(i10 / (com.cv.lufick.common.helper.c.d().getResources().getDisplayMetrics().xdpi / 160.0f));
    }

    public void b() {
        RecyclerView.o k10;
        RecyclerView.o layoutManager = this.f44186b.getLayoutManager();
        ViewLayout i10 = i(this.f44187c, this.f44188d);
        if (i10 != ViewLayout.GRID_VIEW_COMPAT && i10 != ViewLayout.GRID_VIEW_3X3 && i10 != ViewLayout.GRID_VIEW_4X4 && i10 != ViewLayout.GRID_VIEW) {
            k10 = l();
        } else {
            k10 = k();
        }
        if ((layoutManager instanceof GridLayoutManager) && (k10 instanceof GridLayoutManager)) {
            if (((GridLayoutManager) layoutManager).g3() == ((GridLayoutManager) k10).g3()) {
                return;
            }
        } else if ((layoutManager instanceof LinearLayoutManager) && (k10 instanceof LinearLayoutManager) && layoutManager.getClass().equals(k10.getClass())) {
            return;
        }
        this.f44186b.setLayoutManager(k10);
        this.f44186b.setItemAnimator(new androidx.recyclerview.widget.g());
        this.f44186b.setAdapter(this.f44185a);
    }

    public RecyclerView.o l() {
        if (m()) {
            GridLayoutManager gridLayoutManager = new GridLayoutManager(this.f44187c, 2);
            gridLayoutManager.o3(new C0562a(gridLayoutManager));
            return gridLayoutManager;
        }
        return new LinearLayoutManager(this.f44187c);
    }
}
