package com.ironsource.environment;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.UriMatcher;
import android.database.Cursor;
import android.net.Uri;
import com.ironsource.fa;
import com.microsoft.identity.common.adal.internal.AuthenticationConstants;
/* loaded from: classes4.dex */
public class CrashProvider extends ContentProvider {

    /* renamed from: a  reason: collision with root package name */
    Context f24180a;

    /* renamed from: b  reason: collision with root package name */
    fa f24181b;

    /* renamed from: c  reason: collision with root package name */
    String f24182c;

    /* renamed from: e  reason: collision with root package name */
    Uri f24184e;

    /* renamed from: h  reason: collision with root package name */
    String f24187h;

    /* renamed from: i  reason: collision with root package name */
    String f24188i;

    /* renamed from: d  reason: collision with root package name */
    UriMatcher f24183d = new UriMatcher(-1);

    /* renamed from: f  reason: collision with root package name */
    final int f24185f = 1;

    /* renamed from: g  reason: collision with root package name */
    final int f24186g = 2;

    /* renamed from: j  reason: collision with root package name */
    final String f24189j = "REPORTS";

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        int match = this.f24183d.match(uri);
        if (match != 1) {
            if (match == 2) {
                return this.f24188i;
            }
            throw new IllegalArgumentException("Invalid URI: " + uri);
        }
        return this.f24187h;
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        return null;
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        this.f24180a = getContext();
        this.f24181b = new fa(this.f24180a);
        this.f24182c = this.f24180a.getPackageName();
        this.f24184e = Uri.parse(AuthenticationConstants.BrokerContentProvider.CONTENT_SCHEME + this.f24182c + "/REPORTS");
        this.f24187h = "vnd.android.cursor.dir/CrashReporter.Reports";
        this.f24188i = "vnd.android.cursor.item/CrashReporter/Reports";
        return true;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        int match = this.f24183d.match(uri);
        if (match != 1) {
            if (match == 2) {
                return fa.a(Integer.parseInt(uri.getLastPathSegment()));
            }
            throw new IllegalArgumentException("Invalid URI: " + uri);
        }
        return fa.c();
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }
}
