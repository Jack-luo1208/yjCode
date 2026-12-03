package defpackage;

import android.graphics.drawable.Drawable;
import com.swmansion.worklets.networking.WorkletsWebSocket;
import io.github.expo.kolibri.binary.BinaryTag;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class wu2 extends pt1 {
    public final /* synthetic */ int b;
    public final /* synthetic */ xu2 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wu2(nv2 nv2Var, xu2 xu2Var) {
        super(nv2Var);
        this.b = 5;
        this.c = xu2Var;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public wu2(defpackage.xu2 r1, int r2) {
        /*
            r0 = this;
            r0.b = r2
            switch(r2) {
                case 1: goto L55;
                case 2: goto L4d;
                case 3: goto L45;
                case 4: goto L3d;
                case 5: goto L5;
                case 6: goto L35;
                case 7: goto L5;
                case 8: goto L5;
                case 9: goto L5;
                case 10: goto L2d;
                case 11: goto L5;
                case 12: goto L25;
                case 13: goto L1d;
                case 14: goto L15;
                case 15: goto Ld;
                default: goto L5;
            }
        L5:
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            r0.c = r1
            r0.<init>(r2)
            return
        Ld:
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            r0.c = r1
            r0.<init>(r2)
            return
        L15:
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            r0.c = r1
            r0.<init>(r2)
            return
        L1d:
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            r0.c = r1
            r0.<init>(r2)
            return
        L25:
            r0.c = r1
            java.lang.String r1 = ""
            r0.<init>(r1)
            return
        L2d:
            r0.c = r1
            cw2 r1 = defpackage.cw2.h
            r0.<init>(r1)
            return
        L35:
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            r0.c = r1
            r0.<init>(r2)
            return
        L3d:
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            r0.c = r1
            r0.<init>(r2)
            return
        L45:
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            r0.c = r1
            r0.<init>(r2)
            return
        L4d:
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            r0.c = r1
            r0.<init>(r2)
            return
        L55:
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            r0.c = r1
            r0.<init>(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wu2.<init>(xu2, int):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wu2(xu2 xu2Var, int i, boolean z) {
        super(null);
        this.b = i;
        this.c = xu2Var;
    }

    @Override // defpackage.pt1
    public final void a(v91 v91Var, Object obj, Object obj2) {
        int i = this.b;
        xu2 xu2Var = this.c;
        v91Var.getClass();
        switch (i) {
            case 0:
                if (((Boolean) obj).booleanValue() != ((Boolean) obj2).booleanValue()) {
                    xu2Var.u(16);
                    break;
                }
                break;
            case 1:
                if (((Boolean) obj).booleanValue() != ((Boolean) obj2).booleanValue()) {
                    xu2Var.u(16);
                    break;
                }
                break;
            case 2:
                if (((Boolean) obj).booleanValue() != ((Boolean) obj2).booleanValue()) {
                    xu2Var.u(16);
                    break;
                }
                break;
            case 3:
                if (((Boolean) obj).booleanValue() != ((Boolean) obj2).booleanValue()) {
                    xu2Var.u(16);
                    break;
                }
                break;
            case 4:
                if (((Boolean) obj).booleanValue() != ((Boolean) obj2).booleanValue()) {
                    xu2Var.u(16);
                    break;
                }
                break;
            case BinaryTag.DOUBLE /* 5 */:
                if (!a21.h((nv2) obj, (nv2) obj2)) {
                    xu2Var.u(32);
                    break;
                }
                break;
            case BinaryTag.LIST /* 6 */:
                if (((Boolean) obj).booleanValue() != ((Boolean) obj2).booleanValue()) {
                    xu2Var.u(32);
                    break;
                }
                break;
            case BinaryTag.MAP /* 7 */:
                if (((fv2) obj) != ((fv2) obj2)) {
                    xu2Var.u(2);
                    break;
                }
                break;
            case 8:
                if (((fv2) obj) != ((fv2) obj2)) {
                    xu2Var.u(2);
                    break;
                }
                break;
            case 9:
                if (((fv2) obj) != ((fv2) obj2)) {
                    xu2Var.u(2);
                    break;
                }
                break;
            case 10:
                if (((cw2) obj) != ((cw2) obj2)) {
                    xu2Var.u(1);
                    break;
                }
                break;
            case 11:
                if (((fv2) obj) != ((fv2) obj2)) {
                    xu2Var.u(2);
                    break;
                }
                break;
            case 12:
                if (!a21.h((String) obj, (String) obj2)) {
                    xu2Var.u(4);
                    break;
                }
                break;
            case 13:
                if (((Boolean) obj).booleanValue() != ((Boolean) obj2).booleanValue()) {
                    xu2Var.u(1);
                    break;
                }
                break;
            case 14:
                if (((Boolean) obj).booleanValue() != ((Boolean) obj2).booleanValue()) {
                    xu2Var.u(1);
                    break;
                }
                break;
            case WorkletsWebSocket.OPCODE_MASK /* 15 */:
                if (((Boolean) obj).booleanValue() != ((Boolean) obj2).booleanValue()) {
                    xu2Var.u(8);
                    break;
                }
                break;
            case 16:
                if (!a21.h((Integer) obj, (Integer) obj2)) {
                    xu2Var.u(8);
                    break;
                }
                break;
            case 17:
                if (!a21.h((Integer) obj, (Integer) obj2)) {
                    xu2Var.u(8);
                    break;
                }
                break;
            case 18:
                if (!a21.h((Integer) obj, (Integer) obj2)) {
                    xu2Var.u(8);
                    break;
                }
                break;
            default:
                if (((Drawable) obj) != ((Drawable) obj2)) {
                    xu2Var.u(8);
                    break;
                }
                break;
        }
    }
}
