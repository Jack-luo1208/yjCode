package defpackage;

import android.util.StateSet;
import com.swmansion.worklets.networking.WorkletsWebSocket;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class rw0 {
    public final /* synthetic */ int a;
    public int b;
    public Object c;
    public Serializable d;
    public Serializable e;
    public Object f;
    public Object g;
    public Object h;
    public Object i;

    public rw0(int i) {
        this.a = i;
        switch (i) {
            case 1:
                break;
            default:
                this.d = "";
                this.e = "";
                this.b = -1;
                ArrayList arrayList = new ArrayList();
                this.h = arrayList;
                arrayList.add("");
                break;
        }
    }

    public rw0(vq2 vq2Var) {
        this.a = 1;
        d();
        a(StateSet.WILD_CARD, vq2Var);
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [java.io.Serializable, java.lang.Object, vq2[]] */
    /* JADX WARN: Type inference failed for: r3v0, types: [int[][], java.io.Serializable, java.lang.Object] */
    public void a(int[] iArr, vq2 vq2Var) {
        int i = this.b;
        if (i == 0 || iArr.length == 0) {
            this.c = vq2Var;
        }
        int[][] iArr2 = (int[][]) this.d;
        if (i >= iArr2.length) {
            int i2 = i + 10;
            ?? r3 = new int[i2][];
            System.arraycopy(iArr2, 0, r3, 0, i);
            this.d = r3;
            ?? r1 = new vq2[i2];
            System.arraycopy((vq2[]) this.e, 0, r1, 0, i);
            this.e = r1;
        }
        int[][] iArr3 = (int[][]) this.d;
        int i3 = this.b;
        iArr3[i3] = iArr;
        ((vq2[]) this.e)[i3] = vq2Var;
        this.b = i3 + 1;
    }

    public sw0 b() {
        ArrayList arrayList;
        String str = (String) this.c;
        if (str == null) {
            w82.r("scheme == null");
            return null;
        }
        String r = nb0.r(0, 0, 7, (String) this.d);
        String r2 = nb0.r(0, 0, 7, (String) this.e);
        String str2 = (String) this.f;
        if (str2 == null) {
            w82.r("host == null");
            return null;
        }
        int c = c();
        ArrayList arrayList2 = (ArrayList) this.h;
        ArrayList arrayList3 = new ArrayList(ws.T(arrayList2));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(nb0.r(0, 0, 7, (String) it.next()));
        }
        ArrayList<String> arrayList4 = (ArrayList) this.i;
        if (arrayList4 != null) {
            ArrayList arrayList5 = new ArrayList(ws.T(arrayList4));
            for (String str3 : arrayList4) {
                arrayList5.add(str3 != null ? nb0.r(0, 0, 3, str3) : null);
            }
            arrayList = arrayList5;
        } else {
            arrayList = null;
        }
        String str4 = (String) this.g;
        return new sw0(str, r, r2, str2, c, arrayList3, arrayList, str4 != null ? nb0.r(0, 0, 7, str4) : null, toString());
    }

    public int c() {
        int i = this.b;
        if (i != -1) {
            return i;
        }
        String str = (String) this.c;
        str.getClass();
        int hashCode = str.hashCode();
        if (hashCode == 3213448) {
            return str.equals("http") ? 80 : -1;
        }
        if (hashCode == 99617003 && str.equals("https")) {
            return WorkletsWebSocket.DEFAULT_TLS_PORT;
        }
        return -1;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.io.Serializable, vq2[]] */
    /* JADX WARN: Type inference failed for: r1v0, types: [int[][], java.io.Serializable] */
    public void d() {
        this.c = new vq2();
        this.d = new int[10][];
        this.e = new vq2[10];
    }

    /* JADX WARN: Code restructure failed: missing block: B:164:0x01eb, code lost:
    
        if (65535 < r8) goto L127;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x007d, code lost:
    
        if (r12 == ':') goto L43;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void e(defpackage.sw0 r18, java.lang.String r19) {
        /*
            Method dump skipped, instructions count: 810
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rw0.e(sw0, java.lang.String):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x00b8, code lost:
    
        if (r1 != r3) goto L43;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String toString() {
        /*
            Method dump skipped, instructions count: 274
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rw0.toString():java.lang.String");
    }
}
