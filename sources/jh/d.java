package jh;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.mikepenz.materialdrawer.R$attr;
import com.mikepenz.materialdrawer.R$color;
import com.mikepenz.materialdrawer.R$dimen;
import com.mikepenz.materialdrawer.R$drawable;
import com.mikepenz.materialdrawer.R$id;
import com.mikepenz.materialdrawer.model.ContainerDrawerItem;
import java.util.List;
import jh.b;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: DrawerUtils.java */
/* loaded from: classes2.dex */
public class d {
    private static void a(Context context, ViewGroup viewGroup) {
        LinearLayout linearLayout = new LinearLayout(context);
        ViewGroup.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        linearLayout.setMinimumHeight((int) sh.a.a(1.0f, context));
        linearLayout.setOrientation(1);
        linearLayout.setBackgroundColor(sh.a.m(context, R$attr.material_drawer_divider, R$color.material_drawer_divider));
        viewGroup.addView(linearLayout, layoutParams);
    }

    public static ViewGroup b(Context context, c cVar, View.OnClickListener onClickListener) {
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        linearLayout.setOrientation(1);
        linearLayout.setBackgroundColor(sh.a.m(context, R$attr.material_drawer_background, R$color.material_drawer_background));
        if (cVar.O) {
            a(context, linearLayout);
        }
        c(cVar, linearLayout, onClickListener);
        return linearLayout;
    }

    public static void c(c cVar, ViewGroup viewGroup, View.OnClickListener onClickListener) {
        for (mh.a aVar : cVar.f47180f0) {
            View generateView = aVar.generateView(viewGroup.getContext(), viewGroup);
            generateView.setTag(aVar);
            if (aVar.isEnabled()) {
                generateView.setOnClickListener(onClickListener);
            }
            viewGroup.addView(generateView);
            oh.a.f(generateView);
        }
        viewGroup.setPadding(0, 0, 0, 0);
    }

    public static int d(c cVar, long j10) {
        if (j10 != -1) {
            for (int i10 = 0; i10 < cVar.e().getItemCount(); i10++) {
                if (cVar.e().G(i10).getIdentifier() == j10) {
                    return i10;
                }
            }
            return -1;
        }
        return -1;
    }

