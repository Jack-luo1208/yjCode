package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes.dex */
public abstract class yx2 extends gy2 {
    public static boolean E0(CharSequence charSequence, char c) {
        charSequence.getClass();
        return J0(charSequence, c, 0, 2) >= 0;
    }

    public static boolean F0(CharSequence charSequence, String str) {
        charSequence.getClass();
        return K0(charSequence, str, 0, 2) >= 0;
    }

    public static String G0(int i, String str) {
        str.getClass();
        if (i < 0) {
            ya.f(st2.g("Requested character count ", i, " is less than zero."));
            return null;
        }
        int length = str.length() - i;
        if (length < 0) {
            length = 0;
        }
        return e1(length, str);
    }

    public static boolean H0(String str, char c) {
        return str.length() > 0 && pa3.v(str.charAt(str.length() - 1), c, false);
    }

    public static final int I0(CharSequence charSequence, String str, int i, boolean z) {
        charSequence.getClass();
        str.getClass();
        if (!z && (charSequence instanceof String)) {
            return ((String) charSequence).indexOf(str, i);
        }
        int length = charSequence.length();
        if (i < 0) {
            i = 0;
        }
        int length2 = charSequence.length();
        if (length > length2) {
            length = length2;
        }
        z01 z01Var = new z01(i, length, 1);
        boolean z2 = charSequence instanceof String;
        int i2 = z01Var.j;
        int i3 = z01Var.i;
        int i4 = z01Var.h;
        if (!z2 || !(str instanceof String)) {
            boolean z3 = z;
            if ((i2 > 0 && i4 <= i3) || (i2 < 0 && i3 <= i4)) {
                while (true) {
                    CharSequence charSequence2 = charSequence;
                    boolean z4 = z3;
                    int i5 = i4;
                    if (!R0(str, 0, charSequence2, i5, str.length(), z4)) {
                        if (i5 == i3) {
                            break;
                        }
                        i4 = i5 + i2;
                        charSequence = charSequence2;
                        z3 = z4;
                    } else {
                        return i5;
                    }
                }
            }
        } else if ((i2 > 0 && i4 <= i3) || (i2 < 0 && i3 <= i4)) {
            int i6 = i4;
            while (true) {
                String str2 = str;
                boolean z5 = z;
                if (!gy2.y0(0, i6, str.length(), str2, (String) charSequence, z5)) {
                    if (i6 == i3) {
                        break;
                    }
                    i6 += i2;
                    str = str2;
                    z = z5;
                } else {
                    return i6;
                }
            }
        }
        return -1;
    }

