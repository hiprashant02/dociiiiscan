package androidx.work.impl.background.systemalarm;

import android.content.Context;
import android.content.Intent;
import androidx.work.impl.background.systemalarm.g;
import androidx.work.n;
import i2.u;
import i2.x;
import java.util.ArrayList;
import java.util.List;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ConstraintsCommandHandler.java */
/* loaded from: classes.dex */
public class c {

    /* renamed from: f  reason: collision with root package name */
    private static final String f7062f = n.i("ConstraintsCmdHandler");

    /* renamed from: a  reason: collision with root package name */
    private final Context f7063a;

    /* renamed from: b  reason: collision with root package name */
    private final androidx.work.a f7064b;

    /* renamed from: c  reason: collision with root package name */
    private final int f7065c;

    /* renamed from: d  reason: collision with root package name */
    private final g f7066d;

    /* renamed from: e  reason: collision with root package name */
    private final f2.e f7067e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(Context context, androidx.work.a aVar, int i10, g gVar) {
        this.f7063a = context;
        this.f7064b = aVar;
        this.f7065c = i10;
        this.f7066d = gVar;
        this.f7067e = new f2.e(gVar.g().t());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a() {
        List<u> d10 = this.f7066d.g().u().J().d();
        ConstraintProxy.a(this.f7063a, d10);
        ArrayList<u> arrayList = new ArrayList(d10.size());
        long currentTimeMillis = this.f7064b.currentTimeMillis();
        for (u uVar : d10) {
            if (currentTimeMillis >= uVar.c() && (!uVar.k() || this.f7067e.a(uVar))) {
                arrayList.add(uVar);
            }
        }
        for (u uVar2 : arrayList) {
            String str = uVar2.f44791a;
            Intent b10 = b.b(this.f7063a, x.a(uVar2));
            n e10 = n.e();
            String str2 = f7062f;
            e10.a(str2, "Creating a delay_met command for workSpec with id (" + str + ")");
            this.f7066d.f().a().execute(new g.b(this.f7066d, b10, this.f7065c));
        }
    }
}
