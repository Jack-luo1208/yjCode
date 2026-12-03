package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ok2 {
    public kg3 a;
    public ArrayList b;

    public static long a(z30 z30Var, long j) {
        kg3 kg3Var = z30Var.d;
        ArrayList arrayList = z30Var.k;
        if (kg3Var instanceof cv0) {
            return j;
        }
        int size = arrayList.size();
        long j2 = j;
        for (int i = 0; i < size; i++) {
            x30 x30Var = (x30) arrayList.get(i);
            if (x30Var instanceof z30) {
                z30 z30Var2 = (z30) x30Var;
                if (z30Var2.d != kg3Var) {
                    j2 = Math.min(j2, a(z30Var2, z30Var2.f + j));
                }
            }
        }
        z30 z30Var3 = kg3Var.i;
        z30 z30Var4 = kg3Var.h;
        if (z30Var != z30Var3) {
            return j2;
        }
        long j3 = j - kg3Var.j();
        return Math.min(Math.min(j2, a(z30Var4, j3)), j3 - z30Var4.f);
    }

    public static long b(z30 z30Var, long j) {
        kg3 kg3Var = z30Var.d;
        ArrayList arrayList = z30Var.k;
        if (kg3Var instanceof cv0) {
            return j;
        }
        int size = arrayList.size();
        long j2 = j;
        for (int i = 0; i < size; i++) {
            x30 x30Var = (x30) arrayList.get(i);
            if (x30Var instanceof z30) {
                z30 z30Var2 = (z30) x30Var;
                if (z30Var2.d != kg3Var) {
                    j2 = Math.max(j2, b(z30Var2, z30Var2.f + j));
                }
            }
        }
        z30 z30Var3 = kg3Var.h;
        z30 z30Var4 = kg3Var.i;
        if (z30Var != z30Var3) {
            return j2;
        }
        long j3 = kg3Var.j() + j;
        return Math.max(Math.max(j2, b(z30Var4, j3)), j3 - z30Var4.f);
    }
}
