package androidx.core.app;

import android.app.PendingIntent;
import android.os.Parcel;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;
import defpackage.ac3;
import defpackage.bc3;
import defpackage.cc3;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(ac3 ac3Var) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        cc3 cc3Var = remoteActionCompat.a;
        boolean z = true;
        if (ac3Var.e(1)) {
            cc3Var = ac3Var.g();
        }
        remoteActionCompat.a = (IconCompat) cc3Var;
        CharSequence charSequence = remoteActionCompat.b;
        if (ac3Var.e(2)) {
            charSequence = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((bc3) ac3Var).e);
        }
        remoteActionCompat.b = charSequence;
        CharSequence charSequence2 = remoteActionCompat.c;
        if (ac3Var.e(3)) {
            charSequence2 = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((bc3) ac3Var).e);
        }
        remoteActionCompat.c = charSequence2;
        remoteActionCompat.d = (PendingIntent) ac3Var.f(remoteActionCompat.d, 4);
        boolean z2 = remoteActionCompat.e;
        if (ac3Var.e(5)) {
            z2 = ((bc3) ac3Var).e.readInt() != 0;
        }
        remoteActionCompat.e = z2;
        boolean z3 = remoteActionCompat.f;
        if (!ac3Var.e(6)) {
            z = z3;
        } else if (((bc3) ac3Var).e.readInt() == 0) {
            z = false;
        }
        remoteActionCompat.f = z;
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, ac3 ac3Var) {
        ac3Var.getClass();
        IconCompat iconCompat = remoteActionCompat.a;
        ac3Var.h(1);
        ac3Var.i(iconCompat);
        CharSequence charSequence = remoteActionCompat.b;
        ac3Var.h(2);
        Parcel parcel = ((bc3) ac3Var).e;
        TextUtils.writeToParcel(charSequence, parcel, 0);
        CharSequence charSequence2 = remoteActionCompat.c;
        ac3Var.h(3);
        TextUtils.writeToParcel(charSequence2, parcel, 0);
        PendingIntent pendingIntent = remoteActionCompat.d;
        ac3Var.h(4);
        parcel.writeParcelable(pendingIntent, 0);
        boolean z = remoteActionCompat.e;
        ac3Var.h(5);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = remoteActionCompat.f;
        ac3Var.h(6);
        parcel.writeInt(z2 ? 1 : 0);
    }
}
