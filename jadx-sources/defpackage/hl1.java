package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import io.github.expo.kolibri.binary.BinaryTag;
import java.lang.reflect.Method;
import java.util.Comparator;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.Pair;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class hl1 implements Comparator {
    public static final hl1 i = new hl1(0);
    public final /* synthetic */ int h;

    public /* synthetic */ hl1(int i2) {
        this.h = i2;
    }

    public static int a(k00 k00Var) {
        if (k00Var == null) {
            r40.a(36);
            throw null;
        }
        if (r40.m(k00Var, nq.k)) {
            return 8;
        }
        if (k00Var instanceof wv) {
            return 7;
        }
        if (k00Var instanceof r02) {
            return ((r02) k00Var).z() == null ? 6 : 5;
        }
        if (k00Var instanceof ms0) {
            return ((ms0) k00Var).z() == null ? 4 : 3;
        }
        if (k00Var instanceof rn1) {
            return 2;
        }
        return k00Var instanceof u50 ? 1 : 0;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        Integer valueOf;
        switch (this.h) {
            case 0:
                k00 k00Var = (k00) obj;
                k00 k00Var2 = (k00) obj2;
                int a = a(k00Var2) - a(k00Var);
                if (a != 0) {
                    valueOf = Integer.valueOf(a);
                } else {
                    nq nqVar = nq.k;
                    if (r40.m(k00Var, nqVar) && r40.m(k00Var2, nqVar)) {
                        valueOf = 0;
                    } else {
                        int compareTo = k00Var.getName().h.compareTo(k00Var2.getName().h);
                        valueOf = compareTo != 0 ? Integer.valueOf(compareTo) : null;
                    }
                }
                if (valueOf != null) {
                    return valueOf.intValue();
                }
                return 0;
            case 1:
                String str = (String) obj;
                String str2 = (String) obj2;
                str.getClass();
                str2.getClass();
                int min = Math.min(str.length(), str2.length());
                int i2 = 4;
                while (true) {
                    if (i2 >= min) {
                        int length = str.length();
                        int length2 = str2.length();
                        if (length == length2) {
                            return 0;
                        }
                        if (length >= length2) {
                            return 1;
                        }
                    } else {
                        char charAt = str.charAt(i2);
                        char charAt2 = str2.charAt(i2);
                        if (charAt == charAt2) {
                            i2++;
                        } else if (a21.o(charAt, charAt2) >= 0) {
                            return 1;
                        }
                    }
                }
                return -1;
            case 2:
                return ij.c(t40.g((rn1) obj).a.a, t40.g((rn1) obj2).a.a);
            case 3:
                WeakHashMap weakHashMap = tc3.a;
                float z = ((View) obj).getZ();
                float z2 = ((View) obj2).getZ();
                if (z > z2) {
                    return -1;
                }
                return z < z2 ? 1 : 0;
            case 4:
                long a2 = ((o10) obj).a();
                long a3 = ((o10) obj2).a();
                if (a2 < a3) {
                    return -1;
                }
                return a3 == a2 ? 0 : 1;
            case BinaryTag.DOUBLE /* 5 */:
                Map map = yn1.a;
                return ij.c(Integer.valueOf(yn1.a(((yv1) obj2).getClass().getCanonicalName())), Integer.valueOf(yn1.a(((yv1) obj).getClass().getCanonicalName())));
            case BinaryTag.LIST /* 6 */:
                bt0 bt0Var = (bt0) obj;
                bt0 bt0Var2 = (bt0) obj2;
                RecyclerView recyclerView = bt0Var.d;
                if ((recyclerView == null) == (bt0Var2.d == null)) {
                    boolean z3 = bt0Var.a;
                    if (z3 == bt0Var2.a) {
                        int i3 = bt0Var2.b - bt0Var.b;
                        if (i3 != 0) {
                            return i3;
                        }
                        int i4 = bt0Var.c - bt0Var2.c;
                        if (i4 != 0) {
                            return i4;
                        }
                        return 0;
                    }
                    if (!z3) {
                        return 1;
                    }
                } else if (recyclerView == null) {
                    return 1;
                }
                return -1;
            case BinaryTag.MAP /* 7 */:
                return ij.c(((Method) obj).getName(), ((Method) obj2).getName());
            case 8:
                return ij.c(((h91) obj).getName(), ((h91) obj2).getName());
            case 9:
                gh2 gh2Var = i81.h;
                Integer b = v40.b((u40) obj, (u40) obj2);
                if (b != null) {
                    return b.intValue();
                }
                return 0;
            case 10:
                return ((tt2) obj).i - ((tt2) obj2).i;
            case 11:
                return ij.c((Integer) ((Pair) obj).h, (Integer) ((Pair) obj2).h);
            case 12:
                return ij.c((Integer) ((Pair) obj).h, (Integer) ((Pair) obj2).h);
            case 13:
                Map map2 = yn1.a;
                return ij.c(Integer.valueOf(yn1.a(((yv1) obj2).getClass().getCanonicalName())), Integer.valueOf(yn1.a(((yv1) obj).getClass().getCanonicalName())));
            default:
                return ((View) obj).getTop() - ((View) obj2).getTop();
        }
    }
}
