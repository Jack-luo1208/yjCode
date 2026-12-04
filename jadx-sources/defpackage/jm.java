package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Objects;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class jm implements Parcelable {
    public static final Parcelable.Creator<jm> CREATOR = new z2(6);
    public final jo1 h;
    public final jo1 i;
    public final xz j;
    public final jo1 k;
    public final int l;
    public final int m;
    public final int n;

    public jm(jo1 jo1Var, jo1 jo1Var2, xz xzVar, jo1 jo1Var3, int i) {
        Objects.requireNonNull(jo1Var, "start cannot be null");
        Objects.requireNonNull(jo1Var2, "end cannot be null");
        Objects.requireNonNull(xzVar, "validator cannot be null");
        this.h = jo1Var;
        this.i = jo1Var2;
        this.k = jo1Var3;
        this.l = i;
        this.j = xzVar;
        if (jo1Var3 != null && jo1Var.h.compareTo(jo1Var3.h) > 0) {
            ya.i("start Month cannot be after current Month");
            throw null;
        }
        if (jo1Var3 != null && jo1Var3.h.compareTo(jo1Var2.h) > 0) {
            ya.i("current Month cannot be after end Month");
            throw null;
        }
        if (i < 0 || i > ia3.c(null).getMaximum(7)) {
            ya.i("firstDayOfWeek is not valid");
            throw null;
        }
        this.n = jo1Var.d(jo1Var2) + 1;
        this.m = (jo1Var2.j - jo1Var.j) + 1;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jm)) {
            return false;
        }
        jm jmVar = (jm) obj;
        return this.h.equals(jmVar.h) && this.i.equals(jmVar.i) && Objects.equals(this.k, jmVar.k) && this.l == jmVar.l && this.j.equals(jmVar.j);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.h, this.i, this.k, Integer.valueOf(this.l), this.j});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.h, 0);
        parcel.writeParcelable(this.i, 0);
        parcel.writeParcelable(this.k, 0);
        parcel.writeParcelable(this.j, 0);
        parcel.writeInt(this.l);
    }
}