    public static void e(c cVar, View.OnClickListener onClickListener) {
        Context context = cVar.f47205s.getContext();
        List<mh.a> list = cVar.f47180f0;
        if (list != null && list.size() > 0) {
            cVar.N = b(context, cVar, onClickListener);
        }
        if (cVar.N != null) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
            layoutParams.addRule(12, 1);
            ViewGroup viewGroup = cVar.N;
            int i10 = R$id.material_drawer_sticky_footer;
            viewGroup.setId(i10);
            cVar.f47205s.addView(cVar.N, layoutParams);
            if (cVar.f47193m || cVar.f47197o) {
                cVar.N.setPadding(0, 0, 0, sh.a.d(context));
            }
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) cVar.V.getLayoutParams();
            layoutParams2.addRule(2, i10);
            cVar.V.setLayoutParams(layoutParams2);
            if (cVar.Q) {
                View view = new View(context);
                cVar.P = view;
                view.setBackgroundResource(R$drawable.material_drawer_shadow_top);
                cVar.f47205s.addView(cVar.P, -1, context.getResources().getDimensionPixelSize(R$dimen.material_drawer_sticky_footer_elevation));
                RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) cVar.P.getLayoutParams();
                layoutParams3.addRule(2, i10);
                cVar.P.setLayoutParams(layoutParams3);
            }
            RecyclerView recyclerView = cVar.V;
            recyclerView.setPadding(recyclerView.getPaddingLeft(), cVar.V.getPaddingTop(), cVar.V.getPaddingRight(), context.getResources().getDimensionPixelSize(R$dimen.material_drawer_padding));
        }
        if (cVar.K != null) {
            if (cVar.V != null) {
                if (cVar.L) {
                    cVar.g().d(new ContainerDrawerItem().n(cVar.K).o(ContainerDrawerItem.Position.BOTTOM));
                    return;
                } else {
                    cVar.g().d(new ContainerDrawerItem().n(cVar.K).o(ContainerDrawerItem.Position.NONE));
                    return;
                }
            }
            throw new RuntimeException("can't use a footerView without a recyclerView");
        }
    }

    public static void f(c cVar) {
        cVar.getClass();
        if (cVar.I != null) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
            layoutParams.addRule(10, 1);
            View view = cVar.I;
            int i10 = R$id.material_drawer_sticky_header;
            view.setId(i10);
            cVar.f47205s.addView(cVar.I, 0, layoutParams);
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) cVar.V.getLayoutParams();
            layoutParams2.addRule(3, i10);
            cVar.V.setLayoutParams(layoutParams2);
            cVar.I.setBackgroundColor(sh.a.m(cVar.f47175d, R$attr.material_drawer_background, R$color.material_drawer_background));
            if (cVar.J) {
                cVar.I.setElevation(sh.a.a(4.0f, cVar.f47175d));
            }
            cVar.V.setPadding(0, 0, 0, 0);
        }
        if (cVar.E != null) {
            if (cVar.V != null) {
                if (cVar.G) {
                    cVar.h().d(new ContainerDrawerItem().n(cVar.E).m(cVar.H).l(cVar.F).o(ContainerDrawerItem.Position.TOP));
                } else {
                    cVar.h().d(new ContainerDrawerItem().n(cVar.E).m(cVar.H).l(cVar.F).o(ContainerDrawerItem.Position.NONE));
                }
                RecyclerView recyclerView = cVar.V;
                recyclerView.setPadding(recyclerView.getPaddingLeft(), 0, cVar.V.getPaddingRight(), cVar.V.getPaddingBottom());
                return;
            }
            throw new RuntimeException("can't use a headerView without a recyclerView");
        }
    }

    public static void g(c cVar, mh.a aVar, View view, Boolean bool) {
        boolean z10;
        boolean z11 = false;
        if (aVar != null && (aVar instanceof mh.b) && !aVar.isSelectable()) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            cVar.l();
            view.setActivated(true);
            view.setSelected(true);
            cVar.e().v();
            ViewGroup viewGroup = cVar.N;
            if (viewGroup != null && (viewGroup instanceof LinearLayout)) {
                LinearLayout linearLayout = (LinearLayout) viewGroup;
                int i10 = 0;
                while (true) {
                    if (i10 >= linearLayout.getChildCount()) {
                        break;
                    } else if (linearLayout.getChildAt(i10) == view) {
                        cVar.f47171b = i10;
                        break;
                    } else {
                        i10++;
                    }
                }
            }
        }
        if (bool != null) {
            if (bool.booleanValue()) {
                if (aVar instanceof lh.b) {
                    lh.b bVar = (lh.b) aVar;
                    if (bVar.a() != null) {
                        z11 = bVar.a().a(view, -1, aVar);
                    }
                }
                b.a aVar2 = cVar.f47190k0;
                if (aVar2 != null) {
                    z11 = aVar2.a(view, -1, aVar);
                }
            }
            if (!z11) {
                cVar.c();
            }
        }
    }

    public static DrawerLayout.f h(c cVar, DrawerLayout.f fVar) {
        if (fVar != null) {
            Integer num = cVar.f47211y;
            if (num != null && (num.intValue() == 5 || cVar.f47211y.intValue() == 8388613)) {
                ((ViewGroup.MarginLayoutParams) fVar).rightMargin = 0;
                fVar.setMarginEnd(0);
                Resources resources = cVar.f47175d.getResources();
                int i10 = R$dimen.material_drawer_margin;
                ((ViewGroup.MarginLayoutParams) fVar).leftMargin = resources.getDimensionPixelSize(i10);
                fVar.setMarginEnd(cVar.f47175d.getResources().getDimensionPixelSize(i10));
            }
            int i11 = cVar.f47210x;
            if (i11 > -1) {
                ((ViewGroup.MarginLayoutParams) fVar).width = i11;
            } else {
                ((ViewGroup.MarginLayoutParams) fVar).width = oh.a.b(cVar.f47175d);
            }
        }
        return fVar;
    }

    public static void i(c cVar, int i10, Boolean bool) {
        ViewGroup viewGroup;
        if (i10 > -1 && (viewGroup = cVar.N) != null && (viewGroup instanceof LinearLayout)) {
            LinearLayout linearLayout = (LinearLayout) viewGroup;
            if (cVar.O) {
                i10++;
            }
            if (linearLayout.getChildCount() > i10 && i10 >= 0) {
                g(cVar, (mh.a) linearLayout.getChildAt(i10).getTag(R$id.material_drawer_item), linearLayout.getChildAt(i10), bool);
            }
        }
    }
}
