package defpackage;

import android.icu.text.DateFormat;
import android.icu.text.DisplayContext;
import android.icu.util.TimeZone;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class jo1 implements Comparable, Parcelable {
    public static final Parcelable.Creator<jo1> CREATOR = new z2(14);
    public final Calendar h;
    public final int i;
    public final int j;
    public final int k;
    public final int l;
    public final long m;
    public String n;

    public jo1(Calendar calendar) {
        calendar.set(5, 1);
        Calendar a = ia3.a(calendar);
        this.h = a;
        this.i = a.get(2);
        this.j = a.get(1);
        this.k = a.getMaximum(7);
        this.l = a.getActualMaximum(5);
        this.m = a.getTimeInMillis();
    }

    public static jo1 a(int i, int i2) {
        Calendar c = ia3.c(null);
        c.set(1, i);
        c.set(2, i2);
        return new jo1(c);
    }

    public static jo1 b(long j) {
        Calendar c = ia3.c(null);
        c.setTimeInMillis(j);
        return new jo1(c);
    }

    public final String c() {
        if (this.n == null) {
            long timeInMillis = this.h.getTimeInMillis();
            Locale locale = Locale.getDefault();
            AtomicReference atomicReference = ia3.a;
            DateFormat instanceForSkeleton = DateFormat.getInstanceForSkeleton("yMMMM", locale);
            instanceForSkeleton.setTimeZone(TimeZone.getTimeZone("UTC"));
            instanceForSkeleton.setContext(DisplayContext.CAPITALIZATION_FOR_STANDALONE);
            this.n = instanceForSkeleton.format(new Date(timeInMillis));
        }
        return this.n;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.h.compareTo(((jo1) obj).h);
    }

    public final int d(jo1 jo1Var) {
        if (this.h instanceof GregorianCalendar) {
            return (jo1Var.i - this.i) + ((jo1Var.j - this.j) * 12);
        }
        ya.i("Only Gregorian calendars are supported.");
        return 0;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jo1)) {
            return false;
        }
        jo1 jo1Var = (jo1) obj;
        return this.i == jo1Var.i && this.j == jo1Var.j;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.i), Integer.valueOf(this.j)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.j);
        parcel.writeInt(this.i);
    }
}
