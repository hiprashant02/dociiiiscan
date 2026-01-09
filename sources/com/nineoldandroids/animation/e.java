package com.nineoldandroids.animation;

import android.view.animation.Interpolator;
/* compiled from: Keyframe.java */
/* loaded from: classes2.dex */
public abstract class e implements Cloneable {

    /* renamed from: a  reason: collision with root package name */
    float f40326a;

    /* renamed from: b  reason: collision with root package name */
    Class f40327b;

    /* renamed from: c  reason: collision with root package name */
    private Interpolator f40328c = null;

    /* renamed from: d  reason: collision with root package name */
    boolean f40329d = false;

    public static e g(float f10) {
        return new a(f10);
    }

    public static e h(float f10, float f11) {
        return new a(f10, f11);
    }

    @Override // 
    /* renamed from: a */
    public abstract e clone();

    public float b() {
        return this.f40326a;
    }

    public Interpolator c() {
        return this.f40328c;
    }

    public abstract Object d();

    public boolean e() {
        return this.f40329d;
    }

    public void i(Interpolator interpolator) {
        this.f40328c = interpolator;
    }

    public abstract void j(Object obj);

    /* compiled from: Keyframe.java */
    /* loaded from: classes2.dex */
    static class a extends e {

        /* renamed from: e  reason: collision with root package name */
        float f40330e;

        a(float f10, float f11) {
            this.f40326a = f10;
            this.f40330e = f11;
            this.f40327b = Float.TYPE;
            this.f40329d = true;
        }

        @Override // com.nineoldandroids.animation.e
        public Object d() {
            return Float.valueOf(this.f40330e);
        }

        @Override // com.nineoldandroids.animation.e
        public void j(Object obj) {
            if (obj != null && obj.getClass() == Float.class) {
                this.f40330e = ((Float) obj).floatValue();
                this.f40329d = true;
            }
        }

        @Override // com.nineoldandroids.animation.e
        /* renamed from: k */
        public a clone() {
            a aVar = new a(b(), this.f40330e);
            aVar.i(c());
            return aVar;
        }

        public float l() {
            return this.f40330e;
        }

        a(float f10) {
            this.f40326a = f10;
            this.f40327b = Float.TYPE;
        }
    }
}
