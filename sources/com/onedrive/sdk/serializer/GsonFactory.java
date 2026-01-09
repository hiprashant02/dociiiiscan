package com.onedrive.sdk.serializer;

import com.google.gson.Gson;
import com.google.gson.d;
import com.google.gson.g;
import com.google.gson.h;
import com.google.gson.i;
import com.google.gson.m;
import com.google.gson.n;
import com.google.gson.o;
import com.onedrive.sdk.logger.ILogger;
import java.lang.reflect.Type;
import java.text.ParseException;
import java.util.Calendar;
/* loaded from: classes3.dex */
final class GsonFactory {

    /* renamed from: com.onedrive.sdk.serializer.GsonFactory$1  reason: invalid class name */
    /* loaded from: classes3.dex */
    static class AnonymousClass1 implements o<Calendar> {
        final /* synthetic */ ILogger val$logger;

        AnonymousClass1(ILogger iLogger) {
            this.val$logger = iLogger;
        }

        @Override // com.google.gson.o
        public i serialize(Calendar calendar, Type type, n nVar) {
            if (calendar == null) {
                return null;
            }
            try {
                return new m(CalendarSerializer.serialize(calendar));
            } catch (Exception e10) {
                ILogger iLogger = this.val$logger;
                iLogger.logError("Parsing issue on " + calendar, e10);
                return null;
            }
        }
    }

    /* renamed from: com.onedrive.sdk.serializer.GsonFactory$2  reason: invalid class name */
    /* loaded from: classes3.dex */
    static class AnonymousClass2 implements h<Calendar> {
        final /* synthetic */ ILogger val$logger;

        AnonymousClass2(ILogger iLogger) {
            this.val$logger = iLogger;
        }

        @Override // com.google.gson.h
        public Calendar deserialize(i iVar, Type type, g gVar) {
            if (iVar == null) {
                return null;
            }
            try {
                return CalendarSerializer.deserialize(iVar.j());
            } catch (ParseException e10) {
                ILogger iLogger = this.val$logger;
                iLogger.logError("Parsing issue on " + iVar.j(), e10);
                return null;
            }
        }
    }

    private GsonFactory() {
    }

    public static Gson getGsonInstance(ILogger iLogger) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(iLogger);
        return new d().e(Calendar.class, anonymousClass1).e(Calendar.class, new AnonymousClass2(iLogger)).b();
    }
}
