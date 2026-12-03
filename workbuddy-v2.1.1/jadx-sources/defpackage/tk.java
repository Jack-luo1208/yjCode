package defpackage;

import java.io.OutputStream;
import java.nio.channels.WritableByteChannel;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public interface tk extends rs2, WritableByteChannel {
    tk B(String str);

    tk C(long j);

    OutputStream E();

    ik c();

    @Override // defpackage.rs2, java.io.Flushable
    void flush();

    tk g(nl nlVar);

    tk h(long j);

    tk k();

    long s(vt2 vt2Var);

    tk t();

    tk write(byte[] bArr);

    tk write(byte[] bArr, int i, int i2);

    tk writeByte(int i);

    tk writeInt(int i);

    tk writeShort(int i);
}
