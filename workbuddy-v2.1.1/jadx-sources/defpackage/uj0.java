package defpackage;

import com.swmansion.worklets.networking.WorkletsWebSocket;
import expo.modules.filesystem.CreateOptions;
import expo.modules.filesystem.DownloadTaskOptions;
import expo.modules.filesystem.FileSystemDirectory;
import expo.modules.filesystem.FileSystemFile;
import expo.modules.filesystem.FileSystemPath;
import expo.modules.filesystem.FileSystemUploadTask;
import expo.modules.filesystem.RelocationOptions;
import expo.modules.filesystem.UploadTaskOptions;
import io.github.expo.kolibri.binary.BinaryTag;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class uj0 implements jr0 {
    public final /* synthetic */ int h;
    public static final uj0 i = new uj0(0);
    public static final uj0 j = new uj0(1);
    public static final uj0 k = new uj0(2);
    public static final uj0 l = new uj0(3);
    public static final uj0 m = new uj0(4);
    public static final uj0 n = new uj0(5);
    public static final uj0 o = new uj0(6);
    public static final uj0 p = new uj0(7);
    public static final uj0 q = new uj0(8);
    public static final uj0 r = new uj0(9);
    public static final uj0 s = new uj0(10);
    public static final uj0 t = new uj0(11);
    public static final uj0 u = new uj0(12);
    public static final uj0 v = new uj0(13);
    public static final uj0 w = new uj0(14);
    public static final uj0 x = new uj0(15);
    public static final uj0 y = new uj0(16);
    public static final uj0 z = new uj0(17);
    public static final uj0 A = new uj0(18);
    public static final uj0 B = new uj0(19);
    public static final uj0 C = new uj0(20);
    public static final uj0 D = new uj0(21);
    public static final uj0 E = new uj0(22);
    public static final uj0 F = new uj0(23);
    public static final uj0 G = new uj0(24);
    public static final uj0 H = new uj0(25);
    public static final uj0 I = new uj0(26);
    public static final uj0 J = new uj0(27);
    public static final uj0 K = new uj0(28);
    public static final uj0 L = new uj0(29);

    public /* synthetic */ uj0(int i2) {
        this.h = i2;
    }

    @Override // defpackage.jr0
    public final Object invoke() {
        switch (this.h) {
            case 0:
                return ah2.d(FileSystemPath.class);
            case 1:
                return ah2.b(RelocationOptions.class);
            case 2:
                return ah2.d(FileSystemDirectory.class);
            case 3:
                return ah2.d(FileSystemPath.class);
            case 4:
                return ah2.b(RelocationOptions.class);
            case BinaryTag.DOUBLE /* 5 */:
                return ah2.d(FileSystemDirectory.class);
            case BinaryTag.LIST /* 6 */:
                return ah2.d(String.class);
            case BinaryTag.MAP /* 7 */:
                return ah2.b(String.class);
            case 8:
                return ah2.d(FileSystemDirectory.class);
            case 9:
                return ah2.d(FileSystemDirectory.class);
            case 10:
                return ah2.d(FileSystemPath.class);
            case 11:
                return ah2.b(RelocationOptions.class);
            case 12:
                return ah2.d(FileSystemDirectory.class);
            case 13:
                return ah2.d(FileSystemDirectory.class);
            case 14:
                return ah2.d(FileSystemPath.class);
            case WorkletsWebSocket.OPCODE_MASK /* 15 */:
                return ah2.b(RelocationOptions.class);
            case 16:
                return ah2.d(FileSystemDirectory.class);
            case 17:
                return ah2.d(String.class);
            case 18:
                return ah2.d(FileSystemDirectory.class);
            case 19:
                return ah2.d(FileSystemDirectory.class);
            case 20:
                return ah2.d(FileSystemDirectory.class);
            case 21:
                return ah2.b(CreateOptions.class);
            case 22:
                return ah2.d(FileSystemDirectory.class);
            case 23:
                return ah2.d(String.class);
            case 24:
                return ah2.d(FileSystemUploadTask.class);
            case 25:
                return ah2.d(String.class);
            case 26:
                return ah2.d(FileSystemFile.class);
            case 27:
                return ah2.d(UploadTaskOptions.class);
            case 28:
                return ah2.d(FileSystemUploadTask.class);
            default:
                return ah2.b(DownloadTaskOptions.class);
        }
    }
}
