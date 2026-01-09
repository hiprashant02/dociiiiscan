package android.support.v4.media.session;

import android.os.Bundle;
import android.os.IBinder;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.MediaSessionCompat;
import android.support.v4.media.session.a;
import android.support.v4.media.session.e;
import java.lang.ref.WeakReference;
import java.util.List;
/* compiled from: MediaControllerCompat.java */
/* loaded from: classes.dex */
public abstract class c implements IBinder.DeathRecipient {

    /* renamed from: a  reason: collision with root package name */
    final Object f637a = e.a(new a(this));

    /* renamed from: b  reason: collision with root package name */
    android.support.v4.media.session.a f638b;

    /* compiled from: MediaControllerCompat.java */
    /* loaded from: classes.dex */
    private static class a implements e.a {

        /* renamed from: a  reason: collision with root package name */
        private final WeakReference<c> f639a;

        a(c cVar) {
            this.f639a = new WeakReference<>(cVar);
        }

        @Override // android.support.v4.media.session.e.a
        public void a(List<?> list) {
            c cVar = this.f639a.get();
            if (cVar != null) {
                cVar.e(MediaSessionCompat.QueueItem.e(list));
            }
        }

        @Override // android.support.v4.media.session.e.a
        public void b() {
            c cVar = this.f639a.get();
            if (cVar != null) {
                cVar.g();
            }
        }

        @Override // android.support.v4.media.session.e.a
        public void c(Bundle bundle) {
            c cVar = this.f639a.get();
            if (cVar != null) {
                cVar.b(bundle);
            }
        }

        @Override // android.support.v4.media.session.e.a
        public void d(CharSequence charSequence) {
            c cVar = this.f639a.get();
            if (cVar != null) {
                cVar.f(charSequence);
            }
        }

        @Override // android.support.v4.media.session.e.a
        public void e(Object obj) {
            c cVar = this.f639a.get();
            if (cVar != null) {
                cVar.c(MediaMetadataCompat.a(obj));
            }
        }

        @Override // android.support.v4.media.session.e.a
        public void f(Object obj) {
            c cVar = this.f639a.get();
            if (cVar != null && cVar.f638b == null) {
                cVar.d(PlaybackStateCompat.a(obj));
            }
        }

        @Override // android.support.v4.media.session.e.a
        public void g(String str, Bundle bundle) {
            c cVar = this.f639a.get();
            if (cVar != null) {
                android.support.v4.media.session.a aVar = cVar.f638b;
                cVar.h(str, bundle);
            }
        }

        @Override // android.support.v4.media.session.e.a
        public void h(int i10, int i11, int i12, int i13, int i14) {
            c cVar = this.f639a.get();
            if (cVar != null) {
                cVar.a(new d(i10, i11, i12, i13, i14));
            }
        }
    }

    @Override // android.os.IBinder.DeathRecipient
    public void binderDied() {
        i(8, null, null);
    }

    public void g() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: MediaControllerCompat.java */
    /* loaded from: classes.dex */
    public static class b extends a.AbstractBinderC0011a {

        /* renamed from: a  reason: collision with root package name */
        private final WeakReference<c> f640a;

        /* JADX INFO: Access modifiers changed from: package-private */
        public b(c cVar) {
            this.f640a = new WeakReference<>(cVar);
        }

        @Override // android.support.v4.media.session.a
        public void K(int i10) {
            c cVar = this.f640a.get();
            if (cVar != null) {
                cVar.i(9, Integer.valueOf(i10), null);
            }
        }

        @Override // android.support.v4.media.session.a
        public void S(PlaybackStateCompat playbackStateCompat) {
            c cVar = this.f640a.get();
            if (cVar != null) {
                cVar.i(2, playbackStateCompat, null);
            }
        }

        @Override // android.support.v4.media.session.a
        public void j() {
            c cVar = this.f640a.get();
            if (cVar != null) {
                cVar.i(13, null, null);
            }
        }

        @Override // android.support.v4.media.session.a
        public void onEvent(String str, Bundle bundle) {
            c cVar = this.f640a.get();
            if (cVar != null) {
                cVar.i(1, str, bundle);
            }
        }

        @Override // android.support.v4.media.session.a
        public void s(int i10) {
            c cVar = this.f640a.get();
            if (cVar != null) {
                cVar.i(12, Integer.valueOf(i10), null);
            }
        }

        @Override // android.support.v4.media.session.a
        public void z(boolean z10) {
            c cVar = this.f640a.get();
            if (cVar != null) {
                cVar.i(11, Boolean.valueOf(z10), null);
            }
        }

        @Override // android.support.v4.media.session.a
        public void F(boolean z10) {
        }
    }

    public void a(d dVar) {
    }

    public void b(Bundle bundle) {
    }

    public void c(MediaMetadataCompat mediaMetadataCompat) {
    }

    public void d(PlaybackStateCompat playbackStateCompat) {
    }

    public void e(List<MediaSessionCompat.QueueItem> list) {
    }

    public void f(CharSequence charSequence) {
    }

    public void h(String str, Bundle bundle) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void i(int i10, Object obj, Bundle bundle) {
    }
}
