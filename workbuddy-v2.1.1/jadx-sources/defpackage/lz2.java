package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class lz2 extends View.BaseSavedState {
    public static final Parcelable.Creator<lz2> CREATOR = new z2(20);
    public final boolean h;

    public lz2(Parcel parcel) {
        super(parcel);
        this.h = parcel.readByte() != 0;
    }

    public lz2(Parcelable parcelable, boolean z) {
        super(parcelable);
        this.h = z;
    }

    @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeByte(this.h ? (byte) 1 : (byte) 0);
    }
}
