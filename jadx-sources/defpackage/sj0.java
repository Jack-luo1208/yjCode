package defpackage;

import android.net.Uri;
import com.swmansion.worklets.networking.WorkletsWebSocket;
import expo.modules.filesystem.CreateOptions;
import expo.modules.filesystem.FileMode;
import expo.modules.filesystem.FileSystemDirectory;
import expo.modules.filesystem.FileSystemFile;
import expo.modules.filesystem.FileSystemFileHandle;
import expo.modules.filesystem.FileSystemPath;
import expo.modules.filesystem.RelocationOptions;
import expo.modules.kotlin.jni.NativeArrayBuffer;
import io.github.expo.kolibri.binary.BinaryTag;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class sj0 implements jr0 {
    public final /* synthetic */ int h;
    public static final sj0 i = new sj0(0);
    public static final sj0 j = new sj0(1);
    public static final sj0 k = new sj0(2);
    public static final sj0 l = new sj0(3);
    public static final sj0 m = new sj0(4);
    public static final sj0 n = new sj0(5);
    public static final sj0 o = new sj0(6);
    public static final sj0 p = new sj0(7);
    public static final sj0 q = new sj0(8);
    public static final sj0 r = new sj0(9);
    public static final sj0 s = new sj0(10);
    public static final sj0 t = new sj0(11);
    public static final sj0 u = new sj0(12);
    public static final sj0 v = new sj0(13);
    public static final sj0 w = new sj0(14);
    public static final sj0 x = new sj0(15);
    public static final sj0 y = new sj0(16);
    public static final sj0 z = new sj0(17);
    public static final sj0 A = new sj0(18);
    public static final sj0 B = new sj0(19);
    public static final sj0 C = new sj0(20);
    public static final sj0 D = new sj0(21);
    public static final sj0 E = new sj0(22);
    public static final sj0 F = new sj0(23);
    public static final sj0 G = new sj0(24);
    public static final sj0 H = new sj0(25);
    public static final sj0 I = new sj0(26);
    public static final sj0 J = new sj0(27);
    public static final sj0 K = new sj0(28);
    public static final sj0 L = new sj0(29);

    public /* synthetic */ sj0(int i2) {
        this.h = i2;
    }

    @Override // defpackage.jr0
    public final Object invoke() {
        int i2 = this.h;
        Class cls = Long.TYPE;
        switch (i2) {
            case 0:
                return ah2.d(FileSystemFile.class);
            case 1:
                return ah2.d(FileSystemFile.class);
            case 2:
                return ah2.d(FileSystemPath.class);
            case 3:
                return ah2.b(RelocationOptions.class);
            case 4:
                return ah2.d(FileSystemFile.class);
            case BinaryTag.DOUBLE /* 5 */:
                return ah2.d(FileSystemPath.class);
            case BinaryTag.LIST /* 6 */:
                return ah2.b(RelocationOptions.class);
            case BinaryTag.MAP /* 7 */:
                return ah2.d(FileSystemFile.class);
            case 8:
                return ah2.d(String.class);
            case 9:
                return ah2.d(FileSystemFile.class);
            case 10:
                return ah2.b(FileMode.class);
            case 11:
                return ah2.d(FileSystemFile.class);
            case 12:
                return ah2.d(FileSystemFile.class);
            case 13:
                return ah2.b(CreateOptions.class);
            case 14:
                return ah2.d(FileSystemFile.class);
            case WorkletsWebSocket.OPCODE_MASK /* 15 */:
                ja1 ja1Var = ja1.c;
                return ah2.c(bq1.E(ah2.d(String.class)), bq1.E(ah2.d(NativeArrayBuffer.class)));
            case 16:
                return ah2.d(FileSystemFile.class);
            case 17:
                return ah2.b(FileMode.class);
            case 18:
                return ah2.d(FileSystemFileHandle.class);
            case 19:
                return ah2.d(cls);
            case 20:
                return ah2.d(FileSystemFileHandle.class);
            case 21:
                return ah2.d(byte[].class);
            case 22:
                return ah2.d(FileSystemFileHandle.class);
            case 23:
                return ah2.d(cls);
            case 24:
                return ah2.d(FileSystemFileHandle.class);
            case 25:
                return ah2.d(byte[].class);
            case 26:
                return ah2.d(FileSystemFileHandle.class);
            case 27:
                return ah2.d(cls);
            case 28:
                return ah2.d(Uri.class);
            default:
                return ah2.d(FileSystemDirectory.class);
        }
    }
}
