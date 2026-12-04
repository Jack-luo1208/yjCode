package defpackage;

import android.content.Intent;
import android.content.IntentSender;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.versionedparcelable.ParcelImpl;
import com.swmansion.worklets.networking.WorkletsWebSocket;
import io.github.expo.kolibri.binary.BinaryTag;
import java.util.ArrayList;
import java.util.Locale;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class z2 implements Parcelable.Creator {
    public final /* synthetic */ int a;

    public /* synthetic */ z2(int i) {
        this.a = i;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.a) {
            case 0:
                a3 a3Var = new a3();
                a3Var.h = parcel.readInt();
                return a3Var;
            case 1:
                return new j3(parcel);
            case 2:
                aa aaVar = new aa(parcel);
                aaVar.h = parcel.readByte() != 0;
                return aaVar;
            case 3:
                return new qe(parcel);
            case 4:
                return new re(parcel);
            case BinaryTag.DOUBLE /* 5 */:
                ef efVar = new ef();
                efVar.p = 255;
                efVar.r = -2;
                efVar.s = -2;
                efVar.t = -2;
                efVar.A = Boolean.TRUE;
                efVar.h = parcel.readInt();
                efVar.i = (Integer) parcel.readSerializable();
                efVar.j = (Integer) parcel.readSerializable();
                efVar.k = (Integer) parcel.readSerializable();
                efVar.l = (Integer) parcel.readSerializable();
                efVar.m = (Integer) parcel.readSerializable();
                efVar.n = (Integer) parcel.readSerializable();
                efVar.o = (Integer) parcel.readSerializable();
                efVar.p = parcel.readInt();
                efVar.q = parcel.readString();
                efVar.r = parcel.readInt();
                efVar.s = parcel.readInt();
                efVar.t = parcel.readInt();
                efVar.v = parcel.readString();
                efVar.w = parcel.readString();
                efVar.x = parcel.readInt();
                efVar.z = (Integer) parcel.readSerializable();
                efVar.B = (Integer) parcel.readSerializable();
                efVar.C = (Integer) parcel.readSerializable();
                efVar.D = (Integer) parcel.readSerializable();
                efVar.E = (Integer) parcel.readSerializable();
                efVar.F = (Integer) parcel.readSerializable();
                efVar.G = (Integer) parcel.readSerializable();
                efVar.J = (Integer) parcel.readSerializable();
                efVar.H = (Integer) parcel.readSerializable();
                efVar.I = (Integer) parcel.readSerializable();
                efVar.A = (Boolean) parcel.readSerializable();
                efVar.u = (Locale) parcel.readSerializable();
                efVar.K = (Boolean) parcel.readSerializable();
                efVar.L = (Integer) parcel.readSerializable();
                return efVar;
            case BinaryTag.LIST /* 6 */:
                return new jm((jo1) parcel.readParcelable(jo1.class.getClassLoader()), (jo1) parcel.readParcelable(jo1.class.getClassLoader()), (xz) parcel.readParcelable(xz.class.getClassLoader()), (jo1) parcel.readParcelable(jo1.class.getClassLoader()), parcel.readInt());
            case BinaryTag.MAP /* 7 */:
                return new xz(parcel.readLong());
            case 8:
                qp0 qp0Var = new qp0();
                qp0Var.h = parcel.readString();
                qp0Var.i = parcel.readInt();
                return qp0Var;
            case 9:
                wp0 wp0Var = new wp0();
                wp0Var.l = null;
                wp0Var.m = new ArrayList();
                wp0Var.n = new ArrayList();
                wp0Var.h = parcel.createStringArrayList();
                wp0Var.i = parcel.createStringArrayList();
                wp0Var.j = (qe[]) parcel.createTypedArray(qe.CREATOR);
                wp0Var.k = parcel.readInt();
                wp0Var.l = parcel.readString();
                wp0Var.m = parcel.createStringArrayList();
                wp0Var.n = parcel.createTypedArrayList(re.CREATOR);
                wp0Var.o = parcel.createTypedArrayList(qp0.CREATOR);
                return wp0Var;
            case 10:
                return new cq0(parcel);
            case 11:
                parcel.getClass();
                Parcelable readParcelable = parcel.readParcelable(IntentSender.class.getClassLoader());
                readParcelable.getClass();
                return new h11((IntentSender) readParcelable, (Intent) parcel.readParcelable(Intent.class.getClassLoader()), parcel.readInt(), parcel.readInt());
            case 12:
                ag1 ag1Var = new ag1();
                ag1Var.h = parcel.readInt();
                ag1Var.i = parcel.readInt();
                ag1Var.j = parcel.readInt() == 1;
                return ag1Var;
            case 13:
                qk1 qk1Var = new qk1(parcel);
                qk1Var.h = ((Integer) parcel.readValue(qk1.class.getClassLoader())).intValue();
                return qk1Var;
            case 14:
                return jo1.a(parcel.readInt(), parcel.readInt());
            case WorkletsWebSocket.OPCODE_MASK /* 15 */:
                er1 er1Var = new er1();
                er1Var.h = parcel.readInt();
                er1Var.i = (rw1) parcel.readParcelable(er1.class.getClassLoader());
                return er1Var;
            case 16:
                nr1 nr1Var = new nr1(parcel);
                nr1Var.h = parcel.readInt();
                return nr1Var;
            case 17:
                return new ParcelImpl(parcel);
            case 18:
                rw2 rw2Var = new rw2();
                rw2Var.h = parcel.readInt();
                rw2Var.i = parcel.readInt();
                rw2Var.k = parcel.readInt() == 1;
                int readInt = parcel.readInt();
                if (readInt > 0) {
                    int[] iArr = new int[readInt];
                    rw2Var.j = iArr;
                    parcel.readIntArray(iArr);
                }
                return rw2Var;
            case 19:
                sw2 sw2Var = new sw2();
                sw2Var.h = parcel.readInt();
                sw2Var.i = parcel.readInt();
                int readInt2 = parcel.readInt();
                sw2Var.j = readInt2;
                if (readInt2 > 0) {
                    int[] iArr2 = new int[readInt2];
                    sw2Var.k = iArr2;
                    parcel.readIntArray(iArr2);
                }
                int readInt3 = parcel.readInt();
                sw2Var.l = readInt3;
                if (readInt3 > 0) {
                    int[] iArr3 = new int[readInt3];
                    sw2Var.m = iArr3;
                    parcel.readIntArray(iArr3);
                }
                sw2Var.o = parcel.readInt() == 1;
                sw2Var.p = parcel.readInt() == 1;
                sw2Var.q = parcel.readInt() == 1;
                sw2Var.n = parcel.readArrayList(rw2.class.getClassLoader());
                return sw2Var;
            default:
                return new lz2(parcel);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new a3[i];
            case 1:
                return new j3[i];
            case 2:
                return new aa[i];
            case 3:
                return new qe[i];
            case 4:
                return new re[i];
            case BinaryTag.DOUBLE /* 5 */:
                return new ef[i];
            case BinaryTag.LIST /* 6 */:
                return new jm[i];
            case BinaryTag.MAP /* 7 */:
                return new xz[i];
            case 8:
                return new qp0[i];
            case 9:
                return new wp0[i];
            case 10:
                return new cq0[i];
            case 11:
                return new h11[i];
            case 12:
                return new ag1[i];
            case 13:
                return new qk1[i];
            case 14:
                return new jo1[i];
            case WorkletsWebSocket.OPCODE_MASK /* 15 */:
                return new er1[i];
            case 16:
                return new nr1[i];
            case 17:
                return new ParcelImpl[i];
            case 18:
                return new rw2[i];
            case 19:
                return new sw2[i];
            default:
                return new lz2[i];
        }
    }
}
