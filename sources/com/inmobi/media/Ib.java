package com.inmobi.media;

import android.content.Context;
import android.graphics.Point;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.viewpager.widget.ViewPager;
import java.util.HashMap;
/* loaded from: classes4.dex */
public final class Ib extends AbstractC0957k8 implements ViewPager.j {

    /* renamed from: b  reason: collision with root package name */
    public final String f21579b;

    /* renamed from: c  reason: collision with root package name */
    public final ViewPager f21580c;

    /* renamed from: d  reason: collision with root package name */
    public final Point f21581d;

    /* renamed from: e  reason: collision with root package name */
    public final Point f21582e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f21583f;

    /* renamed from: g  reason: collision with root package name */
    public C0852d8 f21584g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Ib(Context context) {
        super(context, (byte) 0);
        kotlin.jvm.internal.r.g(context, "context");
        this.f21579b = Ib.class.getSimpleName();
        this.f21581d = new Point();
        this.f21582e = new Point();
        setClipChildren(false);
        setLayerType(1, null);
        ViewPager viewPager = new ViewPager(getContext());
        this.f21580c = viewPager;
        viewPager.c(this);
        addView(viewPager);
    }

    @Override // com.inmobi.media.AbstractC0957k8
    public final void a(H7 scrollableContainerAsset, InterfaceC0972l8 dataSource, int i10, int i11, C0852d8 c0852d8) {
        D7 d72;
        FrameLayout.LayoutParams layoutParams;
        kotlin.jvm.internal.r.g(scrollableContainerAsset, "scrollableContainerAsset");
        kotlin.jvm.internal.r.g(dataSource, "dataSource");
        Q7 q72 = null;
        if (scrollableContainerAsset.B > 0) {
            d72 = (D7) scrollableContainerAsset.A.get(0);
        } else {
            d72 = null;
        }
        if (d72 != null) {
            HashMap hashMap = C0853d9.f22403c;
            ViewGroup.LayoutParams a10 = N8.a(d72, this);
            kotlin.jvm.internal.r.e(a10, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            layoutParams = (FrameLayout.LayoutParams) a10;
            layoutParams.setMarginStart(20);
            layoutParams.setMarginEnd(20);
            layoutParams.gravity = i11;
        } else {
            layoutParams = null;
        }
        ViewPager viewPager = this.f21580c;
        if (viewPager != null) {
            viewPager.setLayoutParams(layoutParams);
            if (dataSource instanceof Q7) {
                q72 = (Q7) dataSource;
            }
            viewPager.setAdapter(q72);
            viewPager.setOffscreenPageLimit(2);
            viewPager.setPageMargin(16);
            viewPager.setCurrentItem(i10);
        }
        this.f21584g = c0852d8;
    }

    @Override // androidx.viewpager.widget.ViewPager.j
    public final void onPageScrollStateChanged(int i10) {
        boolean z10;
        if (i10 != 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        this.f21583f = z10;
    }

    @Override // androidx.viewpager.widget.ViewPager.j
    public final void onPageScrolled(int i10, float f10, int i11) {
        if (this.f21583f) {
            invalidate();
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.j
    public final void onPageSelected(int i10) {
        ViewGroup.LayoutParams layoutParams;
        FrameLayout.LayoutParams layoutParams2;
        int i11;
        kotlin.jvm.internal.r.f(this.f21579b, "TAG");
        ViewPager viewPager = this.f21580c;
        if (viewPager != null) {
            layoutParams = viewPager.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        } else {
            layoutParams2 = null;
        }
        C0852d8 c0852d8 = this.f21584g;
        if (c0852d8 != null) {
            if (layoutParams2 != null) {
                c0852d8.f22397k = i10;
                H7 asset = c0852d8.f22389c.b(i10);
                if (asset != null) {
                    W7 w72 = c0852d8.f22390d;
                    kotlin.jvm.internal.r.g(asset, "asset");
                    X7 x72 = w72.f22056a;
                    if (!x72.f22073a) {
                        C1087t7 c1087t7 = x72.f22074b;
                        c1087t7.getClass();
                        kotlin.jvm.internal.r.g(asset, "asset");
                        if (!c1087t7.f22954n.contains(Integer.valueOf(i10)) && !c1087t7.f22960t) {
                            c1087t7.m();
                            if (!c1087t7.f22960t) {
                                c1087t7.f22954n.add(Integer.valueOf(i10));
                                asset.f21538y = System.currentTimeMillis();
                                if (c1087t7.f22958r) {
                                    HashMap a10 = c1087t7.a(asset);
                                    InterfaceC0879f5 interfaceC0879f5 = c1087t7.f22950j;
                                    if (interfaceC0879f5 != null) {
                                        String TAG = c1087t7.f22953m;
                                        kotlin.jvm.internal.r.f(TAG, "TAG");
                                        ((C0894g5) interfaceC0879f5).a(TAG, "Page-view impression record request");
                                    }
                                    asset.a("page_view", a10, (C0971l7) null, c1087t7.f22950j);
                                } else {
                                    c1087t7.f22955o.add(asset);
                                }
                            }
                        }
                    }
                }
                int i12 = c0852d8.f22397k;
                if (i12 == 0) {
                    i11 = 8388611;
                } else if (i12 == c0852d8.f22389c.d() - 1) {
                    i11 = 8388613;
                } else {
                    i11 = 1;
                }
                layoutParams2.gravity = i11;
            }
            ViewPager viewPager2 = this.f21580c;
            if (viewPager2 != null) {
                viewPager2.requestLayout();
            }
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i10, int i11, int i12, int i13) {
        Point point = this.f21581d;
        point.x = i10 / 2;
        point.y = i11 / 2;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent ev) {
        Point point;
        double ceil;
        double ceil2;
        int i10;
        Point point2;
        Point point3;
        kotlin.jvm.internal.r.g(ev, "ev");
        int action = ev.getAction();
        if (action != 0) {
            if (action != 1) {
                int i11 = this.f21581d.x;
                Point point4 = this.f21582e;
                ev.offsetLocation(i11 - point4.x, point3.y - point4.y);
            } else {
                float f10 = this.f21582e.x;
                float x10 = ev.getX();
                ViewPager viewPager = this.f21580c;
                kotlin.jvm.internal.r.d(viewPager);
                int currentItem = viewPager.getCurrentItem();
                androidx.viewpager.widget.a adapter = this.f21580c.getAdapter();
                kotlin.jvm.internal.r.d(adapter);
                int count = adapter.getCount();
                int width = this.f21580c.getWidth();
                int width2 = getWidth();
                if (currentItem != 0 && count - 1 != currentItem) {
                    float f11 = (width2 - width) / 2;
                    if (f10 < f11 && x10 < f11) {
                        ceil = Math.ceil((f11 - x10) / width);
                        ceil2 = -ceil;
                        i10 = (int) ceil2;
                    } else {
                        float f12 = (width2 + width) / 2;
                        if (f10 > f12 && x10 > f12) {
                            ceil2 = Math.ceil((x10 - f12) / width);
                            i10 = (int) ceil2;
                        }
                        i10 = 0;
                    }
                } else {
                    int i12 = width2 - width;
                    if (currentItem == 0) {
                        float f13 = i12;
                        if (f10 > f13 && x10 > f13) {
                            ceil2 = Math.ceil((x10 - f13) / width);
                            i10 = (int) ceil2;
                        }
                    } else {
                        float f14 = i12;
                        if (f10 < f14 && x10 < f14) {
                            ceil = Math.ceil((f14 - x10) / width);
                            ceil2 = -ceil;
                            i10 = (int) ceil2;
                        }
                    }
                    i10 = 0;
                }
                if (i10 != 0) {
                    ev.setAction(3);
                    ViewPager viewPager2 = this.f21580c;
                    if (viewPager2 != null) {
                        viewPager2.setCurrentItem(viewPager2.getCurrentItem() + i10);
                    }
                }
                int i13 = this.f21581d.x;
                Point point5 = this.f21582e;
                ev.offsetLocation(i13 - point5.x, point2.y - point5.y);
            }
        } else {
            this.f21582e.x = (int) ev.getX();
            this.f21582e.y = (int) ev.getY();
            int i14 = this.f21581d.x;
            Point point6 = this.f21582e;
            ev.offsetLocation(i14 - point6.x, point.y - point6.y);
        }
        ViewPager viewPager3 = this.f21580c;
        if (viewPager3 == null) {
            return false;
        }
        return viewPager3.dispatchTouchEvent(ev);
    }
}
