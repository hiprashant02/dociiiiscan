package zendesk.commonui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.ProgressBar;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
/* loaded from: classes5.dex */
public class AlmostRealProgressBar extends ProgressBar {

    /* renamed from: g  reason: collision with root package name */
    public static final List<e> f56657g = Arrays.asList(new e(60, 4000), new e(90, 15000));

    /* renamed from: a  reason: collision with root package name */
    private d f56658a;

    /* renamed from: b  reason: collision with root package name */
    private d f56659b;

    /* renamed from: c  reason: collision with root package name */
    private List<e> f56660c;

    /* renamed from: d  reason: collision with root package name */
    private Handler f56661d;

    /* renamed from: e  reason: collision with root package name */
    private Runnable f56662e;

    /* renamed from: f  reason: collision with root package name */
    private Runnable f56663f;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes5.dex */
    public class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ List f56664a;

        a(List list) {
            this.f56664a = list;
        }

        @Override // java.lang.Runnable
        public void run() {
            AlmostRealProgressBar.this.f56663f = null;
            List c10 = bj.a.c(this.f56664a);
            Collections.sort(c10);
            AlmostRealProgressBar.this.f56660c = c10;
            AlmostRealProgressBar almostRealProgressBar = AlmostRealProgressBar.this;
            almostRealProgressBar.j(almostRealProgressBar.f56660c, 0);
        }
    }

    /* loaded from: classes5.dex */
    class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ long f56666a;

        b(long j10) {
            this.f56666a = j10;
        }

        @Override // java.lang.Runnable
        public void run() {
            AlmostRealProgressBar.this.f56662e = null;
            AlmostRealProgressBar.this.i(this.f56666a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes5.dex */
    public static class c extends View.BaseSavedState {
        public static final Parcelable.Creator<c> CREATOR = new a();

        /* renamed from: a  reason: collision with root package name */
        private final int f56668a;

        /* renamed from: b  reason: collision with root package name */
        private final List<e> f56669b;

        /* loaded from: classes5.dex */
        class a implements Parcelable.Creator<c> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public c createFromParcel(Parcel parcel) {
                return new c(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b */
            public c[] newArray(int i10) {
                return new c[i10];
            }
        }

        /* synthetic */ c(Parcel parcel, a aVar) {
            this(parcel);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f56668a);
            parcel.writeTypedList(this.f56669b);
        }

        public c(Parcelable parcelable, int i10, List<e> list) {
            super(parcelable);
            this.f56668a = i10;
            this.f56669b = list;
        }

        private c(Parcel parcel) {
            super(parcel);
            this.f56668a = parcel.readInt();
            ArrayList arrayList = new ArrayList();
            this.f56669b = arrayList;
            parcel.readTypedList(arrayList, e.CREATOR);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes5.dex */
    public static class d extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final Animator f56670a;

        /* renamed from: b  reason: collision with root package name */
        private boolean f56671b = false;

        /* renamed from: c  reason: collision with root package name */
        private boolean f56672c = false;

        d(Animator animator) {
            this.f56670a = animator;
            animator.addListener(this);
        }

        Animator a() {
            return this.f56670a;
        }

        boolean b() {
            return this.f56672c;
        }

        boolean c() {
            return this.f56671b;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f56671b = false;
            this.f56672c = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f56671b = false;
            this.f56672c = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            this.f56671b = true;
            this.f56672c = false;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.f56671b = true;
            this.f56672c = false;
        }
    }

    public AlmostRealProgressBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f56661d = new Handler(Looper.getMainLooper());
    }

    private e g(int i10, int i11, e eVar) {
        float f10 = i10 - i11;
        return new e(eVar.f56673a, ((float) eVar.f56674b) * (1.0f - (f10 / (eVar.f56673a - i11))));
    }

    private d h(long j10) {
        Animator k10 = k(getProgress(), 100, j10);
        Animator l10 = l(1.0f, 0.0f, 100L);
        Animator k11 = k(100, 0, 0L);
        Animator l11 = l(0.0f, 1.0f, 0L);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(k10).before(l10);
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.play(k11).before(l11);
        AnimatorSet animatorSet3 = new AnimatorSet();
        animatorSet3.setDuration(j10);
        animatorSet3.play(animatorSet).before(animatorSet2);
        return new d(animatorSet3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i(long j10) {
        d dVar = this.f56658a;
        if (dVar != null) {
            dVar.a().cancel();
            this.f56658a = null;
            d h10 = h(j10);
            this.f56659b = h10;
            h10.a().start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(List<e> list, int i10) {
        long j10;
        if (this.f56658a == null) {
            d dVar = this.f56659b;
            if (dVar != null && dVar.c() && !this.f56659b.b()) {
                j10 = this.f56659b.a().getDuration();
            } else {
                j10 = 0;
            }
            this.f56659b = null;
            d o10 = o(list, i10, j10);
            this.f56658a = o10;
            o10.a().start();
        }
    }

    private Animator k(int i10, int i11, long j10) {
        ObjectAnimator ofInt = ObjectAnimator.ofInt(this, "progress", i10, i11);
        ofInt.setInterpolator(new DecelerateInterpolator());
        ofInt.setDuration(j10);
        return ofInt;
    }

    private Animator l(float f10, float f11, long j10) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, "alpha", f10, f11);
        ofFloat.setDuration(j10);
        return ofFloat;
    }

    private void m(c cVar) {
        if (cVar.f56668a > 0) {
            ArrayList arrayList = new ArrayList(cVar.f56669b);
            ArrayList arrayList2 = new ArrayList();
            int i10 = 0;
            for (e eVar : cVar.f56669b) {
                if (cVar.f56668a >= eVar.f56673a) {
                    i10 = eVar.f56673a;
                } else {
                    arrayList2.add(eVar);
                }
            }
            if (bj.a.i(arrayList2)) {
                arrayList2.add(0, g(cVar.f56668a, i10, arrayList2.remove(0)));
            }
            j(arrayList2, cVar.f56668a);
            this.f56660c = arrayList;
            return;
        }
        setProgress(0);
    }

    private d o(List<e> list, int i10, long j10) {
        ArrayList arrayList = new ArrayList(list.size());
        for (e eVar : list) {
            Animator k10 = k(i10, eVar.f56673a, eVar.f56674b);
            int i11 = eVar.f56673a;
            arrayList.add(k10);
            i10 = i11;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playSequentially(arrayList);
        animatorSet.setStartDelay(j10);
        return new d(animatorSet);
    }

    public void n(List<e> list) {
        Runnable runnable = this.f56662e;
        if (runnable != null) {
            this.f56661d.removeCallbacks(runnable);
            this.f56662e = null;
        } else if (this.f56663f == null) {
            a aVar = new a(list);
            this.f56663f = aVar;
            this.f56661d.postDelayed(aVar, 100L);
        }
    }

    @Override // android.widget.ProgressBar, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof c) {
            c cVar = (c) parcelable;
            m(cVar);
            parcelable = cVar.getSuperState();
        }
        super.onRestoreInstanceState(parcelable);
    }

    @Override // android.widget.ProgressBar, android.view.View
    public Parcelable onSaveInstanceState() {
        if (this.f56658a != null && this.f56662e == null) {
            return new c(super.onSaveInstanceState(), getProgress(), this.f56660c);
        }
        setProgress(0);
        return super.onSaveInstanceState();
    }

    public void p(long j10) {
        Runnable runnable = this.f56663f;
        if (runnable != null) {
            this.f56661d.removeCallbacks(runnable);
            this.f56663f = null;
        } else if (this.f56662e == null) {
            b bVar = new b(j10);
            this.f56662e = bVar;
            this.f56661d.postDelayed(bVar, 200L);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes5.dex */
    public static class e implements Parcelable, Comparable<e> {
        public static final Parcelable.Creator<e> CREATOR = new a();

        /* renamed from: a  reason: collision with root package name */
        private final int f56673a;

        /* renamed from: b  reason: collision with root package name */
        private final long f56674b;

        /* loaded from: classes5.dex */
        class a implements Parcelable.Creator<e> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public e createFromParcel(Parcel parcel) {
                return new e(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b */
            public e[] newArray(int i10) {
                return new e[i10];
            }
        }

        e(int i10, long j10) {
            this.f56673a = i10;
            this.f56674b = j10;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // java.lang.Comparable
        /* renamed from: f */
        public int compareTo(e eVar) {
            return this.f56673a - eVar.f56673a;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeInt(this.f56673a);
            parcel.writeLong(this.f56674b);
        }

        e(Parcel parcel) {
            this.f56673a = parcel.readInt();
            this.f56674b = parcel.readLong();
        }
    }
}
