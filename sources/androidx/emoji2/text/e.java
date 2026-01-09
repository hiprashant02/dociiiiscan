package androidx.emoji2.text;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.view.KeyEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
/* compiled from: EmojiCompat.java */
/* loaded from: classes.dex */
public class e {

    /* renamed from: n  reason: collision with root package name */
    private static final Object f5157n = new Object();

    /* renamed from: o  reason: collision with root package name */
    private static final Object f5158o = new Object();

    /* renamed from: p  reason: collision with root package name */
    private static volatile e f5159p;

    /* renamed from: b  reason: collision with root package name */
    private final Set<AbstractC0069e> f5161b;

    /* renamed from: e  reason: collision with root package name */
    private final b f5164e;

    /* renamed from: f  reason: collision with root package name */
    final g f5165f;

    /* renamed from: g  reason: collision with root package name */
    final boolean f5166g;

    /* renamed from: h  reason: collision with root package name */
    final boolean f5167h;

    /* renamed from: i  reason: collision with root package name */
    final int[] f5168i;

    /* renamed from: j  reason: collision with root package name */
    private final boolean f5169j;

    /* renamed from: k  reason: collision with root package name */
    private final int f5170k;

    /* renamed from: l  reason: collision with root package name */
    private final int f5171l;

    /* renamed from: m  reason: collision with root package name */
    private final d f5172m;

    /* renamed from: a  reason: collision with root package name */
    private final ReadWriteLock f5160a = new ReentrantReadWriteLock();

    /* renamed from: c  reason: collision with root package name */
    private volatile int f5162c = 3;

    /* renamed from: d  reason: collision with root package name */
    private final Handler f5163d = new Handler(Looper.getMainLooper());

    /* compiled from: EmojiCompat.java */
    /* loaded from: classes.dex */
    private static final class a extends b {

        /* renamed from: b  reason: collision with root package name */
        private volatile androidx.emoji2.text.h f5173b;

        /* renamed from: c  reason: collision with root package name */
        private volatile m f5174c;

        /* compiled from: EmojiCompat.java */
        /* renamed from: androidx.emoji2.text.e$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class C0068a extends h {
            C0068a() {
            }

            @Override // androidx.emoji2.text.e.h
            public void a(Throwable th2) {
                a.this.f5176a.m(th2);
            }

            @Override // androidx.emoji2.text.e.h
            public void b(m mVar) {
                a.this.d(mVar);
            }
        }

        a(e eVar) {
            super(eVar);
        }

        @Override // androidx.emoji2.text.e.b
        void a() {
            try {
                this.f5176a.f5165f.a(new C0068a());
            } catch (Throwable th2) {
                this.f5176a.m(th2);
            }
        }

        @Override // androidx.emoji2.text.e.b
        CharSequence b(CharSequence charSequence, int i10, int i11, int i12, boolean z10) {
            return this.f5173b.h(charSequence, i10, i11, i12, z10);
        }

        @Override // androidx.emoji2.text.e.b
        void c(EditorInfo editorInfo) {
            editorInfo.extras.putInt("android.support.text.emoji.emojiCompat_metadataVersion", this.f5174c.e());
            editorInfo.extras.putBoolean("android.support.text.emoji.emojiCompat_replaceAll", this.f5176a.f5166g);
        }

        void d(m mVar) {
            if (mVar == null) {
                this.f5176a.m(new IllegalArgumentException("metadataRepo cannot be null"));
                return;
            }
            this.f5174c = mVar;
            m mVar2 = this.f5174c;
            i iVar = new i();
            d dVar = this.f5176a.f5172m;
            e eVar = this.f5176a;
            this.f5173b = new androidx.emoji2.text.h(mVar2, iVar, dVar, eVar.f5167h, eVar.f5168i);
            this.f5176a.n();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: EmojiCompat.java */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        final e f5176a;

        b(e eVar) {
            this.f5176a = eVar;
        }

        void a() {
            throw null;
        }

