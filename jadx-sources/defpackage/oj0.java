package defpackage;

import android.net.Uri;
import com.swmansion.worklets.networking.WorkletsWebSocket;
import expo.modules.filesystem.FilePreviewOptions;
import expo.modules.filesystem.FileSystemFile;
import expo.modules.filesystem.FileSystemPath;
import expo.modules.filesystem.InfoOptions;
import expo.modules.filesystem.PickFileOptions;
import expo.modules.filesystem.RelocationOptions;
import expo.modules.filesystem.WriteOptions;
import expo.modules.kotlin.jni.NativeArrayBuffer;
import io.github.expo.kolibri.binary.BinaryTag;
import java.net.URI;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class oj0 implements jr0 {
    public final /* synthetic */ int h;
    public static final oj0 i = new oj0(0);
    public static final oj0 j = new oj0(1);
    public static final oj0 k = new oj0(2);
    public static final oj0 l = new oj0(3);
    public static final oj0 m = new oj0(4);
    public static final oj0 n = new oj0(5);
    public static final oj0 o = new oj0(6);
    public static final oj0 p = new oj0(7);
    public static final oj0 q = new oj0(8);
    public static final oj0 r = new oj0(9);
    public static final oj0 s = new oj0(10);
    public static final oj0 t = new oj0(11);
    public static final oj0 u = new oj0(12);
    public static final oj0 v = new oj0(13);
    public static final oj0 w = new oj0(14);
    public static final oj0 x = new oj0(15);
    public static final oj0 y = new oj0(16);
    public static final oj0 z = new oj0(17);
    public static final oj0 A = new oj0(18);
    public static final oj0 B = new oj0(19);
    public static final oj0 C = new oj0(20);
    public static final oj0 D = new oj0(21);
    public static final oj0 E = new oj0(22);
    public static final oj0 F = new oj0(23);
    public static final oj0 G = new oj0(24);
    public static final oj0 H = new oj0(25);
    public static final oj0 I = new oj0(26);
    public static final oj0 J = new oj0(27);
    public static final oj0 K = new oj0(28);
    public static final oj0 L = new oj0(29);

    public /* synthetic */ oj0(int i2) {
        this.h = i2;
    }

    @Override // defpackage.jr0
    public final Object invoke() {
        switch (this.h) {
            case 0:
                return ah2.b(String.class);
            case 1:
                return ah2.b(Uri.class);
            case 2:
                return ah2.b(PickFileOptions.class);
            case 3:
                return ah2.d(String.class);
            case 4:
                return ah2.d(URI.class);
            case BinaryTag.DOUBLE /* 5 */:
                return ah2.d(FileSystemFile.class);
            case BinaryTag.LIST /* 6 */:
                return ah2.b(FilePreviewOptions.class);
            case BinaryTag.MAP /* 7 */:
                return ah2.d(FileSystemFile.class);
            case 8:
                return ah2.b(FilePreviewOptions.class);
            case 9:
                return ah2.d(Uri.class);
            case 10:
                return ah2.d(FileSystemFile.class);
            case 11:
                return ah2.d(String.class);
            case 12:
                return ah2.d(FileSystemFile.class);
            case 13:
                return ah2.d(FileSystemPath.class);
            case 14:
                return ah2.b(RelocationOptions.class);
            case WorkletsWebSocket.OPCODE_MASK /* 15 */:
                return ah2.d(FileSystemFile.class);
            case 16:
                return ah2.d(FileSystemPath.class);
            case 17:
                return ah2.d(FileSystemFile.class);
            case 18:
                return ah2.b(RelocationOptions.class);
            case 19:
                ja1 ja1Var = ja1.c;
                return ah2.c(bq1.E(ah2.d(String.class)), bq1.E(ah2.d(NativeArrayBuffer.class)));
            case 20:
                return ah2.b(WriteOptions.class);
            case 21:
                return ah2.d(FileSystemFile.class);
            case 22:
                return ah2.d(FileSystemFile.class);
            case 23:
                return ah2.d(FileSystemFile.class);
            case 24:
                return ah2.b(WriteOptions.class);
            case 25:
                return ah2.d(FileSystemFile.class);
            case 26:
                return ah2.d(FileSystemFile.class);
            case 27:
                return ah2.d(FileSystemFile.class);
            case 28:
                return ah2.d(FileSystemFile.class);
            default:
                return ah2.b(InfoOptions.class);
        }
    }
}
