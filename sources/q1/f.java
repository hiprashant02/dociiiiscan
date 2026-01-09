package q1;

import android.content.Context;
import android.content.Intent;
import androidx.room.RoomDatabase;
import java.io.File;
import java.io.InputStream;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import u1.j;
/* compiled from: DatabaseConfiguration.kt */
/* loaded from: classes.dex */
public class f {

    /* renamed from: a  reason: collision with root package name */
    public final Context f50774a;

    /* renamed from: b  reason: collision with root package name */
    public final String f50775b;

    /* renamed from: c  reason: collision with root package name */
    public final j.c f50776c;

    /* renamed from: d  reason: collision with root package name */
    public final RoomDatabase.d f50777d;

    /* renamed from: e  reason: collision with root package name */
    public final List<RoomDatabase.b> f50778e;

    /* renamed from: f  reason: collision with root package name */
    public final boolean f50779f;

    /* renamed from: g  reason: collision with root package name */
    public final RoomDatabase.JournalMode f50780g;

    /* renamed from: h  reason: collision with root package name */
    public final Executor f50781h;

    /* renamed from: i  reason: collision with root package name */
    public final Executor f50782i;

    /* renamed from: j  reason: collision with root package name */
    public final Intent f50783j;

    /* renamed from: k  reason: collision with root package name */
    public final boolean f50784k;

    /* renamed from: l  reason: collision with root package name */
    public final boolean f50785l;

    /* renamed from: m  reason: collision with root package name */
    private final Set<Integer> f50786m;

    /* renamed from: n  reason: collision with root package name */
    public final String f50787n;

    /* renamed from: o  reason: collision with root package name */
    public final File f50788o;

    /* renamed from: p  reason: collision with root package name */
    public final Callable<InputStream> f50789p;

    /* renamed from: q  reason: collision with root package name */
    public final List<Object> f50790q;

    /* renamed from: r  reason: collision with root package name */
    public final List<r1.a> f50791r;

    /* renamed from: s  reason: collision with root package name */
    public final boolean f50792s;

    /* JADX WARN: Multi-variable type inference failed */
    public f(Context context, String str, j.c sqliteOpenHelperFactory, RoomDatabase.d migrationContainer, List<? extends RoomDatabase.b> list, boolean z10, RoomDatabase.JournalMode journalMode, Executor queryExecutor, Executor transactionExecutor, Intent intent, boolean z11, boolean z12, Set<Integer> set, String str2, File file, Callable<InputStream> callable, RoomDatabase.e eVar, List<? extends Object> typeConverters, List<? extends r1.a> autoMigrationSpecs) {
        kotlin.jvm.internal.r.g(context, "context");
        kotlin.jvm.internal.r.g(sqliteOpenHelperFactory, "sqliteOpenHelperFactory");
        kotlin.jvm.internal.r.g(migrationContainer, "migrationContainer");
        kotlin.jvm.internal.r.g(journalMode, "journalMode");
        kotlin.jvm.internal.r.g(queryExecutor, "queryExecutor");
        kotlin.jvm.internal.r.g(transactionExecutor, "transactionExecutor");
        kotlin.jvm.internal.r.g(typeConverters, "typeConverters");
        kotlin.jvm.internal.r.g(autoMigrationSpecs, "autoMigrationSpecs");
        this.f50774a = context;
        this.f50775b = str;
        this.f50776c = sqliteOpenHelperFactory;
        this.f50777d = migrationContainer;
        this.f50778e = list;
        this.f50779f = z10;
        this.f50780g = journalMode;
        this.f50781h = queryExecutor;
        this.f50782i = transactionExecutor;
        this.f50783j = intent;
        this.f50784k = z11;
        this.f50785l = z12;
        this.f50786m = set;
        this.f50787n = str2;
        this.f50788o = file;
        this.f50789p = callable;
        this.f50790q = typeConverters;
        this.f50791r = autoMigrationSpecs;
        this.f50792s = intent != null;
    }

    public boolean a(int i10, int i11) {
        boolean z10;
        Set<Integer> set;
        if (i10 > i11) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10 && this.f50785l) {
            return false;
        }
        if (this.f50784k && ((set = this.f50786m) == null || !set.contains(Integer.valueOf(i10)))) {
            return true;
        }
        return false;
    }
}