        CharSequence b(CharSequence charSequence, int i10, int i11, int i12, boolean z10) {
            throw null;
        }

        void c(EditorInfo editorInfo) {
            throw null;
        }
    }

    /* compiled from: EmojiCompat.java */
    /* loaded from: classes.dex */
    public static abstract class c {

        /* renamed from: a  reason: collision with root package name */
        final g f5177a;

        /* renamed from: b  reason: collision with root package name */
        boolean f5178b;

        /* renamed from: c  reason: collision with root package name */
        boolean f5179c;

        /* renamed from: d  reason: collision with root package name */
        int[] f5180d;

        /* renamed from: e  reason: collision with root package name */
        Set<AbstractC0069e> f5181e;

        /* renamed from: f  reason: collision with root package name */
        boolean f5182f;

        /* renamed from: g  reason: collision with root package name */
        int f5183g = -16711936;

        /* renamed from: h  reason: collision with root package name */
        int f5184h = 0;

        /* renamed from: i  reason: collision with root package name */
        d f5185i = new androidx.emoji2.text.d();

        /* JADX INFO: Access modifiers changed from: protected */
        public c(g gVar) {
            androidx.core.util.i.h(gVar, "metadataLoader cannot be null.");
            this.f5177a = gVar;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public final g a() {
            return this.f5177a;
        }

        public c b(int i10) {
            this.f5184h = i10;
            return this;
        }
    }

    /* compiled from: EmojiCompat.java */
    /* loaded from: classes.dex */
    public interface d {
        boolean a(CharSequence charSequence, int i10, int i11, int i12);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: EmojiCompat.java */
    /* loaded from: classes.dex */
    public static class f implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        private final List<AbstractC0069e> f5186a;

        /* renamed from: b  reason: collision with root package name */
        private final Throwable f5187b;

        /* renamed from: c  reason: collision with root package name */
        private final int f5188c;

        f(AbstractC0069e abstractC0069e, int i10) {
            this(Arrays.asList((AbstractC0069e) androidx.core.util.i.h(abstractC0069e, "initCallback cannot be null")), i10, null);
        }

        @Override // java.lang.Runnable
        public void run() {
            int size = this.f5186a.size();
            int i10 = 0;
            if (this.f5188c != 1) {
                while (i10 < size) {
                    this.f5186a.get(i10).a(this.f5187b);
                    i10++;
                }
                return;
            }
            while (i10 < size) {
                this.f5186a.get(i10).b();
                i10++;
            }
        }

        f(Collection<AbstractC0069e> collection, int i10) {
            this(collection, i10, null);
        }

        f(Collection<AbstractC0069e> collection, int i10, Throwable th2) {
            androidx.core.util.i.h(collection, "initCallbacks cannot be null");
            this.f5186a = new ArrayList(collection);
            this.f5188c = i10;
            this.f5187b = th2;
        }
    }

    /* compiled from: EmojiCompat.java */
    /* loaded from: classes.dex */
    public interface g {
        void a(h hVar);
    }

    /* compiled from: EmojiCompat.java */
    /* loaded from: classes.dex */
    public static abstract class h {
        public abstract void a(Throwable th2);

