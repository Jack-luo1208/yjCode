package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class hk1 extends h {
    public static final Parcelable.Creator<hk1> CREATOR = new g(6);
    public boolean j;

    public hk1(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        if (classLoader == null) {
            hk1.class.getClassLoader();
        }
        this.j = parcel.readInt() == 1;
    }

    @Override // defpackage.h, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.j ? 1 : 0);
    }
}
