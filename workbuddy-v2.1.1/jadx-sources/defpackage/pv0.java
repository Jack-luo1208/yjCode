package defpackage;

import io.github.expo.kolibri.binary.StringScratchKt;
import java.io.IOException;
import java.util.ArrayList;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class pv0 {
    public final rd2 b;
    public int e;
    public int f;
    public int g = StringScratchKt.MAX_RETAINED_STRING_UNITS;
    public final ArrayList a = new ArrayList();
    public tu0[] c = new tu0[8];
    public int d = 7;

    public pv0(jw0 jw0Var) {
        this.b = new rd2(jw0Var);
    }

    public final int a(int i) {
        int i2;
        int i3 = 0;
        if (i > 0) {
            int length = this.c.length;
            while (true) {
                length--;
                i2 = this.d;
                if (length < i2 || i <= 0) {
                    break;
                }
                tu0 tu0Var = this.c[length];
                tu0Var.getClass();
                int i4 = tu0Var.a;
                i -= i4;
                this.f -= i4;
                this.e--;
                i3++;
            }
            tu0[] tu0VarArr = this.c;
            System.arraycopy(tu0VarArr, i2 + 1, tu0VarArr, i2 + 1 + i3, this.e);
            this.d += i3;
        }
        return i3;
    }

    public final nl b(int i) {
        if (i >= 0) {
            tu0[] tu0VarArr = rv0.a;
            if (i <= tu0VarArr.length - 1) {
                return tu0VarArr[i].b;
            }
        }
        int length = this.d + 1 + (i - rv0.a.length);
        if (length >= 0) {
            tu0[] tu0VarArr2 = this.c;
            if (length < tu0VarArr2.length) {
                tu0 tu0Var = tu0VarArr2[length];
                tu0Var.getClass();
                return tu0Var.b;
            }
        }
        throw new IOException("Header index too large " + (i + 1));
    }

    public final void c(tu0 tu0Var) {
        this.a.add(tu0Var);
        int i = tu0Var.a;
        int i2 = this.g;
        if (i > i2) {
            mc.k0(r7, 0, this.c.length);
            this.d = this.c.length - 1;
            this.e = 0;
            this.f = 0;
            return;
        }
        a((this.f + i) - i2);
        int i3 = this.e + 1;
        tu0[] tu0VarArr = this.c;
        if (i3 > tu0VarArr.length) {
            tu0[] tu0VarArr2 = new tu0[tu0VarArr.length * 2];
            System.arraycopy(tu0VarArr, 0, tu0VarArr2, tu0VarArr.length, tu0VarArr.length);
            this.d = this.c.length - 1;
            this.c = tu0VarArr2;
        }
        int i4 = this.d;
        this.d = i4 - 1;
        this.c[i4] = tu0Var;
        this.e++;
        this.f += i;
    }

    public final nl d() {
        rd2 rd2Var = this.b;
        byte readByte = rd2Var.readByte();
        byte[] bArr = ka3.a;
        int i = readByte & 255;
        int i2 = 0;
        boolean z = (readByte & 128) == 128;
        long e = e(i, 127);
        if (!z) {
            return rd2Var.i(e);
        }
        ik ikVar = new ik();
        int[] iArr = ww0.a;
        rd2Var.getClass();
        kv kvVar = ww0.c;
        kv kvVar2 = kvVar;
        int i3 = 0;
        for (long j = 0; j < e; j++) {
            byte readByte2 = rd2Var.readByte();
            byte[] bArr2 = ka3.a;
            i2 = (i2 << 8) | (readByte2 & 255);
            i3 += 8;
            while (i3 >= 8) {
                int i4 = i3 - 8;
                kv[] kvVarArr = (kv[]) kvVar2.c;
                kvVarArr.getClass();
                kvVar2 = kvVarArr[(i2 >>> i4) & 255];
                kvVar2.getClass();
                if (((kv[]) kvVar2.c) == null) {
                    ikVar.O(kvVar2.a);
                    i3 -= kvVar2.b;
                    kvVar2 = kvVar;
                } else {
                    i3 = i4;
                }
            }
        }
        while (i3 > 0) {
            kv[] kvVarArr2 = (kv[]) kvVar2.c;
            kvVarArr2.getClass();
            kv kvVar3 = kvVarArr2[(i2 << (8 - i3)) & 255];
            kvVar3.getClass();
            int i5 = kvVar3.b;
            if (((kv[]) kvVar3.c) != null || i5 > i3) {
                break;
            }
            ikVar.O(kvVar3.a);
            i3 -= i5;
            kvVar2 = kvVar;
        }
        return ikVar.i(ikVar.i);
    }

    public final int e(int i, int i2) {
        int i3 = i & i2;
        if (i3 < i2) {
            return i3;
        }
        int i4 = 0;
        while (true) {
            byte readByte = this.b.readByte();
            byte[] bArr = ka3.a;
            int i5 = readByte & 255;
            if ((readByte & 128) == 0) {
                return i2 + (i5 << i4);
            }
            i2 += (readByte & Byte.MAX_VALUE) << i4;
            i4 += 7;
        }
    }
}
