package com.google.ads.mediation.inmobi;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.AsyncTask;
import java.net.URL;
import java.util.HashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
/* compiled from: ImageDownloaderAsyncTask.java */
/* loaded from: classes2.dex */
class b extends AsyncTask<Object, Void, HashMap<String, Drawable>> {

    /* renamed from: b  reason: collision with root package name */
    private final InterfaceC0317b f16353b;

    /* renamed from: c  reason: collision with root package name */
    final m f16354c = new m();

    /* renamed from: a  reason: collision with root package name */
    private final long f16352a = 10;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ImageDownloaderAsyncTask.java */
    /* loaded from: classes2.dex */
    public class a implements Callable<Drawable> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ URL f16355a;

        a(URL url) {
            this.f16355a = url;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public Drawable call() {
            Bitmap decodeStream = BitmapFactory.decodeStream(this.f16355a.openStream());
            decodeStream.setDensity(160);
            return new BitmapDrawable(Resources.getSystem(), decodeStream);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ImageDownloaderAsyncTask.java */
    /* renamed from: com.google.ads.mediation.inmobi.b$b  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public interface InterfaceC0317b {
        void a(HashMap<String, Drawable> hashMap);

        void b();
    }

    public b(InterfaceC0317b interfaceC0317b) {
        this.f16353b = interfaceC0317b;
    }

    private Future<Drawable> b(URL url, ExecutorService executorService) {
        return executorService.submit(new a(url));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* renamed from: a */
    public HashMap<String, Drawable> doInBackground(Object... objArr) {
        Drawable drawable;
        HashMap hashMap = (HashMap) objArr[0];
        ExecutorService newCachedThreadPool = Executors.newCachedThreadPool();
        try {
            if (this.f16354c.b(String.valueOf(hashMap.get("icon_key"))) != null) {
                drawable = this.f16354c.b(String.valueOf(hashMap.get("icon_key")));
            } else {
                Drawable drawable2 = b((URL) hashMap.get("icon_key"), newCachedThreadPool).get(this.f16352a, TimeUnit.SECONDS);
                this.f16354c.d(String.valueOf(hashMap.get("icon_key")), drawable2);
                drawable = drawable2;
            }
            HashMap<String, Drawable> hashMap2 = new HashMap<>();
            hashMap2.put("icon_key", drawable);
            return hashMap2;
        } catch (InterruptedException | ExecutionException | TimeoutException e10) {
            e10.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* renamed from: c */
    public void onPostExecute(HashMap<String, Drawable> hashMap) {
        super.onPostExecute(hashMap);
        if (hashMap != null) {
            this.f16353b.a(hashMap);
        } else {
            this.f16353b.b();
        }
    }
}
