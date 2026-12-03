package defpackage;

import android.graphics.Typeface;
import android.graphics.fonts.Font;
import java.io.File;
import java.io.FileInputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class en0 implements fn0 {
    public final File a;

    public en0(File file) {
        this.a = file;
    }

    @Override // defpackage.fn0
    public final Typeface a() {
        Typeface createFromFile = Typeface.createFromFile(this.a);
        createFromFile.getClass();
        return createFromFile;
    }

    @Override // defpackage.fn0
    public final Font.Builder b() {
        sa2.A();
        return n90.j(this.a);
    }

    @Override // defpackage.fn0
    public final ByteBuffer c() {
        FileInputStream fileInputStream = new FileInputStream(this.a);
        try {
            MappedByteBuffer map = fileInputStream.getChannel().map(FileChannel.MapMode.READ_ONLY, 0L, fileInputStream.getChannel().size());
            fileInputStream.close();
            int[] iArr = hn0.a;
            map.getClass();
            ByteBuffer order = map.duplicate().order(ByteOrder.BIG_ENDIAN);
            if (order.limit() >= 12) {
                try {
                    if (hn0.a(order) != null) {
                        return map;
                    }
                } catch (IndexOutOfBoundsException unused) {
                    return map;
                }
            }
            return null;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                wu1.h(fileInputStream, th);
                throw th2;
            }
        }
    }
}
