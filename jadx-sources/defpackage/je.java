package defpackage;

import io.github.expo.kolibri.binary.BinaryTag;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class je extends ir0 {
    public final /* synthetic */ kl2 f;

    public je(rz rzVar, kl2 kl2Var) {
        this.f = kl2Var;
    }

    @Override // defpackage.ir0
    public final void o0(int i, CharSequence charSequence) {
        String str;
        charSequence.getClass();
        switch (i) {
            case 1:
                str = "Hardware unavailable";
                break;
            case 2:
                str = "Unable to process";
                break;
            case 3:
                str = "Timeout";
                break;
            case 4:
                str = "No space";
                break;
            case BinaryTag.DOUBLE /* 5 */:
            case BinaryTag.LIST /* 6 */:
            default:
                str = st2.g("Unknown error (code: ", i, ")");
                break;
            case BinaryTag.MAP /* 7 */:
                str = "Lockout";
                break;
            case 8:
                str = "Vendor error";
                break;
            case 9:
                str = "Lockout permanent";
                break;
            case 10:
            case 13:
                str = "User canceled the authentication";
                break;
            case 11:
                str = "No biometrics enrolled";
                break;
            case 12:
                str = "Hardware not present";
                break;
            case 14:
                str = "No device credential";
                break;
        }
        this.f.resumeWith(new cj2(new ee(str + ". " + ((Object) charSequence), 0)));
    }

    @Override // defpackage.ir0
    public final void p0(ih ihVar) {
        ihVar.getClass();
        this.f.resumeWith(ihVar);
    }
}
