package defpackage;

import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.swmansion.worklets.networking.WorkletsWebSocket;
import io.github.expo.kolibri.binary.StringScratchKt;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class q22 extends gt0 {
    public static final q22 A;
    public static final q61 B = new q61(22);
    public final ol i;
    public int j;
    public List k;
    public boolean l;
    public int m;
    public q22 n;
    public int o;
    public int p;
    public int q;
    public int r;
    public int s;
    public q22 t;
    public int u;
    public q22 v;
    public int w;
    public int x;
    public byte y;
    public int z;

    static {
        q22 q22Var = new q22();
        A = q22Var;
        q22Var.q();
    }

    public q22() {
        this.y = (byte) -1;
        this.z = -1;
        this.i = ol.h;
    }

    public q22(ls lsVar, pg0 pg0Var) {
        this.y = (byte) -1;
        this.z = -1;
        q();
        ml mlVar = new ml();
        ms j = ms.j(mlVar, 1);
        boolean z = false;
        boolean z2 = false;
        while (!z) {
            try {
                try {
                    int n = lsVar.n();
                    q61 q61Var = B;
                    p22 p22Var = null;
                    switch (n) {
                        case 0:
                            break;
                        case 8:
                            this.j |= StringScratchKt.MAX_RETAINED_STRING_UNITS;
                            this.x = lsVar.k();
                            continue;
                        case 18:
                            if (!z2) {
                                this.k = new ArrayList();
                                z2 = true;
                            }
                            this.k.add(lsVar.g(o22.p, pg0Var));
                            continue;
                        case 24:
                            this.j |= 1;
                            this.l = lsVar.l() != 0;
                            continue;
                        case IntBufferBatchMountItem.INSTRUCTION_UPDATE_PROPS /* 32 */:
                            this.j |= 2;
                            this.m = lsVar.k();
                            continue;
                        case 42:
                            if ((this.j & 4) == 4) {
                                q22 q22Var = this.n;
                                q22Var.getClass();
                                p22Var = r(q22Var);
                            }
                            q22 q22Var2 = (q22) lsVar.g(q61Var, pg0Var);
                            this.n = q22Var2;
                            if (p22Var != null) {
                                p22Var.i(q22Var2);
                                this.n = p22Var.g();
                            }
                            this.j |= 4;
                            continue;
                        case 48:
                            this.j |= 16;
                            this.p = lsVar.k();
                            continue;
                        case 56:
                            this.j |= 32;
                            this.q = lsVar.k();
                            continue;
                        case IntBufferBatchMountItem.INSTRUCTION_UPDATE_STATE /* 64 */:
                            this.j |= 8;
                            this.o = lsVar.k();
                            continue;
                        case 72:
                            this.j |= 64;
                            this.r = lsVar.k();
                            continue;
                        case 82:
                            if ((this.j & 256) == 256) {
                                q22 q22Var3 = this.t;
                                q22Var3.getClass();
                                p22Var = r(q22Var3);
                            }
                            q22 q22Var4 = (q22) lsVar.g(q61Var, pg0Var);
                            this.t = q22Var4;
                            if (p22Var != null) {
                                p22Var.i(q22Var4);
                                this.t = p22Var.g();
                            }
                            this.j |= 256;
                            continue;
                        case 88:
                            this.j |= 512;
                            this.u = lsVar.k();
                            continue;
                        case 96:
                            this.j |= 128;
                            this.s = lsVar.k();
                            continue;
                        case 106:
                            if ((this.j & IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET) == 1024) {
                                q22 q22Var5 = this.v;
                                q22Var5.getClass();
                                p22Var = r(q22Var5);
                            }
                            q22 q22Var6 = (q22) lsVar.g(q61Var, pg0Var);
                            this.v = q22Var6;
                            if (p22Var != null) {
                                p22Var.i(q22Var6);
                                this.v = p22Var.g();
                            }
                            this.j |= IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET;
                            continue;
                        case WorkletsWebSocket.RSV_BITS /* 112 */:
                            this.j |= 2048;
                            this.w = lsVar.k();
                            continue;
                        default:
                            if (!n(lsVar, j, pg0Var, n)) {
                                break;
                            } else {
                                break;
                            }
                    }
                    z = true;
                } catch (Throwable th) {
                    if (z2) {
                        this.k = Collections.unmodifiableList(this.k);
                    }
                    try {
                        j.k();
                    } catch (IOException unused) {
                    } catch (Throwable th2) {
                        this.i = mlVar.m();
                        throw th2;
                    }
                    this.i = mlVar.m();
                    m();
                    throw th;
                }
            } catch (j21 e) {
                e.h = this;
                throw e;
            } catch (IOException e2) {
                j21 j21Var = new j21(e2.getMessage());
                j21Var.h = this;
                throw j21Var;
            }
        }
        if (z2) {
            this.k = Collections.unmodifiableList(this.k);
        }
        try {
            j.k();
        } catch (IOException unused2) {
        } catch (Throwable th3) {
            this.i = mlVar.m();
            throw th3;
        }
        this.i = mlVar.m();
        m();
    }

    public q22(p22 p22Var) {
        super(p22Var);
        this.y = (byte) -1;
        this.z = -1;
        this.i = p22Var.h;
    }

    public static p22 r(q22 q22Var) {
        p22 h = p22.h();
        h.i(q22Var);
        return h;
    }

    @Override // defpackage.en1
    public final j0 a() {
        return A;
    }

    @Override // defpackage.en1
    public final boolean b() {
        byte b = this.y;
        if (b == 1) {
            return true;
        }
        if (b == 0) {
            return false;
        }
        for (int i = 0; i < this.k.size(); i++) {
            if (!((o22) this.k.get(i)).b()) {
                this.y = (byte) 0;
                return false;
            }
        }
        if ((this.j & 4) == 4 && !this.n.b()) {
            this.y = (byte) 0;
            return false;
        }
        if ((this.j & 256) == 256 && !this.t.b()) {
            this.y = (byte) 0;
            return false;
        }
        if ((this.j & IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET) == 1024 && !this.v.b()) {
            this.y = (byte) 0;
            return false;
        }
        if (i()) {
            this.y = (byte) 1;
            return true;
        }
        this.y = (byte) 0;
        return false;
    }

    @Override // defpackage.j0
    public final int c() {
        int i = this.z;
        if (i != -1) {
            return i;
        }
        int b = (this.j & StringScratchKt.MAX_RETAINED_STRING_UNITS) == 4096 ? ms.b(1, this.x) : 0;
        for (int i2 = 0; i2 < this.k.size(); i2++) {
            b += ms.d(2, (j0) this.k.get(i2));
        }
        if ((this.j & 1) == 1) {
            b += ms.h(3) + 1;
        }
        if ((this.j & 2) == 2) {
            b += ms.b(4, this.m);
        }
        if ((this.j & 4) == 4) {
            b += ms.d(5, this.n);
        }
        if ((this.j & 16) == 16) {
            b += ms.b(6, this.p);
        }
        if ((this.j & 32) == 32) {
            b += ms.b(7, this.q);
        }
        if ((this.j & 8) == 8) {
            b += ms.b(8, this.o);
        }
        if ((this.j & 64) == 64) {
            b += ms.b(9, this.r);
        }
        if ((this.j & 256) == 256) {
            b += ms.d(10, this.t);
        }
        if ((this.j & 512) == 512) {
            b += ms.b(11, this.u);
        }
        if ((this.j & 128) == 128) {
            b += ms.b(12, this.s);
        }
        if ((this.j & IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET) == 1024) {
            b += ms.d(13, this.v);
        }
        if ((this.j & 2048) == 2048) {
            b += ms.b(14, this.w);
        }
        int size = this.i.size() + j() + b;
        this.z = size;
        return size;
    }

    @Override // defpackage.j0
    public final et0 d() {
        return p22.h();
    }

    @Override // defpackage.j0
    public final void f(ms msVar) {
        c();
        jp0 jp0Var = new jp0(this);
        if ((this.j & StringScratchKt.MAX_RETAINED_STRING_UNITS) == 4096) {
            msVar.m(1, this.x);
        }
        for (int i = 0; i < this.k.size(); i++) {
            msVar.o(2, (j0) this.k.get(i));
        }
        if ((this.j & 1) == 1) {
            boolean z = this.l;
            msVar.x(3, 0);
            msVar.q(z ? 1 : 0);
        }
        if ((this.j & 2) == 2) {
            msVar.m(4, this.m);
        }
        if ((this.j & 4) == 4) {
            msVar.o(5, this.n);
        }
        if ((this.j & 16) == 16) {
            msVar.m(6, this.p);
        }
        if ((this.j & 32) == 32) {
            msVar.m(7, this.q);
        }
        if ((this.j & 8) == 8) {
            msVar.m(8, this.o);
        }
        if ((this.j & 64) == 64) {
            msVar.m(9, this.r);
        }
        if ((this.j & 256) == 256) {
            msVar.o(10, this.t);
        }
        if ((this.j & 512) == 512) {
            msVar.m(11, this.u);
        }
        if ((this.j & 128) == 128) {
            msVar.m(12, this.s);
        }
        if ((this.j & IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET) == 1024) {
            msVar.o(13, this.v);
        }
        if ((this.j & 2048) == 2048) {
            msVar.m(14, this.w);
        }
        jp0Var.a1(WorkletsWebSocket.HTTP_OK, msVar);
        msVar.r(this.i);
    }

    public final boolean p() {
        return (this.j & 16) == 16;
    }

    public final void q() {
        this.k = Collections.EMPTY_LIST;
        this.l = false;
        this.m = 0;
        q22 q22Var = A;
        this.n = q22Var;
        this.o = 0;
        this.p = 0;
        this.q = 0;
        this.r = 0;
        this.s = 0;
        this.t = q22Var;
        this.u = 0;
        this.v = q22Var;
        this.w = 0;
        this.x = 0;
    }

    @Override // defpackage.j0
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public final p22 e() {
        return r(this);
    }
}
