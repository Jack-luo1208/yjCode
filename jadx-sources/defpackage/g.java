package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import io.github.expo.kolibri.binary.BinaryTag;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class g implements Parcelable.ClassLoaderCreator {
    public final /* synthetic */ int a;

    public /* synthetic */ g(int i) {
        this.a = i;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.a) {
            case 0:
                if (parcel.readParcelable(null) == null) {
                    return h.i;
                }
                w82.r("superState must be null");
                return null;
            case 1:
                return new r7(parcel, null);
            case 2:
                return new aj(parcel, null);
            case 3:
                return new dp(parcel, null);
            case 4:
                return new dx(parcel, null);
            case BinaryTag.DOUBLE /* 5 */:
                return new ea0(parcel, null);
            case BinaryTag.LIST /* 6 */:
                return new hk1(parcel, null);
            case BinaryTag.MAP /* 7 */:
                return new jr1(parcel, null);
            case 8:
                return new rw1(parcel, null);
            case 9:
                return new df2(parcel, null);
            case 10:
                return new dp2(parcel, null);
            case 11:
                return new zr2(parcel, null);
            case 12:
                return new i23(parcel, null);
            default:
                return new y33(parcel, null);
        }
    }

    @Override // android.os.Parcelable.ClassLoaderCreator
    public final Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        switch (this.a) {
            case 0:
                if (parcel.readParcelable(classLoader) == null) {
                    return h.i;
                }
                w82.r("superState must be null");
                return null;
            case 1:
                return new r7(parcel, classLoader);
            case 2:
                return new aj(parcel, classLoader);
            case 3:
                return new dp(parcel, classLoader);
            case 4:
                return new dx(parcel, classLoader);
            case BinaryTag.DOUBLE /* 5 */:
                return new ea0(parcel, classLoader);
            case BinaryTag.LIST /* 6 */:
                return new hk1(parcel, classLoader);
            case BinaryTag.MAP /* 7 */:
                return new jr1(parcel, classLoader);
            case 8:
                return new rw1(parcel, classLoader);
            case 9:
                return new df2(parcel, classLoader);
            case 10:
                return new dp2(parcel, classLoader);
            case 11:
                return new zr2(parcel, classLoader);
            case 12:
                return new i23(parcel, classLoader);
            default:
                return new y33(parcel, classLoader);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new h[i];
            case 1:
                return new r7[i];
            case 2:
                return new aj[i];
            case 3:
                return new dp[i];
            case 4:
                return new dx[i];
            case BinaryTag.DOUBLE /* 5 */:
                return new ea0[i];
            case BinaryTag.LIST /* 6 */:
                return new hk1[i];
            case BinaryTag.MAP /* 7 */:
                return new jr1[i];
            case 8:
                return new rw1[i];
            case 9:
                return new df2[i];
            case 10:
                return new dp2[i];
            case 11:
                return new zr2[i];
            case 12:
                return new i23[i];
            default:
                return new y33[i];
        }
    }
}