    public static int J0(CharSequence charSequence, char c, int i, int i2) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        charSequence.getClass();
        return !(charSequence instanceof String) ? L0(charSequence, new char[]{c}, i, false) : ((String) charSequence).indexOf(c, i);
    }

    public static /* synthetic */ int K0(CharSequence charSequence, String str, int i, int i2) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return I0(charSequence, str, i, false);
    }

    public static final int L0(CharSequence charSequence, char[] cArr, int i, boolean z) {
        charSequence.getClass();
        if (!z && cArr.length == 1 && (charSequence instanceof String)) {
            return ((String) charSequence).indexOf(mc.w0(cArr), i);
        }
        if (i < 0) {
            i = 0;
        }
        int length = charSequence.length() - 1;
        if (i > length) {
            return -1;
        }
        while (true) {
            char charAt = charSequence.charAt(i);
            for (char c : cArr) {
                if (pa3.v(c, charAt, z)) {
                    return i;
                }
            }
            if (i == length) {
                return -1;
            }
            i++;
        }
    }

    public static boolean M0(String str) {
        str.getClass();
        for (int i = 0; i < str.length(); i++) {
            if (!pa3.U(str.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    public static int N0(int i, int i2, String str, String str2) {
        if ((i2 & 2) != 0) {
            str.getClass();
            i = str.length() - 1;
        }
        str.getClass();
        str2.getClass();
        return str.lastIndexOf(str2, i);
    }

    public static int O0(String str, char c, int i, int i2) {
        if ((i2 & 2) != 0) {
            str.getClass();
            i = str.length() - 1;
        }
        str.getClass();
        return str.lastIndexOf(c, i);
    }

    public static final List P0(String str) {
        dg1 dg1Var = new dg1(str);
        if (!dg1Var.hasNext()) {
            return zc0.h;
        }
        Object next = dg1Var.next();
        if (!dg1Var.hasNext()) {
            return zk2.w(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (dg1Var.hasNext()) {
            arrayList.add(dg1Var.next());
        }
        return arrayList;
    }

    public static String Q0(int i, String str) {
        CharSequence charSequence;
        str.getClass();
        if (i < 0) {
            ya.i(st2.g("Desired length ", i, " is less than zero."));
            return null;
        }
        if (i <= str.length()) {
            charSequence = str.subSequence(0, str.length());
        } else {
            StringBuilder sb = new StringBuilder(i);
            int length = i - str.length();
            int i2 = 1;
            if (1 <= length) {
                while (true) {
                    sb.append('0');
                    if (i2 == length) {
                        break;
                    }
                    i2++;
                }
            }
            sb.append((CharSequence) str);
            charSequence = sb;
        }
        return charSequence.toString();
    }

    public static final boolean R0(CharSequence charSequence, int i, CharSequence charSequence2, int i2, int i3, boolean z) {
        charSequence.getClass();
        charSequence2.getClass();
        if (i2 < 0 || i < 0 || i > charSequence.length() - i3 || i2 > charSequence2.length() - i3) {
            return false;
        }
        for (int i4 = 0; i4 < i3; i4++) {
            if (!pa3.v(charSequence.charAt(i + i4), charSequence2.charAt(i2 + i4), z)) {
                return false;
            }
        }
        return true;
    }

    public static String S0(String str, String str2) {
        str.getClass();
        return gy2.D0(str, str2, false) ? str.substring(str2.length()) : str;
    }

    public static String T0(String str, String str2) {
        str.getClass();
        return str.endsWith(str2) ? str.substring(0, str.length() - str2.length()) : str;
    }

    public static String U0(String str, String str2, String str3) {
        return (str.length() >= str3.length() + str2.length() && gy2.D0(str, str2, false) && str.endsWith(str3)) ? str.substring(str2.length(), str.length() - str3.length()) : str;
    }

    public static final void V0(int i) {
        if (i >= 0) {
            return;
        }
        ya.f(jv1.d(i, "Limit must be non-negative, but was "));
    }

    public static final List W0(CharSequence charSequence, String str, int i) {
        V0(i);
        int I0 = I0(charSequence, str, 0, false);
        if (I0 == -1 || i == 1) {
            return zk2.w(charSequence.toString());
        }
        boolean z = i > 0;
        int i2 = 10;
        if (z && i <= 10) {
            i2 = i;
        }
        ArrayList arrayList = new ArrayList(i2);
        int i3 = 0;
        do {
            arrayList.add(charSequence.subSequence(i3, I0).toString());
            i3 = str.length() + I0;
            if (z && arrayList.size() == i - 1) {
                break;
            }
            I0 = I0(charSequence, str, i3, false);
        } while (I0 != -1);
        arrayList.add(charSequence.subSequence(i3, charSequence.length()).toString());
        return arrayList;
    }

    public static List X0(CharSequence charSequence, String[] strArr) {
        charSequence.getClass();
        if (strArr.length == 1) {
            String str = strArr[0];
            if (str.length() != 0) {
                return W0(charSequence, str, 0);
            }
        }
        V0(0);
        List asList = Arrays.asList(strArr);
        asList.getClass();
        u30<z01> u30Var = new u30(charSequence, 0, new wk0(5, asList));
        ArrayList arrayList = new ArrayList(ws.T(new oc(2, u30Var)));
        for (z01 z01Var : u30Var) {
            z01Var.getClass();
            arrayList.add(charSequence.subSequence(z01Var.h, z01Var.i + 1).toString());
        }
        return arrayList;
    }

    public static List Y0(String str, char[] cArr, int i) {
        int i2 = 4;
        int i3 = (i & 4) != 0 ? 0 : 3;
        str.getClass();
        if (cArr.length == 1) {
            return W0(str, String.valueOf(cArr[0]), i3);
        }
        V0(i3);
        u30<z01> u30Var = new u30(str, i3, new wk0(i2, cArr));
        ArrayList arrayList = new ArrayList(ws.T(new oc(2, u30Var)));
        for (z01 z01Var : u30Var) {
            z01Var.getClass();
            arrayList.add(str.subSequence(z01Var.h, z01Var.i + 1).toString());
        }
        return arrayList;
    }

    public static String Z0(String str) {
        int J0 = J0(str, '$', 0, 6);
        return J0 == -1 ? str : str.substring(J0 + 1, str.length());
    }

    public static String a1(String str, String str2) {
        int K0 = K0(str, str2, 0, 6);
        return K0 == -1 ? str : str.substring(str2.length() + K0, str.length());
    }

    public static String b1(String str, char c) {
        str.getClass();
        str.getClass();
        int O0 = O0(str, c, 0, 6);
        return O0 == -1 ? str : str.substring(O0 + 1, str.length());
    }

    public static String c1(String str, char c) {
        str.getClass();
        str.getClass();
        int J0 = J0(str, c, 0, 6);
        return J0 == -1 ? str : str.substring(0, J0);
    }

    public static String d1(String str, String str2) {
        str.getClass();
        str.getClass();
        int K0 = K0(str, str2, 0, 6);
        return K0 == -1 ? str : str.substring(0, K0);
    }

    public static String e1(int i, String str) {
        str.getClass();
        if (i < 0) {
            ya.f(st2.g("Requested character count ", i, " is less than zero."));
            return null;
        }
        int length = str.length();
        if (i > length) {
            i = length;
        }
        return str.substring(0, i);
    }

    public static CharSequence f1(String str) {
        str.getClass();
        int length = str.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean U = pa3.U(str.charAt(!z ? i : length));
            if (z) {
                if (!U) {
                    break;
                }
                length--;
            } else if (U) {
                i++;
            } else {
                z = true;
            }
        }
        return str.subSequence(i, length + 1);
    }

    public static String g1(String str, char... cArr) {
        CharSequence charSequence;
        int length = str.length() - 1;
        if (length >= 0) {
            while (true) {
                int i = length - 1;
                if (!mc.c0(cArr, str.charAt(length))) {
                    charSequence = str.subSequence(0, length + 1);
                    break;
                }
                if (i < 0) {
                    break;
                }
                length = i;
            }
        }
        charSequence = "";
        return charSequence.toString();
    }
}
