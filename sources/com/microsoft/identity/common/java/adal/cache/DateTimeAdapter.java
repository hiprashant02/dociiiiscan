package com.microsoft.identity.common.java.adal.cache;

import com.google.gson.JsonParseException;
import com.google.gson.g;
import com.google.gson.h;
import com.google.gson.i;
import com.google.gson.m;
import com.google.gson.n;
import com.google.gson.o;
import com.microsoft.identity.common.java.logging.Logger;
import java.lang.reflect.Type;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
/* loaded from: classes4.dex */
public class DateTimeAdapter implements h<Date>, o<Date> {
    private static final String TAG = "DateTimeAdapter";
    private final DateFormat mEnUsFormat = DateFormat.getDateTimeInstance(2, 2, Locale.US);
    private final DateFormat mLocalFormat = DateFormat.getDateTimeInstance(2, 2);
    private final DateFormat mISO8601Format = buildIso8601Format();
    private final DateFormat mEnUs24HourFormat = buildEnUs24HourDateFormat();
    private final DateFormat mLocal24HourFormat = buildLocal24HourDateFormat();

    private static DateFormat buildEnUs24HourDateFormat() {
        return new SimpleDateFormat("MMM dd, yyyy HH:mm:ss", Locale.US);
    }

    private static DateFormat buildIso8601Format() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", Locale.US);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        return simpleDateFormat;
    }

    private static DateFormat buildLocal24HourDateFormat() {
        return new SimpleDateFormat("MMM dd, yyyy HH:mm:ss", Locale.getDefault());
    }

    @Override // com.google.gson.h
    public synchronized Date deserialize(i iVar, Type type, g gVar) {
        String str;
        try {
        } catch (ParseException unused) {
            Logger.verbose(TAG, "Cannot parse with ISO8601, try again with local format.");
            try {
                return this.mLocalFormat.parse(str);
            } catch (ParseException unused2) {
                Logger.verbose(TAG, "Cannot parse with local format, try again with local 24 hour format.");
                try {
                    return this.mLocal24HourFormat.parse(str);
                } catch (ParseException unused3) {
                    Logger.verbose(TAG, "Cannot parse with local 24 hour format, try again with en us format.");
                    try {
                        return this.mEnUsFormat.parse(str);
                    } catch (ParseException unused4) {
                        Logger.verbose(TAG, "Cannot parse with en us format, try again with en us 24 hour format.");
                        try {
                            return this.mEnUs24HourFormat.parse(str);
                        } catch (ParseException e10) {
                            Logger.error(TAG, "Could not parse date: " + e10.getMessage(), e10);
                            throw new JsonParseException("Could not parse date: " + str);
                        }
                    }
                }
            }
        }
        return this.mISO8601Format.parse(iVar.j());
    }

    @Override // com.google.gson.o
    public synchronized i serialize(Date date, Type type, n nVar) {
        return new m(this.mISO8601Format.format(date));
    }
}
