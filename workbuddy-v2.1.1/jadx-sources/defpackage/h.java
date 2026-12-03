package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class h implements Parcelable {
    public final Parcelable h;
    public static final f i = new f();
    public static final Parcelable.Creator<h> CREATOR = new g(0);

    public h() {
        this.h = null;
    }

    public h(Parcel parcel, ClassLoader classLoader) {
        Parcelable readParcelable = parcel.readParcelable(classLoader);
        this.h = readParcelable == null ? i : readParcelable;
    }

    public h(Parcelable parcelable) {
        if (parcelable != null) {
            this.h = parcelable == i ? null : parcelable;
        } else {
            ya.i("superState must not be null");
            throw null;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeParcelable(this.h, i2);
    }
}
