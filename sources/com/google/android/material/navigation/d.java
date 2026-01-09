package com.google.android.material.navigation;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.appcompat.view.menu.g;
import androidx.appcompat.view.menu.i;
import androidx.appcompat.view.menu.m;
import androidx.appcompat.view.menu.r;
import com.google.android.material.internal.l;
/* compiled from: NavigationBarPresenter.java */
/* loaded from: classes3.dex */
public class d implements m {

    /* renamed from: a  reason: collision with root package name */
    private g f17598a;

    /* renamed from: b  reason: collision with root package name */
    private c f17599b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f17600c = false;

    /* renamed from: d  reason: collision with root package name */
    private int f17601d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: NavigationBarPresenter.java */
    /* loaded from: classes3.dex */
    public static class a implements Parcelable {
        public static final Parcelable.Creator<a> CREATOR = new C0335a();

        /* renamed from: a  reason: collision with root package name */
        int f17602a;

        /* renamed from: b  reason: collision with root package name */
        l f17603b;

        /* compiled from: NavigationBarPresenter.java */
        /* renamed from: com.google.android.material.navigation.d$a$a  reason: collision with other inner class name */
        /* loaded from: classes3.dex */
        class C0335a implements Parcelable.Creator<a> {
            C0335a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public a createFromParcel(Parcel parcel) {
                return new a(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b */
            public a[] newArray(int i10) {
                return new a[i10];
            }
        }

        a() {
        }

        a(Parcel parcel) {
            this.f17602a = parcel.readInt();
            this.f17603b = (l) parcel.readParcelable(getClass().getClassLoader());
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeInt(this.f17602a);
            parcel.writeParcelable(this.f17603b, 0);
        }
    }

    public void a(int i10) {
        this.f17601d = i10;
    }

    public void b(c cVar) {
        this.f17599b = cVar;
    }

    @Override // androidx.appcompat.view.menu.m
    public boolean d(g gVar, i iVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.m
    public void f(Parcelable parcelable) {
        if (parcelable instanceof a) {
            a aVar = (a) parcelable;
            this.f17599b.l(aVar.f17602a);
            this.f17599b.k(ua.c.b(this.f17599b.getContext(), aVar.f17603b));
        }
    }

    @Override // androidx.appcompat.view.menu.m
    public boolean g(r rVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.m
    public int getId() {
        return this.f17601d;
    }

    @Override // androidx.appcompat.view.menu.m
    public Parcelable h() {
        a aVar = new a();
        aVar.f17602a = this.f17599b.getSelectedItemId();
        aVar.f17603b = ua.c.c(this.f17599b.getBadgeDrawables());
        return aVar;
    }

    @Override // androidx.appcompat.view.menu.m
    public void i(boolean z10) {
        if (this.f17600c) {
            return;
        }
        if (z10) {
            this.f17599b.d();
        } else {
            this.f17599b.m();
        }
    }

    @Override // androidx.appcompat.view.menu.m
    public boolean j() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.m
    public boolean k(g gVar, i iVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.m
    public void l(Context context, g gVar) {
        this.f17598a = gVar;
        this.f17599b.a(gVar);
    }

    public void m(boolean z10) {
        this.f17600c = z10;
    }

    @Override // androidx.appcompat.view.menu.m
    public void c(g gVar, boolean z10) {
    }
}
