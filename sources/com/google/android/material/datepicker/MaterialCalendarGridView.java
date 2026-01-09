package com.google.android.material.datepicker;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.widget.GridView;
import android.widget.ListAdapter;
import androidx.core.view.accessibility.y;
import androidx.core.view.g1;
import com.google.android.material.R$id;
import com.google.android.material.internal.u;
import java.util.Calendar;
import java.util.Iterator;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public final class MaterialCalendarGridView extends GridView {

    /* renamed from: a  reason: collision with root package name */
    private final Calendar f17174a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f17175b;

    /* loaded from: classes3.dex */
    class a extends androidx.core.view.a {
        a() {
        }

        @Override // androidx.core.view.a
        public void g(View view, y yVar) {
            super.g(view, yVar);
            yVar.d0(null);
        }
    }

    public MaterialCalendarGridView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void a(int i10, Rect rect) {
        if (i10 == 33) {
            setSelection(getAdapter2().m());
        } else if (i10 == 130) {
            setSelection(getAdapter2().b());
        } else {
            super.onFocusChanged(true, i10, rect);
        }
    }

    private View c(int i10) {
        return getChildAt(i10 - getFirstVisiblePosition());
    }

    private static int d(View view) {
        return view.getLeft() + (view.getWidth() / 2);
    }

    private static boolean e(Long l10, Long l11, Long l12, Long l13) {
        if (l10 == null || l11 == null || l12 == null || l13 == null || l12.longValue() > l11.longValue() || l13.longValue() < l10.longValue()) {
            return true;
        }
        return false;
    }

    @Override // android.widget.GridView, android.widget.AdapterView
    /* renamed from: b */
    public m getAdapter2() {
        return (m) super.getAdapter();
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        getAdapter2().notifyDataSetChanged();
    }

    @Override // android.view.View
    protected final void onDraw(Canvas canvas) {
        int a10;
        int d10;
        int a11;
        int d11;
        int i10;
        int i11;
        int i12;
        int i13;
        int left;
        int left2;
        MaterialCalendarGridView materialCalendarGridView = this;
        super.onDraw(canvas);
        m adapter2 = getAdapter2();
        d<?> dVar = adapter2.f17259b;
        c cVar = adapter2.f17261d;
        int max = Math.max(adapter2.b(), getFirstVisiblePosition());
        int min = Math.min(adapter2.m(), getLastVisiblePosition());
        Long item = adapter2.getItem(max);
        Long item2 = adapter2.getItem(min);
        Iterator<androidx.core.util.d<Long, Long>> it2 = dVar.q0().iterator();
        while (it2.hasNext()) {
            androidx.core.util.d<Long, Long> next = it2.next();
            Long l10 = next.f4785a;
            if (l10 != null) {
                if (next.f4786b != null) {
                    long longValue = l10.longValue();
                    long longValue2 = next.f4786b.longValue();
                    if (!e(item, item2, Long.valueOf(longValue), Long.valueOf(longValue2))) {
                        boolean e10 = u.e(this);
                        if (longValue < item.longValue()) {
                            if (adapter2.h(max)) {
                                left2 = 0;
                            } else if (!e10) {
                                left2 = materialCalendarGridView.c(max - 1).getRight();
                            } else {
                                left2 = materialCalendarGridView.c(max - 1).getLeft();
                            }
                            d10 = left2;
                            a10 = max;
                        } else {
                            materialCalendarGridView.f17174a.setTimeInMillis(longValue);
                            a10 = adapter2.a(materialCalendarGridView.f17174a.get(5));
                            d10 = d(materialCalendarGridView.c(a10));
                        }
                        if (longValue2 > item2.longValue()) {
                            if (adapter2.i(min)) {
                                left = getWidth();
                            } else if (!e10) {
                                left = materialCalendarGridView.c(min).getRight();
                            } else {
                                left = materialCalendarGridView.c(min).getLeft();
                            }
                            d11 = left;
                            a11 = min;
                        } else {
                            materialCalendarGridView.f17174a.setTimeInMillis(longValue2);
                            a11 = adapter2.a(materialCalendarGridView.f17174a.get(5));
                            d11 = d(materialCalendarGridView.c(a11));
                        }
                        int itemId = (int) adapter2.getItemId(a10);
                        int i14 = max;
                        int i15 = min;
                        int itemId2 = (int) adapter2.getItemId(a11);
                        while (itemId <= itemId2) {
                            int numColumns = getNumColumns() * itemId;
                            int numColumns2 = (numColumns + getNumColumns()) - 1;
                            View c10 = materialCalendarGridView.c(numColumns);
                            int top = c10.getTop() + cVar.f17197a.c();
                            m mVar = adapter2;
                            int bottom = c10.getBottom() - cVar.f17197a.b();
                            if (!e10) {
                                if (numColumns > a10) {
                                    i13 = 0;
                                } else {
                                    i13 = d10;
                                }
                                if (a11 > numColumns2) {
                                    i12 = getWidth();
                                } else {
                                    i12 = d11;
                                }
                            } else {
                                if (a11 > numColumns2) {
                                    i10 = 0;
                                } else {
                                    i10 = d11;
                                }
                                if (numColumns > a10) {
                                    i11 = getWidth();
                                } else {
                                    i11 = d10;
                                }
                                int i16 = i10;
                                i12 = i11;
                                i13 = i16;
                            }
                            canvas.drawRect(i13, top, i12, bottom, cVar.f17204h);
                            itemId++;
                            materialCalendarGridView = this;
                            it2 = it2;
                            adapter2 = mVar;
                        }
                        materialCalendarGridView = this;
                        max = i14;
                        min = i15;
                    }
                }
            } else {
                materialCalendarGridView = this;
            }
        }
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View
    protected void onFocusChanged(boolean z10, int i10, Rect rect) {
        if (z10) {
            a(i10, rect);
        } else {
            super.onFocusChanged(false, i10, rect);
        }
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i10, KeyEvent keyEvent) {
        if (!super.onKeyDown(i10, keyEvent)) {
            return false;
        }
        if (getSelectedItemPosition() == -1 || getSelectedItemPosition() >= getAdapter2().b()) {
            return true;
        }
        if (19 != i10) {
            return false;
        }
        setSelection(getAdapter2().b());
        return true;
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View
    public void onMeasure(int i10, int i11) {
        if (this.f17175b) {
            super.onMeasure(i10, View.MeasureSpec.makeMeasureSpec(16777215, Integer.MIN_VALUE));
            getLayoutParams().height = getMeasuredHeight();
            return;
        }
        super.onMeasure(i10, i11);
    }

    @Override // android.widget.GridView, android.widget.AdapterView
    public void setSelection(int i10) {
        if (i10 < getAdapter2().b()) {
            super.setSelection(getAdapter2().b());
        } else {
            super.setSelection(i10);
        }
    }

    public MaterialCalendarGridView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f17174a = s.i();
        if (i.I(getContext())) {
            setNextFocusLeftId(R$id.cancel_button);
            setNextFocusRightId(R$id.confirm_button);
        }
        this.f17175b = i.K(getContext());
        g1.p0(this, new a());
    }

    @Override // android.widget.AdapterView
    public final void setAdapter(ListAdapter listAdapter) {
        if (listAdapter instanceof m) {
            super.setAdapter(listAdapter);
            return;
        }
        throw new IllegalArgumentException(String.format("%1$s must have its Adapter set to a %2$s", MaterialCalendarGridView.class.getCanonicalName(), m.class.getCanonicalName()));
    }
}
