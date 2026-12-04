package defpackage;

import com.swmansion.worklets.networking.WorkletsWebSocket;
import io.github.expo.kolibri.binary.BinaryTag;
import java.io.ByteArrayInputStream;
import java.io.IOException;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class q61 {
    public final /* synthetic */ int a;

    static {
        int i = pg0.b;
    }

    public /* synthetic */ q61(int i) {
        this.a = i;
    }

    public final j0 a(ByteArrayInputStream byteArrayInputStream, pg0 pg0Var) {
        j0 j0Var;
        try {
            int read = byteArrayInputStream.read();
            if (read == -1) {
                j0Var = null;
            } else {
                if ((read & 128) != 0) {
                    read &= 127;
                    int i = 7;
                    while (true) {
                        if (i >= 32) {
                            while (i < 64) {
                                int read2 = byteArrayInputStream.read();
                                if (read2 == -1) {
                                    throw j21.b();
                                }
                                if ((read2 & 128) != 0) {
                                    i += 7;
                                }
                            }
                            throw new j21("CodedInputStream encountered a malformed varint.");
                        }
                        int read3 = byteArrayInputStream.read();
                        if (read3 == -1) {
                            throw j21.b();
                        }
                        read |= (read3 & 127) << i;
                        if ((read3 & 128) == 0) {
                            break;
                        }
                        i += 7;
                    }
                }
                ls lsVar = new ls(new i0(byteArrayInputStream, read));
                j0Var = (j0) b(lsVar, pg0Var);
                try {
                    lsVar.a(0);
                } catch (j21 e) {
                    e.h = j0Var;
                    throw e;
                }
            }
            if (j0Var == null || j0Var.b()) {
                return j0Var;
            }
            j21 j21Var = new j21(new qf().getMessage());
            j21Var.h = j0Var;
            throw j21Var;
        } catch (IOException e2) {
            throw new j21(e2.getMessage());
        }
    }

    public final Object b(ls lsVar, pg0 pg0Var) {
        switch (this.a) {
            case 0:
                return new s61(lsVar);
            case 1:
                return new t61(lsVar);
            case 2:
                return new v61(lsVar, pg0Var);
            case 3:
                return new a71(lsVar, pg0Var);
            case 4:
                return new z61(lsVar);
            case BinaryTag.DOUBLE /* 5 */:
                return new f12(lsVar, pg0Var);
            case BinaryTag.LIST /* 6 */:
                return new d12(lsVar, pg0Var);
            case BinaryTag.MAP /* 7 */:
                return new c12(lsVar, pg0Var);
            case 8:
                return new i12(lsVar, pg0Var);
            case 9:
                return new j12(lsVar);
            case 10:
                return new l12(lsVar, pg0Var);
            case 11:
                return new n12(lsVar, pg0Var);
            case 12:
                return new r12(lsVar, pg0Var);
            case 13:
                return new t12(lsVar, pg0Var);
            case 14:
                return new w12(lsVar, pg0Var);
            case WorkletsWebSocket.OPCODE_MASK /* 15 */:
                return new y12(lsVar, pg0Var);
            case 16:
                return new c22(lsVar, pg0Var);
            case 17:
                return new e22(lsVar, pg0Var);
            case 18:
                return new g22(lsVar, pg0Var);
            case 19:
                return new k22(lsVar, pg0Var);
            case 20:
                return new j22(lsVar);
            case 21:
                return new l22(lsVar);
            case 22:
                return new q22(lsVar, pg0Var);
            case 23:
                return new o22(lsVar, pg0Var);
            case 24:
                return new s22(lsVar, pg0Var);
            case 25:
                return new v22(lsVar, pg0Var);
            case 26:
                return new w22(lsVar, pg0Var);
            case 27:
                return new y22(lsVar, pg0Var);
            case 28:
                return new c32(lsVar);
            default:
                return new d32(lsVar, pg0Var);
        }
    }
}
