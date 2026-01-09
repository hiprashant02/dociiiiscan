package com.nineoldandroids.animation;

import android.view.animation.Interpolator;
import java.util.ArrayList;
/* compiled from: Animator.java */
/* loaded from: classes2.dex */
public abstract class a implements Cloneable {
    ArrayList<InterfaceC0452a> mListeners = null;

    /* compiled from: Animator.java */
    /* renamed from: com.nineoldandroids.animation.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public interface InterfaceC0452a {
        void a(a aVar);

        void b(a aVar);

        void c(a aVar);

        void d(a aVar);
    }

    public void addListener(InterfaceC0452a interfaceC0452a) {
        if (this.mListeners == null) {
            this.mListeners = new ArrayList<>();
        }
        this.mListeners.add(interfaceC0452a);
    }

    public abstract long getDuration();

    public ArrayList<InterfaceC0452a> getListeners() {
        return this.mListeners;
    }

    public abstract long getStartDelay();

    public abstract boolean isRunning();

    public boolean isStarted() {
        return isRunning();
    }

    public void removeAllListeners() {
        ArrayList<InterfaceC0452a> arrayList = this.mListeners;
        if (arrayList != null) {
            arrayList.clear();
            this.mListeners = null;
        }
    }

    public void removeListener(InterfaceC0452a interfaceC0452a) {
        ArrayList<InterfaceC0452a> arrayList = this.mListeners;
        if (arrayList == null) {
            return;
        }
        arrayList.remove(interfaceC0452a);
        if (this.mListeners.size() == 0) {
            this.mListeners = null;
        }
    }

    public abstract a setDuration(long j10);

    public abstract void setInterpolator(Interpolator interpolator);

    public abstract void setStartDelay(long j10);

    @Override // 
    /* renamed from: clone */
    public a mo10clone() {
        try {
            a aVar = (a) super.clone();
            ArrayList<InterfaceC0452a> arrayList = this.mListeners;
            if (arrayList != null) {
                aVar.mListeners = new ArrayList<>();
                int size = arrayList.size();
                for (int i10 = 0; i10 < size; i10++) {
                    aVar.mListeners.add(arrayList.get(i10));
                }
            }
            return aVar;
        } catch (CloneNotSupportedException unused) {
            throw new AssertionError();
        }
    }

    public void cancel() {
    }

    public void end() {
    }

    public void setupEndValues() {
    }

    public void setupStartValues() {
    }

    public void start() {
    }

    public void setTarget(Object obj) {
    }
}
