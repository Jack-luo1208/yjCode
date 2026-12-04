package defpackage;

import com.swmansion.worklets.networking.WorkletsWebSocket;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ab0 implements Comparable {
    public static final long i;
    public static final long j;
    public static final /* synthetic */ int k = 0;
    public final long h;

    static {
        int i2 = bb0.a;
        i = n20.z(4611686018427387903L);
        j = n20.z(-4611686018427387903L);
    }

    public /* synthetic */ ab0(long j2) {
        this.h = j2;
    }

    public static final long a(long j2, long j3) {
        long j4 = j3 / 1000000;
        long j5 = j2 + j4;
        if (-4611686018426L > j5 || j5 >= 4611686018427L) {
            return n20.z(a21.n(j5));
        }
        return n20.B((j5 * 1000000) + (j3 - (j4 * 1000000)));
    }

    public static final void b(StringBuilder sb, int i2, int i3, int i4, String str) {
        sb.append(i2);
        if (i3 != 0) {
            sb.append('.');
            String Q0 = yx2.Q0(i4, String.valueOf(i3));
            int i5 = -1;
            int length = Q0.length() - 1;
            if (length >= 0) {
                while (true) {
                    int i6 = length - 1;
                    if (Q0.charAt(length) != '0') {
                        i5 = length;
                        break;
                    } else if (i6 < 0) {
                        break;
                    } else {
                        length = i6;
                    }
                }
            }
            int i7 = i5 + 1;
            if (i7 < 3) {
                sb.append((CharSequence) Q0, 0, i7);
            } else {
                sb.append((CharSequence) Q0, 0, ((i5 + 3) / 3) * 3);
            }
        }
        sb.append(str);
    }

    public static int c(long j2, long j3) {
        long j4 = j2 ^ j3;
        if (j4 < 0 || (((int) j4) & 1) == 0) {
            return a21.p(j2, j3);
        }
        int i2 = (((int) j2) & 1) - (((int) j3) & 1);
        return j2 < 0 ? -i2 : i2;
    }

    public static final long d(long j2) {
        return ((((int) j2) & 1) != 1 || e(j2)) ? h(j2, cb0.MILLISECONDS) : j2 >> 1;
    }

    public static final boolean e(long j2) {
        return j2 == i || j2 == j;
    }

    public static final long f(long j2, long j3) {
        if (e(j2)) {
            if (!e(j3) || (j3 ^ j2) >= 0) {
                return j2;
            }
            ya.i("Summing infinite durations of different signs yields an undefined result.");
            return 0L;
        }
        if (e(j3)) {
            return j3;
        }
        int i2 = ((int) j2) & 1;
        if (i2 != (((int) j3) & 1)) {
            return i2 == 1 ? a(j2 >> 1, j3 >> 1) : a(j3 >> 1, j2 >> 1);
        }
        long j4 = (j2 >> 1) + (j3 >> 1);
        return i2 == 0 ? (-4611686018426999999L > j4 || j4 >= 4611686018427000000L) ? n20.z(j4 / 1000000) : n20.B(j4) : n20.A(j4);
    }

    public static final double g(long j2) {
        if (j2 == i) {
            return Double.POSITIVE_INFINITY;
        }
        if (j2 == j) {
            return Double.NEGATIVE_INFINITY;
        }
        return jo0.e(j2 >> 1, (((int) j2) & 1) == 0 ? cb0.NANOSECONDS : cb0.MILLISECONDS, cb0.SECONDS);
    }

    public static final long h(long j2, cb0 cb0Var) {
        if (j2 == i) {
            return Long.MAX_VALUE;
        }
        if (j2 == j) {
            return Long.MIN_VALUE;
        }
        return cb0Var.h.convert(j2 >> 1, ((((int) j2) & 1) == 0 ? cb0.NANOSECONDS : cb0.MILLISECONDS).h);
    }

    public static String i(long j2) {
        int i2;
        if (j2 == 0) {
            return "0s";
        }
        if (j2 == i) {
            return "Infinity";
        }
        if (j2 == j) {
            return "-Infinity";
        }
        int i3 = 0;
        boolean z = j2 < 0;
        StringBuilder sb = new StringBuilder();
        if (z) {
            sb.append('-');
        }
        if (j2 < 0) {
            j2 = j(j2);
        }
        long h = h(j2, cb0.DAYS);
        int h2 = e(j2) ? 0 : (int) (h(j2, cb0.HOURS) % 24);
        int h3 = e(j2) ? 0 : (int) (h(j2, cb0.MINUTES) % 60);
        int h4 = e(j2) ? 0 : (int) (h(j2, cb0.SECONDS) % 60);
        if (e(j2)) {
            i2 = 0;
        } else {
            i2 = (int) ((((int) j2) & 1) == 1 ? ((j2 >> 1) % 1000) * 1000000 : (j2 >> 1) % 1000000000);
        }
        boolean z2 = h != 0;
        boolean z3 = h2 != 0;
        boolean z4 = h3 != 0;
        boolean z5 = (h4 == 0 && i2 == 0) ? false : true;
        if (z2) {
            sb.append(h);
            sb.append('d');
            i3 = 1;
        }
        if (z3 || (z2 && (z4 || z5))) {
            int i4 = i3 + 1;
            if (i3 > 0) {
                sb.append(' ');
            }
            sb.append(h2);
            sb.append('h');
            i3 = i4;
        }
        if (z4 || (z5 && (z3 || z2))) {
            int i5 = i3 + 1;
            if (i3 > 0) {
                sb.append(' ');
            }
            sb.append(h3);
            sb.append('m');
            i3 = i5;
        }
        if (z5) {
            int i6 = i3 + 1;
            if (i3 > 0) {
                sb.append(' ');
            }
            if (h4 != 0 || z2 || z3 || z4) {
                b(sb, h4, i2, 9, "s");
            } else if (i2 >= 1000000) {
                b(sb, i2 / 1000000, i2 % 1000000, 6, "ms");
            } else if (i2 >= 1000) {
                b(sb, i2 / WorkletsWebSocket.CLOSE_NORMAL, i2 % WorkletsWebSocket.CLOSE_NORMAL, 3, "us");
            } else {
                sb.append(i2);
                sb.append("ns");
            }
            i3 = i6;
        }
        if (z && i3 > 1) {
            sb.insert(1, '(').append(')');
        }
        return sb.toString();
    }

    public static final long j(long j2) {
        long j3 = ((-(j2 >> 1)) << 1) + (((int) j2) & 1);
        int i2 = bb0.a;
        return j3;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return c(this.h, ((ab0) obj).h);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ab0) {
            return this.h == ((ab0) obj).h;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.h);
    }

    public final String toString() {
        return i(this.h);
    }
}
