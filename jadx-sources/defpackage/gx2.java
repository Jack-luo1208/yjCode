package defpackage;

import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.io.InputStream;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class gx2 {
    public int A;
    public int B;
    public int C;
    public int D;
    public int E;
    public int F;
    public byte[] G;
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public int N;
    public int O;
    public int T;
    public int U;
    public int V;
    public int W;
    public int X;
    public byte[] Y;
    public int b;
    public byte[] d;
    public int g;
    public boolean h;
    public boolean i;
    public boolean j;
    public int v;
    public int w;
    public int x;
    public byte[] y;
    public byte[] z;
    public int a = 0;
    public final oh c = new oh();
    public final int[] e = new int[3240];
    public final int[] f = new int[3240];
    public final i9 k = new i9(3);
    public final i9 l = new i9(3);
    public final i9 m = new i9(3);
    public final int[] n = new int[3];
    public final int[] o = new int[3];
    public final int[] p = new int[6];
    public final int[] q = {16, 15, 11, 4};
    public int r = 0;
    public int s = 0;
    public int t = 0;
    public boolean u = false;
    public int P = 0;
    public long Q = 0;
    public final byte[] R = new byte[0];
    public int S = 0;

    public static void a(gx2 gx2Var, InputStream inputStream) {
        int i;
        int i2 = gx2Var.a;
        oh ohVar = gx2Var.c;
        if (i2 != 0) {
            w82.r("State MUST be uninitialized");
            return;
        }
        if (ohVar.d != null) {
            w82.r("Bit reader already has associated input stream");
            return;
        }
        jp0 jp0Var = ohVar.c;
        byte[] bArr = ohVar.a;
        int[] iArr = ohVar.b;
        jp0Var.i = bArr;
        jp0Var.j = iArr;
        ohVar.d = inputStream;
        ohVar.f = 0L;
        ohVar.g = 64;
        ohVar.h = IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET;
        ohVar.e = false;
        oh.e(ohVar);
        oh.a(ohVar, false);
        oh.b(ohVar);
        oh.b(ohVar);
        if (oh.d(ohVar, 1) == 0) {
            i = 16;
        } else {
            int d = oh.d(ohVar, 3);
            i = 17;
            if (d != 0) {
                i = 17 + d;
            } else {
                int d2 = oh.d(ohVar, 3);
                if (d2 != 0) {
                    i = d2 + 8;
                }
            }
        }
        if (i == 9) {
            w82.n("Invalid 'windowBits' code");
            return;
        }
        int i3 = 1 << i;
        gx2Var.O = i3;
        gx2Var.N = i3 - 16;
        gx2Var.a = 1;
    }
}
