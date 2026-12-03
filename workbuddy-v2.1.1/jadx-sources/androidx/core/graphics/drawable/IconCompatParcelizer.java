package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.os.Parcel;
import android.os.Parcelable;
import defpackage.ac3;
import defpackage.bc3;
import defpackage.ya;
import io.github.expo.kolibri.binary.BinaryTag;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class IconCompatParcelizer {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static IconCompat read(ac3 ac3Var) {
        IconCompat iconCompat = new IconCompat();
        iconCompat.a = -1;
        iconCompat.c = null;
        iconCompat.d = null;
        iconCompat.e = 0;
        iconCompat.f = 0;
        iconCompat.g = null;
        iconCompat.h = IconCompat.k;
        iconCompat.i = null;
        iconCompat.a = !ac3Var.e(1) ? -1 : ((bc3) ac3Var).e.readInt();
        byte[] bArr = iconCompat.c;
        if (ac3Var.e(2)) {
            Parcel parcel = ((bc3) ac3Var).e;
            int readInt = parcel.readInt();
            if (readInt < 0) {
                bArr = null;
            } else {
                byte[] bArr2 = new byte[readInt];
                parcel.readByteArray(bArr2);
                bArr = bArr2;
            }
        }
        iconCompat.c = bArr;
        iconCompat.d = ac3Var.f(iconCompat.d, 3);
        int i = iconCompat.e;
        if (ac3Var.e(4)) {
            i = ((bc3) ac3Var).e.readInt();
        }
        iconCompat.e = i;
        int i2 = iconCompat.f;
        if (ac3Var.e(5)) {
            i2 = ((bc3) ac3Var).e.readInt();
        }
        iconCompat.f = i2;
        iconCompat.g = (ColorStateList) ac3Var.f(iconCompat.g, 6);
        String str = iconCompat.i;
        if (ac3Var.e(7)) {
            str = ((bc3) ac3Var).e.readString();
        }
        iconCompat.i = str;
        String str2 = iconCompat.j;
        if (ac3Var.e(8)) {
            str2 = ((bc3) ac3Var).e.readString();
        }
        iconCompat.j = str2;
        iconCompat.h = PorterDuff.Mode.valueOf(iconCompat.i);
        switch (iconCompat.a) {
            case -1:
                Parcelable parcelable = iconCompat.d;
                if (parcelable != null) {
                    iconCompat.b = parcelable;
                    return iconCompat;
                }
                ya.i("Invalid icon");
                return null;
            case 0:
            default:
                return iconCompat;
            case 1:
            case BinaryTag.DOUBLE /* 5 */:
                Parcelable parcelable2 = iconCompat.d;
                if (parcelable2 != null) {
                    iconCompat.b = parcelable2;
                    return iconCompat;
                }
                byte[] bArr3 = iconCompat.c;
                iconCompat.b = bArr3;
                iconCompat.a = 3;
                iconCompat.e = 0;
                iconCompat.f = bArr3.length;
                return iconCompat;
            case 2:
            case 4:
            case BinaryTag.LIST /* 6 */:
                String str3 = new String(iconCompat.c, Charset.forName("UTF-16"));
                iconCompat.b = str3;
                if (iconCompat.a == 2 && iconCompat.j == null) {
                    iconCompat.j = str3.split(":", -1)[0];
                }
                return iconCompat;
            case 3:
                iconCompat.b = iconCompat.c;
                return iconCompat;
        }
    }

    public static void write(IconCompat iconCompat, ac3 ac3Var) {
        ac3Var.getClass();
        iconCompat.i = iconCompat.h.name();
        switch (iconCompat.a) {
            case -1:
                iconCompat.d = (Parcelable) iconCompat.b;
                break;
            case 1:
            case BinaryTag.DOUBLE /* 5 */:
                iconCompat.d = (Parcelable) iconCompat.b;
                break;
            case 2:
                iconCompat.c = ((String) iconCompat.b).getBytes(Charset.forName("UTF-16"));
                break;
            case 3:
                iconCompat.c = (byte[]) iconCompat.b;
                break;
            case 4:
            case BinaryTag.LIST /* 6 */:
                iconCompat.c = iconCompat.b.toString().getBytes(Charset.forName("UTF-16"));
                break;
        }
        int i = iconCompat.a;
        if (-1 != i) {
            ac3Var.h(1);
            ((bc3) ac3Var).e.writeInt(i);
        }
        byte[] bArr = iconCompat.c;
        if (bArr != null) {
            ac3Var.h(2);
            Parcel parcel = ((bc3) ac3Var).e;
            parcel.writeInt(bArr.length);
            parcel.writeByteArray(bArr);
        }
        Parcelable parcelable = iconCompat.d;
        if (parcelable != null) {
            ac3Var.h(3);
            ((bc3) ac3Var).e.writeParcelable(parcelable, 0);
        }
        int i2 = iconCompat.e;
        if (i2 != 0) {
            ac3Var.h(4);
            ((bc3) ac3Var).e.writeInt(i2);
        }
        int i3 = iconCompat.f;
        if (i3 != 0) {
            ac3Var.h(5);
            ((bc3) ac3Var).e.writeInt(i3);
        }
        ColorStateList colorStateList = iconCompat.g;
        if (colorStateList != null) {
            ac3Var.h(6);
            ((bc3) ac3Var).e.writeParcelable(colorStateList, 0);
        }
        String str = iconCompat.i;
        if (str != null) {
            ac3Var.h(7);
            ((bc3) ac3Var).e.writeString(str);
        }
        String str2 = iconCompat.j;
        if (str2 != null) {
            ac3Var.h(8);
            ((bc3) ac3Var).e.writeString(str2);
        }
    }
}
