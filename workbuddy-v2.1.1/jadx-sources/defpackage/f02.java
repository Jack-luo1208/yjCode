package defpackage;

import java.io.IOException;
import java.io.InputStream;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class f02 {
    public boolean g;
    public final mt0 h;
    public int c = 0;
    public int b = 0;
    public int d = 0;
    public int f = 0;
    public int e = 0;
    public int a = 0;

    public f02(mt0 mt0Var) {
        this.h = mt0Var;
    }

    public final boolean a(iy1 iy1Var) {
        int read;
        int i = this.e;
        while (this.a != 6 && (read = iy1Var.read()) != -1) {
            try {
                int i2 = this.c;
                this.c = i2 + 1;
                if (this.g) {
                    this.a = 6;
                    this.g = false;
                    return false;
                }
                int i3 = this.a;
                if (i3 != 0) {
                    if (i3 != 1) {
                        if (i3 != 2) {
                            if (i3 != 3) {
                                if (i3 == 4) {
                                    this.a = 5;
                                } else if (i3 != 5) {
                                    aq1.p(false);
                                } else {
                                    int i4 = ((this.b << 8) + read) - 2;
                                    ij.c0(iy1Var, i4);
                                    this.c += i4;
                                    this.a = 2;
                                }
                            } else if (read == 255) {
                                this.a = 3;
                            } else if (read == 0) {
                                this.a = 2;
                            } else if (read == 217) {
                                this.g = true;
                                int i5 = i2 - 1;
                                int i6 = this.d;
                                if (i6 > 0) {
                                    this.f = i5;
                                }
                                this.d = i6 + 1;
                                this.e = i6;
                                this.a = 2;
                            } else {
                                if (read == 218) {
                                    int i7 = i2 - 1;
                                    int i8 = this.d;
                                    if (i8 > 0) {
                                        this.f = i7;
                                    }
                                    this.d = i8 + 1;
                                    this.e = i8;
                                }
                                if (read != 1 && ((read < 208 || read > 215) && read != 217 && read != 216)) {
                                    this.a = 4;
                                }
                                this.a = 2;
                            }
                        } else if (read == 255) {
                            this.a = 3;
                        }
                    } else if (read == 216) {
                        this.a = 2;
                    } else {
                        this.a = 6;
                    }
                } else if (read == 255) {
                    this.a = 1;
                } else {
                    this.a = 6;
                }
                this.b = read;
            } catch (IOException e) {
                zk2.B(e);
                throw null;
            }
        }
        return (this.a == 6 || this.e == i) ? false : true;
    }

    public final boolean b(ed0 ed0Var) {
        if (this.a == 6 || ed0Var.u() <= this.c) {
            return false;
        }
        InputStream r = ed0Var.r();
        r.getClass();
        mt0 mt0Var = this.h;
        iy1 iy1Var = new iy1(r, (byte[]) mt0Var.get(16384), mt0Var);
        try {
            try {
                ij.c0(iy1Var, this.c);
                return a(iy1Var);
            } catch (IOException e) {
                zk2.B(e);
                throw null;
            }
        } finally {
            ks.a(iy1Var);
        }
    }
}
