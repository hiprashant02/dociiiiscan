package com.bytedance.sdk.openadsdk.core.jOT;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ImageDecoder;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.widget.ImageView;
import com.bytedance.adsdk.ugeno.Ry;
import com.bytedance.sdk.component.QlQ.BOt;
import com.bytedance.sdk.component.QlQ.jOT;
import com.bytedance.sdk.component.QlQ.pjf;
import com.bytedance.sdk.component.jC.jC;
import com.bytedance.sdk.component.utils.AC;
import com.bytedance.sdk.component.utils.KN;
import com.bytedance.sdk.openadsdk.QM.LbE;
import com.bytedance.sdk.openadsdk.core.FtF;
import com.bytedance.sdk.openadsdk.core.widget.QlQ;
import com.bytedance.sdk.openadsdk.utils.kj;
import com.bytedance.sdk.openadsdk.utils.qi;
import com.microsoft.identity.common.adal.internal.AuthenticationConstants;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.Map;
import k3.b;
import k3.c;
/* loaded from: classes.dex */
public class Ry implements com.bytedance.adsdk.ugeno.Ry {

    /* renamed from: com.bytedance.sdk.openadsdk.core.jOT.Ry$Ry  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface InterfaceC0241Ry {
        void Ry(Drawable drawable);
    }

    /* loaded from: classes.dex */
    private static class tU implements pjf {
        private WeakReference<QlQ> Ry;

        public tU(QlQ qlQ) {
            this.Ry = new WeakReference<>(qlQ);
        }

        @Override // com.bytedance.sdk.component.QlQ.pjf
        public void Ry(int i10, String str, Throwable th2) {
        }

        @Override // com.bytedance.sdk.component.QlQ.pjf
        public void Ry(jOT jot) {
            try {
                QlQ qlQ = this.Ry.get();
                if (qlQ == null) {
                    return;
                }
                Object tU = jot.tU();
                if (tU instanceof byte[]) {
                    if (jot.QlQ()) {
                        qlQ.Ry((byte[]) tU, false);
                        qlQ.setRepeatConfig(true);
                        qlQ.tU();
                        return;
                    }
                    qlQ.setImageDrawable(kj.Ry((byte[]) tU, 0));
                } else if (tU instanceof Bitmap) {
                    qlQ.setImageBitmap((Bitmap) tU);
                }
            } catch (Throwable th2) {
                Ry(1002, "", th2);
            }
        }
    }

    /* loaded from: classes.dex */
    private static class zJ implements pjf {
        private final int LbE;
        private final WeakReference<ImageView> Ry;
        private final Ry tU;
        private final int zJ;

        public zJ(ImageView imageView, Ry ry, int i10, int i11) {
            this.Ry = new WeakReference<>(imageView);
            this.tU = ry;
            this.zJ = i10;
            this.LbE = i11;
        }

        @Override // com.bytedance.sdk.component.QlQ.pjf
        public void Ry(int i10, String str, Throwable th2) {
        }

