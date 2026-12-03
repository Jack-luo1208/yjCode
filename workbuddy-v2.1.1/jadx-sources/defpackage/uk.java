package defpackage;

import java.io.InputStream;
import java.nio.channels.ReadableByteChannel;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public interface uk extends vt2, ReadableByteChannel {
    void A(long j);

    void G(ik ikVar, long j);

    long H();

    String I(Charset charset);

    ik c();

    InputStream e();

    nl i(long j);

    boolean l(long j);

    String o();

    byte[] p();

    boolean q();

    byte readByte();

    void readFully(byte[] bArr);

    int readInt();

    long readLong();

    short readShort();

    void skip(long j);

    String v(long j);

    int x(bv1 bv1Var);
}
