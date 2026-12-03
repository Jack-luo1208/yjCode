package defpackage;

import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class u11 extends sa3 {
    public static final Pattern p;
    public final double[] h;
    public final Object i;
    public final s11 j;
    public final String k;
    public final String l;
    public final String m;
    public sa3 n;
    public Object o;

    static {
        Pattern compile = Pattern.compile("[+-]?(\\d+\\.?\\d*|\\.\\d+)([eE][+-]?\\d+)?");
        compile.getClass();
        p = compile;
    }

    public u11(ReadableMap readableMap) {
        super(null);
        double[] dArr;
        double[] dArr2;
        int[] iArr;
        ReadableArray array = readableMap.getArray("inputRange");
        int i = 0;
        if (array != null) {
            int size = array.size();
            dArr = new double[size];
            for (int i2 = 0; i2 < size; i2++) {
                dArr[i2] = array.getDouble(i2);
            }
        } else {
            dArr = new double[0];
        }
        this.h = dArr;
        this.l = readableMap.getString("extrapolateLeft");
        this.m = readableMap.getString("extrapolateRight");
        ReadableArray array2 = readableMap.getArray("outputRange");
        if ("color".equals(readableMap.getString("outputType"))) {
            this.j = s11.i;
            if (array2 != null) {
                int size2 = array2.size();
                iArr = new int[size2];
                while (i < size2) {
                    iArr[i] = array2.getInt(i);
                    i++;
                }
            } else {
                iArr = new int[0];
            }
            this.i = iArr;
            return;
        }
        if ((array2 != null ? array2.getType(0) : null) != ReadableType.String) {
            s11 s11Var = s11.h;
            if (array2 != null && array2.size() > 0 && array2.getType(0) != ReadableType.Number) {
                wg0.g("InterpolationAnimatedNode", "Unsupported value type in interpolation outputRange: expected Number but got " + array2.getType(0) + ". This may indicate PlatformColor or other unsupported values are being used. Interpolation will not work correctly.");
                this.j = s11Var;
                this.i = new double[array2.size()];
                return;
            }
            this.j = s11Var;
            if (array2 != null) {
                int size3 = array2.size();
                dArr2 = new double[size3];
                while (i < size3) {
                    dArr2[i] = array2.getDouble(i);
                    i++;
                }
            } else {
                dArr2 = new double[0];
            }
            this.i = dArr2;
            return;
        }
        this.j = s11.j;
        int size4 = array2.size();
        double[][] dArr3 = new double[size4][];
        String string = array2.getString(0);
        string = string == null ? "" : string;
        Pattern pattern = p;
        Matcher matcher = pattern.matcher(string);
        ArrayList arrayList = new ArrayList();
        while (matcher.find()) {
            String group = matcher.group();
            group.getClass();
            arrayList.add(Double.valueOf(Double.parseDouble(group)));
        }
        int size5 = arrayList.size();
        double[] dArr4 = new double[size5];
        int size6 = arrayList.size();
        for (int i3 = 0; i3 < size6; i3++) {
            dArr4[i3] = ((Number) arrayList.get(i3)).doubleValue();
        }
        dArr3[0] = dArr4;
        for (int i4 = 1; i4 < size4; i4++) {
            double[] dArr5 = new double[size5];
            String string2 = array2.getString(i4);
            Matcher matcher2 = pattern.matcher(string2 == null ? "" : string2);
            for (int i5 = 0; matcher2.find() && i5 < size5; i5++) {
                String group2 = matcher2.group();
                group2.getClass();
                dArr5[i5] = Double.parseDouble(group2);
            }
            dArr3[i4] = dArr5;
        }
        this.i = dArr3;
        this.k = array2.getString(0);
    }

    @Override // defpackage.l5
    public final void a(l5 l5Var) {
        if (this.n != null) {
            w82.r("Parent already attached");
        } else if (l5Var instanceof sa3) {
            this.n = (sa3) l5Var;
        } else {
            ya.i("Parent is of an invalid type");
        }
    }

    @Override // defpackage.l5
    public final void b(l5 l5Var) {
        if (l5Var == this.n) {
            this.n = null;
        } else {
            ya.i("Invalid parent node provided");
        }
    }

    @Override // defpackage.sa3, defpackage.l5
    public final String c() {
        return "InterpolationAnimatedNode[" + this.d + "] super: " + super.c();
    }

    @Override // defpackage.l5
    public final void d() {
        String str;
        sa3 sa3Var = this.n;
        if (sa3Var != null) {
            double f = sa3Var.f();
            s11 s11Var = this.j;
            int i = s11Var == null ? -1 : t11.a[s11Var.ordinal()];
            Object obj = this.i;
            double[] dArr = this.h;
            if (i == 1) {
                obj.getClass();
                double[] dArr2 = (double[]) obj;
                dArr.getClass();
                int j = ks1.j(f, dArr);
                int i2 = j + 1;
                this.e = ks1.m(f, dArr[j], dArr[i2], dArr2[j], dArr2[i2], this.l, this.m);
                return;
            }
            if (i == 2) {
                obj.getClass();
                int[] iArr = (int[]) obj;
                dArr.getClass();
                int j2 = ks1.j(f, dArr);
                int i3 = iArr[j2];
                int i4 = j2 + 1;
                int i5 = iArr[i4];
                if (i3 != i5) {
                    double d = dArr[j2];
                    double d2 = dArr[i4];
                    if (d != d2) {
                        i3 = ot.b(i3, i5, (float) ((f - d) / (d2 - d)));
                    } else if (f > d) {
                        i3 = i5;
                    }
                }
                this.o = Integer.valueOf(i3);
                return;
            }
            if (i == 3 && (str = this.k) != null) {
                obj.getClass();
                double[][] dArr3 = (double[][]) obj;
                dArr.getClass();
                int j3 = ks1.j(f, dArr);
                StringBuffer stringBuffer = new StringBuffer(str.length());
                Matcher matcher = p.matcher(str);
                int i6 = 0;
                while (matcher.find()) {
                    double[] dArr4 = dArr3[j3];
                    if (i6 >= dArr4.length) {
                        break;
                    }
                    int i7 = j3 + 1;
                    StringBuffer stringBuffer2 = stringBuffer;
                    int i8 = i6;
                    double[][] dArr5 = dArr3;
                    double m = ks1.m(f, dArr[j3], dArr[i7], dArr4[i6], dArr3[i7][i6], this.l, this.m);
                    int i9 = (int) m;
                    matcher.appendReplacement(stringBuffer2, ((double) i9) == m ? String.valueOf(i9) : String.valueOf(m));
                    i6 = i8 + 1;
                    stringBuffer = stringBuffer2;
                    dArr3 = dArr5;
                }
                StringBuffer stringBuffer3 = stringBuffer;
                matcher.appendTail(stringBuffer3);
                String stringBuffer4 = stringBuffer3.toString();
                stringBuffer4.getClass();
                this.o = stringBuffer4;
            }
        }
    }

    @Override // defpackage.sa3
    public final Object e() {
        return this.o;
    }
}
