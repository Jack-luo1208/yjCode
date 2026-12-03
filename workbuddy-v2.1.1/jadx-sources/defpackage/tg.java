package defpackage;

import io.github.expo.modules.v2.jsi.AttachedRuntime;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class tg {
    public final int[] a;
    public final int b;
    public final int c;
    public final int d;
    public final List e;

    public tg(int... iArr) {
        List list;
        this.a = iArr;
        Integer q0 = mc.q0(iArr, 0);
        this.b = q0 != null ? q0.intValue() : -1;
        Integer q02 = mc.q0(iArr, 1);
        this.c = q02 != null ? q02.intValue() : -1;
        Integer q03 = mc.q0(iArr, 2);
        this.d = q03 != null ? q03.intValue() : -1;
        if (iArr.length <= 3) {
            list = zc0.h;
        } else {
            if (iArr.length > 1024) {
                throw new IllegalArgumentException("BinaryVersion with length more than 1024 are not supported. Provided length " + iArr.length + '.');
            }
            list = us.G0(new g0(new nc(iArr), 3, iArr.length));
        }
        this.e = list;
    }

    public final boolean a(int i, int i2, int i3) {
        int i4 = this.b;
        if (i4 > i) {
            return true;
        }
        if (i4 < i) {
            return false;
        }
        int i5 = this.c;
        if (i5 > i2) {
            return true;
        }
        return i5 >= i2 && this.d >= i3;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !getClass().equals(obj.getClass())) {
            return false;
        }
        tg tgVar = (tg) obj;
        return this.b == tgVar.b && this.c == tgVar.c && this.d == tgVar.d && a21.h(this.e, tgVar.e);
    }

    public final int hashCode() {
        int i = this.b;
        int i2 = (i * 31) + this.c + i;
        int i3 = (i2 * 31) + this.d + i2;
        return this.e.hashCode() + (i3 * 31) + i3;
    }

    public final String toString() {
        ArrayList arrayList = new ArrayList();
        for (int i : this.a) {
            if (i == -1) {
                break;
            }
            arrayList.add(Integer.valueOf(i));
        }
        return arrayList.isEmpty() ? AttachedRuntime.DEFAULT_ENGINE_NAME : us.o0(arrayList, ".", null, null, null, 62);
    }
}
