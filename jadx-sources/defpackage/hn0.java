package defpackage;

import com.swmansion.worklets.networking.WorkletsWebSocket;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class hn0 {
    public static final int[] a = {WorkletsWebSocket.MAX_HANDSHAKE_BYTES, 1330926671};
    public static final z01 b = new z01(1, WorkletsWebSocket.CLOSE_NORMAL, 1);

    public static Integer a(ByteBuffer byteBuffer) {
        int i = byteBuffer.getInt(0);
        int i2 = 0;
        while (true) {
            if (i2 >= 2) {
                i2 = -1;
                break;
            }
            if (i == a[i2]) {
                break;
            }
            i2++;
        }
        if (i2 < 0) {
            return null;
        }
        int i3 = byteBuffer.getShort(4) & 65535;
        for (int i4 = 0; i4 < i3; i4++) {
            int i5 = i4 * 16;
            if (byteBuffer.getInt(i5 + 12) == 1719034226) {
                return Integer.valueOf(byteBuffer.getInt(i5 + 20));
            }
        }
        return null;
    }

    public static z01 b(ByteBuffer byteBuffer) {
        ByteBuffer order = byteBuffer.duplicate().order(ByteOrder.BIG_ENDIAN);
        try {
            order.getClass();
            Integer a2 = a(order);
            if (a2 == null) {
                return null;
            }
            int intValue = a2.intValue();
            int i = order.getShort(intValue + 4) & 65535;
            int i2 = order.getShort(intValue + 8) & 65535;
            int i3 = 65535 & order.getShort(intValue + 10);
            if (i3 < 20) {
                return null;
            }
            for (int i4 = 0; i4 < i2; i4++) {
                if (order.getInt((i4 * i3) + intValue + i) == 2003265652) {
                    int round = Math.round(order.getInt(r6 + 4) / 65536.0f);
                    int round2 = Math.round(order.getInt(r6 + 12) / 65536.0f);
                    z01 z01Var = new z01(round, round2, 1);
                    z01 z01Var2 = b;
                    int i5 = z01Var2.h;
                    int i6 = z01Var2.i;
                    if (round > i6 || i5 > round || round2 > i6 || i5 > round2 || round > round2) {
                        return null;
                    }
                    return z01Var;
                }
            }
            return null;
        } catch (IndexOutOfBoundsException unused) {
            return null;
        }
    }

    public static List c(z01 z01Var) {
        x01 Y = a21.Y(new z01(100, 900, 1), 100);
        ArrayList arrayList = new ArrayList(ws.T(Y));
        Iterator it = Y.iterator();
        while (true) {
            y01 y01Var = (y01) it;
            if (!y01Var.j) {
                return us.G0(us.J0(arrayList));
            }
            arrayList.add(Integer.valueOf(a21.m(y01Var.nextInt(), z01Var)));
        }
    }
}