        public abstract void b(m mVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: EmojiCompat.java */
    /* loaded from: classes.dex */
    public static class i {
        i() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public androidx.emoji2.text.i a(androidx.emoji2.text.g gVar) {
            return new o(gVar);
        }
    }

    private e(c cVar) {
        this.f5166g = cVar.f5178b;
        this.f5167h = cVar.f5179c;
        this.f5168i = cVar.f5180d;
        this.f5169j = cVar.f5182f;
        this.f5170k = cVar.f5183g;
        this.f5165f = cVar.f5177a;
        this.f5171l = cVar.f5184h;
        this.f5172m = cVar.f5185i;
        androidx.collection.b bVar = new androidx.collection.b();
        this.f5161b = bVar;
        Set<AbstractC0069e> set = cVar.f5181e;
        if (set != null && !set.isEmpty()) {
            bVar.addAll(cVar.f5181e);
        }
        this.f5164e = new a(this);
        l();
    }

    public static e b() {
        e eVar;
        boolean z10;
        synchronized (f5157n) {
            eVar = f5159p;
            if (eVar != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            androidx.core.util.i.j(z10, "EmojiCompat is not initialized.\n\nYou must initialize EmojiCompat prior to referencing the EmojiCompat instance.\n\nThe most likely cause of this error is disabling the EmojiCompatInitializer\neither explicitly in AndroidManifest.xml, or by including\nandroidx.emoji2:emoji2-bundled.\n\nAutomatic initialization is typically performed by EmojiCompatInitializer. If\nyou are not expecting to initialize EmojiCompat manually in your application,\nplease check to ensure it has not been removed from your APK's manifest. You can\ndo this in Android Studio using Build > Analyze APK.\n\nIn the APK Analyzer, ensure that the startup entry for\nEmojiCompatInitializer and InitializationProvider is present in\n AndroidManifest.xml. If it is missing or contains tools:node=\"remove\", and you\nintend to use automatic configuration, verify:\n\n  1. Your application does not include emoji2-bundled\n  2. All modules do not contain an exclusion manifest rule for\n     EmojiCompatInitializer or InitializationProvider. For more information\n     about manifest exclusions see the documentation for the androidx startup\n     library.\n\nIf you intend to use emoji2-bundled, please call EmojiCompat.init. You can\nlearn more in the documentation for BundledEmojiCompatConfig.\n\nIf you intended to perform manual configuration, it is recommended that you call\nEmojiCompat.init immediately on application startup.\n\nIf you still cannot resolve this issue, please open a bug with your specific\nconfiguration to help improve error message.");
        }
        return eVar;
    }

    public static boolean e(InputConnection inputConnection, Editable editable, int i10, int i11, boolean z10) {
        return androidx.emoji2.text.h.c(inputConnection, editable, i10, i11, z10);
    }

    public static boolean f(Editable editable, int i10, KeyEvent keyEvent) {
        return androidx.emoji2.text.h.d(editable, i10, keyEvent);
    }

    public static e g(c cVar) {
        e eVar = f5159p;
        if (eVar == null) {
            synchronized (f5157n) {
                eVar = f5159p;
                if (eVar == null) {
                    eVar = new e(cVar);
                    f5159p = eVar;
                }
            }
        }
        return eVar;
    }

    public static boolean h() {
        if (f5159p != null) {
            return true;
        }
        return false;
    }

    private boolean j() {
        if (d() == 1) {
            return true;
        }
        return false;
    }

    private void l() {
        this.f5160a.writeLock().lock();
        try {
            if (this.f5171l == 0) {
                this.f5162c = 0;
            }
            this.f5160a.writeLock().unlock();
            if (d() == 0) {
                this.f5164e.a();
            }
        } catch (Throwable th2) {
            this.f5160a.writeLock().unlock();
            throw th2;
        }
    }

    public int c() {
        return this.f5170k;
    }

    public int d() {
        this.f5160a.readLock().lock();
        try {
            return this.f5162c;
        } finally {
            this.f5160a.readLock().unlock();
        }
    }

    public boolean i() {
        return this.f5169j;
    }

    public void k() {
        boolean z10 = true;
        if (this.f5171l != 1) {
            z10 = false;
        }
        androidx.core.util.i.j(z10, "Set metadataLoadStrategy to LOAD_STRATEGY_MANUAL to execute manual loading");
        if (j()) {
            return;
        }
        this.f5160a.writeLock().lock();
        try {
            if (this.f5162c == 0) {
                return;
            }
            this.f5162c = 0;
            this.f5160a.writeLock().unlock();
            this.f5164e.a();
        } finally {
            this.f5160a.writeLock().unlock();
        }
    }

    void m(Throwable th2) {
        ArrayList arrayList = new ArrayList();
        this.f5160a.writeLock().lock();
        try {
            this.f5162c = 2;
            arrayList.addAll(this.f5161b);
            this.f5161b.clear();
            this.f5160a.writeLock().unlock();
            this.f5163d.post(new f(arrayList, this.f5162c, th2));
        } catch (Throwable th3) {
            this.f5160a.writeLock().unlock();
            throw th3;
        }
    }

    void n() {
        ArrayList arrayList = new ArrayList();
        this.f5160a.writeLock().lock();
        try {
            this.f5162c = 1;
            arrayList.addAll(this.f5161b);
            this.f5161b.clear();
            this.f5160a.writeLock().unlock();
            this.f5163d.post(new f(arrayList, this.f5162c));
        } catch (Throwable th2) {
            this.f5160a.writeLock().unlock();
            throw th2;
        }
    }

    public CharSequence o(CharSequence charSequence) {
        int length;
        if (charSequence == null) {
            length = 0;
        } else {
            length = charSequence.length();
        }
        return p(charSequence, 0, length);
    }

    public CharSequence p(CharSequence charSequence, int i10, int i11) {
        return q(charSequence, i10, i11, Integer.MAX_VALUE);
    }

    public CharSequence q(CharSequence charSequence, int i10, int i11, int i12) {
        return r(charSequence, i10, i11, i12, 0);
    }

    public CharSequence r(CharSequence charSequence, int i10, int i11, int i12, int i13) {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        androidx.core.util.i.j(j(), "Not initialized yet");
        androidx.core.util.i.e(i10, "start cannot be negative");
        androidx.core.util.i.e(i11, "end cannot be negative");
        androidx.core.util.i.e(i12, "maxEmojiCount cannot be negative");
        boolean z14 = false;
        if (i10 <= i11) {
            z10 = true;
        } else {
            z10 = false;
        }
        androidx.core.util.i.b(z10, "start should be <= than end");
        if (charSequence == null) {
            return null;
        }
        if (i10 <= charSequence.length()) {
            z11 = true;
        } else {
            z11 = false;
        }
        androidx.core.util.i.b(z11, "start should be < than charSequence length");
        if (i11 <= charSequence.length()) {
            z12 = true;
        } else {
            z12 = false;
        }
        androidx.core.util.i.b(z12, "end should be < than charSequence length");
        if (charSequence.length() != 0 && i10 != i11) {
            if (i13 != 1) {
                if (i13 != 2) {
                    z14 = this.f5166g;
                }
                z13 = z14;
            } else {
                z13 = true;
            }
            return this.f5164e.b(charSequence, i10, i11, i12, z13);
        }
        return charSequence;
    }

    public void s(AbstractC0069e abstractC0069e) {
        androidx.core.util.i.h(abstractC0069e, "initCallback cannot be null");
        this.f5160a.writeLock().lock();
        try {
            if (this.f5162c != 1 && this.f5162c != 2) {
                this.f5161b.add(abstractC0069e);
            }
            this.f5163d.post(new f(abstractC0069e, this.f5162c));
        } finally {
            this.f5160a.writeLock().unlock();
        }
    }

    public void t(AbstractC0069e abstractC0069e) {
        androidx.core.util.i.h(abstractC0069e, "initCallback cannot be null");
        this.f5160a.writeLock().lock();
        try {
            this.f5161b.remove(abstractC0069e);
        } finally {
            this.f5160a.writeLock().unlock();
        }
    }

    public void u(EditorInfo editorInfo) {
        if (j() && editorInfo != null) {
            if (editorInfo.extras == null) {
                editorInfo.extras = new Bundle();
            }
            this.f5164e.c(editorInfo);
        }
    }

    /* compiled from: EmojiCompat.java */
    /* renamed from: androidx.emoji2.text.e$e  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0069e {
        public void b() {
        }

        public void a(Throwable th2) {
        }
    }
}
