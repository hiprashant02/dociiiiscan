package z1;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.transition.R$id;
/* compiled from: Scene.java */
/* loaded from: classes.dex */
public class j {

    /* renamed from: a  reason: collision with root package name */
    private Context f55551a;

    /* renamed from: b  reason: collision with root package name */
    private int f55552b = -1;

    /* renamed from: c  reason: collision with root package name */
    private ViewGroup f55553c;

    /* renamed from: d  reason: collision with root package name */
    private View f55554d;

    /* renamed from: e  reason: collision with root package name */
    private Runnable f55555e;

    /* renamed from: f  reason: collision with root package name */
    private Runnable f55556f;

    public j(ViewGroup viewGroup, View view) {
        this.f55553c = viewGroup;
        this.f55554d = view;
    }

    public static j c(ViewGroup viewGroup) {
        return (j) viewGroup.getTag(R$id.transition_current_scene);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void f(ViewGroup viewGroup, j jVar) {
        viewGroup.setTag(R$id.transition_current_scene, jVar);
    }

    public void a() {
        if (this.f55552b > 0 || this.f55554d != null) {
            d().removeAllViews();
            if (this.f55552b > 0) {
                LayoutInflater.from(this.f55551a).inflate(this.f55552b, this.f55553c);
            } else {
                this.f55553c.addView(this.f55554d);
            }
        }
        Runnable runnable = this.f55555e;
        if (runnable != null) {
            runnable.run();
        }
        f(this.f55553c, this);
    }

    public void b() {
        Runnable runnable;
        if (c(this.f55553c) == this && (runnable = this.f55556f) != null) {
            runnable.run();
        }
    }

    public ViewGroup d() {
        return this.f55553c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean e() {
        if (this.f55552b > 0) {
            return true;
        }
        return false;
    }
}