        @Override // com.bytedance.sdk.component.QlQ.pjf
        public void Ry(jOT jot) {
            try {
                final ImageView imageView = this.Ry.get();
                if (imageView == null) {
                    return;
                }
                final Object tU = jot.tU();
                if (tU instanceof byte[]) {
                    if (jot.QlQ()) {
                        if (Build.VERSION.SDK_INT > 30) {
                            this.tU.Ry(imageView, (byte[]) tU, this.zJ, this.LbE);
                        } else {
                            this.tU.Ry((byte[]) tU, imageView);
                        }
                    } else if (this.tU.Ry((byte[]) tU)) {
                        this.tU.Ry(imageView, (byte[]) tU, this.zJ, this.LbE);
                    } else {
                        final Bitmap Ry = new com.bytedance.sdk.component.QlQ.zJ.tU.Ry(this.zJ, this.LbE, imageView.getScaleType(), Bitmap.Config.RGB_565, this.zJ, this.LbE).Ry((byte[]) tU);
                        if (Ry != null) {
                            qi.Ry((Runnable) new jC("load_static_img") { // from class: com.bytedance.sdk.openadsdk.core.jOT.Ry.zJ.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    imageView.setImageBitmap(Ry);
                                }
                            });
                        }
                    }
                } else if (tU instanceof Bitmap) {
                    qi.Ry((Runnable) new jC("ug_load_bitmap") { // from class: com.bytedance.sdk.openadsdk.core.jOT.Ry.zJ.2
                        @Override // java.lang.Runnable
                        public void run() {
                            imageView.setImageBitmap((Bitmap) tU);
                        }
                    });
                }
            } catch (Throwable th2) {
                AC.Ry("ImageLoaderProvider", th2.getMessage());
            }
        }
    }

    private void tU(final ImageView imageView, byte[] bArr, int i10, int i11) {
        final Bitmap Ry = new com.bytedance.sdk.component.QlQ.zJ.tU.Ry(i10, i11, imageView.getScaleType(), Bitmap.Config.ARGB_4444, i10, i11).Ry(bArr);
        if (Ry != null) {
            qi.Ry((Runnable) new jC("loadStaticImage") { // from class: com.bytedance.sdk.openadsdk.core.jOT.Ry.2
                @Override // java.lang.Runnable
                public void run() {
                    imageView.setImageBitmap(Ry);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Drawable tU(byte[] bArr) {
        FileOutputStream fileOutputStream;
        ImageDecoder.Source createSource;
        Drawable decodeDrawable;
        try {
            boolean zJ2 = com.bytedance.sdk.openadsdk.multipro.tU.zJ();
            File Ry = KN.Ry(FtF.Ry(), zJ2, zJ2 ? "UGEN_GIF_AD_CACHE/" : "/UGEN_GIF_CACHE/", "TT_UGEN_GIF_FILE");
            fileOutputStream = new FileOutputStream(Ry);
            try {
                fileOutputStream.write(bArr, 0, bArr.length);
                if (Build.VERSION.SDK_INT >= 28) {
                    createSource = ImageDecoder.createSource(Ry);
                    decodeDrawable = ImageDecoder.decodeDrawable(createSource);
                    try {
                        fileOutputStream.close();
                    } catch (Throwable unused) {
                    }
                    return decodeDrawable;
                }
                BitmapDrawable bitmapDrawable = new BitmapDrawable(FtF.Ry().getResources(), BitmapFactory.decodeByteArray(bArr, 0, bArr.length));
                try {
                    fileOutputStream.close();
                } catch (Throwable unused2) {
                }
                return bitmapDrawable;
            } catch (Throwable th2) {
                th = th2;
                try {
                    AC.Ry("ImageLoaderProvider", "GifView  getSourceByFile fail : ", th);
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (Throwable unused3) {
                        }
                    }
                    return null;
                } catch (Throwable th3) {
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (Throwable unused4) {
                        }
                    }
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            th = th4;
            fileOutputStream = null;
        }
    }

    @Override // com.bytedance.adsdk.ugeno.Ry
    public void Ry(com.bytedance.adsdk.ugeno.core.jC jCVar, String str, ImageView imageView) {
        String Ry = Ry(str);
        if (imageView instanceof QlQ) {
            QlQ qlQ = (QlQ) imageView;
            qlQ.setAdjustViewBounds(true);
            qlQ.setBackgroundColor(0);
            LbE.Ry(Ry).zJ(3).Ry(Bitmap.Config.RGB_565).Ry(new tU(qlQ));
            return;
        }
        BOt Ry2 = LbE.Ry(Ry);
        Ry(jCVar, Ry2, Ry);
        Ry2.Ry(imageView);
    }

    @Override // com.bytedance.adsdk.ugeno.Ry
    public void Ry(com.bytedance.adsdk.ugeno.core.jC jCVar, String str, ImageView imageView, int i10, int i11) {
        String Ry = Ry(str);
        BOt zJ2 = LbE.Ry(Ry).zJ(3);
        Ry(jCVar, zJ2, Ry);
        zJ2.Ry(new zJ(imageView, this, i10, i11), 4);
    }

    public void tU(com.bytedance.adsdk.ugeno.core.jC jCVar, String str, final Ry.InterfaceC0178Ry interfaceC0178Ry) {
        BOt zJ2 = LbE.Ry(str).zJ(1);
        Ry(jCVar, zJ2, str);
        zJ2.Ry(new pjf() { // from class: com.bytedance.sdk.openadsdk.core.jOT.Ry.5
            @Override // com.bytedance.sdk.component.QlQ.pjf
            public void Ry(jOT jot) {
                if (jot == null) {
                    interfaceC0178Ry.Ry(null);
                } else if (interfaceC0178Ry != null) {
                    Object tU2 = jot.tU();
                    if (tU2 instanceof Bitmap) {
                        interfaceC0178Ry.Ry((Bitmap) tU2);
                        return;
                    }
                    if (jot.tU() instanceof byte[]) {
                        try {
                            interfaceC0178Ry.Ry(BitmapFactory.decodeByteArray((byte[]) jot.tU(), 0, ((byte[]) jot.tU()).length));
                            return;
                        } catch (Throwable unused) {
                        }
                    }
                    interfaceC0178Ry.Ry(null);
                }
            }

            @Override // com.bytedance.sdk.component.QlQ.pjf
            public void Ry(int i10, String str2, Throwable th2) {
                Ry.InterfaceC0178Ry interfaceC0178Ry2 = interfaceC0178Ry;
                if (interfaceC0178Ry2 != null) {
                    interfaceC0178Ry2.Ry(null);
                }
            }
        }, 4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ry(final ImageView imageView, byte[] bArr, int i10, int i11) {
        ImageDecoder.Source createSource;
        final Drawable decodeDrawable;
        ByteBuffer wrap = ByteBuffer.wrap(bArr);
        if (Build.VERSION.SDK_INT >= 28) {
            createSource = ImageDecoder.createSource(wrap);
            try {
                decodeDrawable = ImageDecoder.decodeDrawable(createSource);
                if (decodeDrawable != null) {
                    qi.Ry((Runnable) new jC("loadAnimatedDrawable") { // from class: com.bytedance.sdk.openadsdk.core.jOT.Ry.1
                        @Override // java.lang.Runnable
                        public void run() {
                            imageView.setImageDrawable(decodeDrawable);
                        }
                    });
                    return;
                }
                return;
            } catch (IOException e10) {
                AC.Ry("ImageLoaderProvider", e10.getMessage());
                return;
            }
        }
        tU(imageView, bArr, i10, i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ry(byte[] bArr, final ImageView imageView) {
        try {
            AC.Ry("ImageLoaderProvider", "load animation image");
            Ry(bArr, new InterfaceC0241Ry() { // from class: com.bytedance.sdk.openadsdk.core.jOT.Ry.3
                @Override // com.bytedance.sdk.openadsdk.core.jOT.Ry.InterfaceC0241Ry
                public void Ry(final Drawable drawable) {
                    qi.Ry(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.jOT.Ry.3.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (Build.VERSION.SDK_INT >= 28 && b.a(drawable)) {
                                c.a(drawable).start();
                            }
                            imageView.setImageDrawable(drawable);
                        }
                    });
                }
            });
        } catch (Exception e10) {
            AC.Ry("ImageLoaderProvider", e10.getMessage());
        }
    }

    private void Ry(final byte[] bArr, final InterfaceC0241Ry interfaceC0241Ry) {
        qi.tU(new jC("pag_animation_drawable") { // from class: com.bytedance.sdk.openadsdk.core.jOT.Ry.4
            @Override // java.lang.Runnable
            public void run() {
                Drawable tU2 = Ry.this.tU(bArr);
                InterfaceC0241Ry interfaceC0241Ry2 = interfaceC0241Ry;
                if (interfaceC0241Ry2 != null) {
                    interfaceC0241Ry2.Ry(tU2);
                }
            }
        });
    }

    public boolean Ry(byte[] bArr) {
        return com.bytedance.sdk.component.adexpress.LbE.KN.Ry(bArr, 0);
    }

    @Override // com.bytedance.adsdk.ugeno.Ry
    public void Ry(com.bytedance.adsdk.ugeno.core.jC jCVar, String str, Ry.InterfaceC0178Ry interfaceC0178Ry) {
        tU(jCVar, Ry(str), interfaceC0178Ry);
    }

    private void Ry(com.bytedance.adsdk.ugeno.core.jC jCVar, BOt bOt, String str) {
        Map<String, Object> tU2;
        if (jCVar == null || (tU2 = jCVar.tU()) == null) {
            return;
        }
        Object obj = tU2.get("image_info");
        if (obj instanceof Map) {
            bOt.Ry((String) ((Map) obj).get(str));
        }
        String str2 = (String) tU2.get("cache_dir");
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        bOt.tU(str2);
    }

    private String Ry(String str) {
        if (TextUtils.isEmpty(str) || str.startsWith("http://") || str.startsWith(AuthenticationConstants.Broker.REDIRECT_SSL_PREFIX)) {
            return str;
        }
        if (str.indexOf(46) < 0) {
            str = str + ".png";
        }
        return com.bytedance.sdk.openadsdk.core.settings.pjf.vIB().SaP() + "static/" + str;
    }
}
