package com.inmobi.media;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.Log;
import java.io.File;
import java.io.FileOutputStream;
import java.util.UUID;
/* loaded from: classes4.dex */
public final class Wb implements InterfaceC1009o0 {

    /* renamed from: a  reason: collision with root package name */
    public final byte[] f22058a;

    /* renamed from: b  reason: collision with root package name */
    public final String f22059b;

    public Wb(String location, byte[] imageBytes) {
        kotlin.jvm.internal.r.g(imageBytes, "imageBytes");
        kotlin.jvm.internal.r.g(location, "location");
        this.f22058a = imageBytes;
        this.f22059b = location;
    }

    @Override // com.inmobi.media.InterfaceC1009o0
    public final Object a() {
        byte[] bArr = this.f22058a;
        Bitmap decodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length);
        kotlin.jvm.internal.r.d(decodeByteArray);
        StringBuilder sb2 = new StringBuilder();
        String uuid = UUID.randomUUID().toString();
        kotlin.jvm.internal.r.f(uuid, "toString(...)");
        sb2.append(uuid);
        sb2.append(".jpg");
        String sb3 = sb2.toString();
        File file = new File(this.f22059b);
        if (!file.exists()) {
            file.mkdirs();
        }
        decodeByteArray.compress(Bitmap.CompressFormat.JPEG, 100, new FileOutputStream(new File(this.f22059b + '/' + sb3)));
        kotlin.jvm.internal.r.g("StoreProcess", "tag");
        kotlin.jvm.internal.r.g("screenshot file saved", "message");
        Log.i("StoreProcess", "screenshot file saved");
        return this.f22059b + '/' + sb3;
    }
}
