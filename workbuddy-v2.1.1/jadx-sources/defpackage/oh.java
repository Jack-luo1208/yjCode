package defpackage;

import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.io.InputStream;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class oh {
    public InputStream d;
    public boolean e;
    public long f;
    public int g;
    public int h;
    public final byte[] a = new byte[4160];
    public final int[] b = new int[1040];
    public final jp0 c = new jp0(7, false);
    public int i = 0;

    public static void a(oh ohVar, boolean z) {
        if (ohVar.e) {
            int i = ((ohVar.h << 2) + ((ohVar.g + 7) >> 3)) - 8;
            int i2 = ohVar.i;
            if (i > i2) {
                w82.n("Read after end");
            } else {
                if (!z || i == i2) {
                    return;
                }
                w82.n("Unused bytes after end");
            }
        }
    }

    public static void b(oh ohVar) {
        int i = ohVar.g;
        if (i >= 32) {
            int[] iArr = ohVar.b;
            ohVar.h = ohVar.h + 1;
            ohVar.f = (iArr[r3] << 32) | (ohVar.f >>> 32);
            ohVar.g = i - 32;
        }
    }

    public static int c(oh ohVar) {
        return (ohVar.e ? (ohVar.i + 3) >> 2 : IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET) - ohVar.h;
    }

    public static int d(oh ohVar, int i) {
        b(ohVar);
        long j = ohVar.f;
        int i2 = ohVar.g;
        int i3 = ((int) (j >>> i2)) & ((1 << i) - 1);
        ohVar.g = i2 + i;
        return i3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0034, code lost:
    
        r7.e = true;
        r7.i = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0039, code lost:
    
        r2 = r2 + 3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void e(defpackage.oh r7) {
        /*
            int r0 = r7.h
            byte[] r1 = r7.a
            r2 = 1015(0x3f7, float:1.422E-42)
            if (r0 > r2) goto La
            goto L7b
        La:
            boolean r2 = r7.e
            if (r2 == 0) goto L1c
            int r7 = c(r7)
            r0 = -2
            if (r7 < r0) goto L16
            goto L7b
        L16:
            java.lang.String r7 = "No more input"
            defpackage.w82.n(r7)
            return
        L1c:
            int r0 = r0 << 2
            int r2 = 4096 - r0
            r3 = 0
            java.lang.System.arraycopy(r1, r0, r1, r3, r2)
            r7.h = r3
        L26:
            r0 = 4096(0x1000, float:5.74E-42)
            if (r2 >= r0) goto L47
            java.io.InputStream r0 = r7.d     // Catch: java.io.IOException -> L3e
            int r4 = 4096 - r2
            int r0 = r0.read(r1, r2, r4)     // Catch: java.io.IOException -> L3e
            if (r0 > 0) goto L3c
            r0 = 1
            r7.e = r0     // Catch: java.io.IOException -> L3e
            r7.i = r2     // Catch: java.io.IOException -> L3e
            int r2 = r2 + 3
            goto L47
        L3c:
            int r2 = r2 + r0
            goto L26
        L3e:
            r7 = move-exception
            bk r0 = new bk
            java.lang.String r1 = "Failed to read input"
            r0.<init>(r1, r7)
            throw r0
        L47:
            jp0 r7 = r7.c
            int r0 = r2 >> 2
        L4b:
            if (r3 >= r0) goto L7b
            java.lang.Object r1 = r7.j
            int[] r1 = (int[]) r1
            java.lang.Object r2 = r7.i
            byte[] r2 = (byte[]) r2
            int r4 = r3 * 4
            r5 = r2[r4]
            r5 = r5 & 255(0xff, float:3.57E-43)
            int r6 = r4 + 1
            r6 = r2[r6]
            r6 = r6 & 255(0xff, float:3.57E-43)
            int r6 = r6 << 8
            r5 = r5 | r6
            int r6 = r4 + 2
            r6 = r2[r6]
            r6 = r6 & 255(0xff, float:3.57E-43)
            int r6 = r6 << 16
            r5 = r5 | r6
            int r4 = r4 + 3
            r2 = r2[r4]
            r2 = r2 & 255(0xff, float:3.57E-43)
            int r2 = r2 << 24
            r2 = r2 | r5
            r1[r3] = r2
            int r3 = r3 + 1
            goto L4b
        L7b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oh.e(oh):void");
    }
}
