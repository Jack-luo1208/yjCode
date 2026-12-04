package defpackage;

import com.swmansion.worklets.networking.WorkletsWebSocket;
import expo.modules.filesystem.DownloadOptions;
import expo.modules.filesystem.FileSystemDirectory;
import expo.modules.filesystem.FileSystemDownloadTask;
import expo.modules.filesystem.FileSystemFile;
import expo.modules.filesystem.FileSystemFileHandle;
import expo.modules.filesystem.FileSystemPath;
import expo.modules.filesystem.FileSystemUploadTask;
import expo.modules.filesystem.FileSystemWatcher;
import expo.modules.filesystem.legacy.DownloadOptionsLegacy;
import expo.modules.filesystem.legacy.FileSystemUploadOptions;
import expo.modules.filesystem.legacy.ReadingOptions;
import expo.modules.filesystem.legacy.WritingOptions;
import io.github.expo.kolibri.binary.BinaryTag;
import java.net.URI;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class cj0 implements jr0 {
    public final /* synthetic */ int h;
    public static final cj0 i = new cj0(0);
    public static final cj0 j = new cj0(1);
    public static final cj0 k = new cj0(2);
    public static final cj0 l = new cj0(3);
    public static final cj0 m = new cj0(4);
    public static final cj0 n = new cj0(5);
    public static final cj0 o = new cj0(6);
    public static final cj0 p = new cj0(7);
    public static final cj0 q = new cj0(8);
    public static final cj0 r = new cj0(9);
    public static final cj0 s = new cj0(10);
    public static final cj0 t = new cj0(11);
    public static final cj0 u = new cj0(12);
    public static final cj0 v = new cj0(13);
    public static final cj0 w = new cj0(14);
    public static final cj0 x = new cj0(15);
    public static final cj0 y = new cj0(16);
    public static final cj0 z = new cj0(17);
    public static final cj0 A = new cj0(18);
    public static final cj0 B = new cj0(19);
    public static final cj0 C = new cj0(20);
    public static final cj0 D = new cj0(21);
    public static final cj0 E = new cj0(22);
    public static final cj0 F = new cj0(23);
    public static final cj0 G = new cj0(24);
    public static final cj0 H = new cj0(25);
    public static final cj0 I = new cj0(26);
    public static final cj0 J = new cj0(27);
    public static final cj0 K = new cj0(28);
    public static final cj0 L = new cj0(29);

    public /* synthetic */ cj0(int i2) {
        this.h = i2;
    }

    @Override // defpackage.jr0
    public final Object invoke() {
        switch (this.h) {
            case 0:
                return ah2.d(String.class);
            case 1:
                return ah2.d(ReadingOptions.class);
            case 2:
                return ah2.d(String.class);
            case 3:
                return ah2.d(String.class);
            case 4:
                return ah2.d(WritingOptions.class);
            case BinaryTag.DOUBLE /* 5 */:
                return ah2.d(FileSystemUploadOptions.class);
            case BinaryTag.LIST /* 6 */:
                return ah2.d(String.class);
            case BinaryTag.MAP /* 7 */:
                return ah2.b(String.class);
            case 8:
                return ah2.d(DownloadOptionsLegacy.class);
            case 9:
                return ah2.d(String.class);
            case 10:
                return ah2.d(String.class);
            case 11:
                return ah2.d(String.class);
            case 12:
                return ah2.d(DownloadOptionsLegacy.class);
            case 13:
                return ah2.b(String.class);
            case 14:
                return ah2.b(String.class);
            case WorkletsWebSocket.OPCODE_MASK /* 15 */:
                return ah2.d(String.class);
            case 16:
                return ah2.d(String.class);
            case 17:
                return ah2.d(FileSystemUploadOptions.class);
            case 18:
                return ah2.d(String.class);
            case 19:
                return ah2.d(String.class);
            case 20:
                return ah2.d(String.class);
            case 21:
                return ah2.d(FileSystemFile.class);
            case 22:
                return ah2.d(FileSystemFileHandle.class);
            case 23:
                return ah2.d(FileSystemDirectory.class);
            case 24:
                return ah2.d(FileSystemUploadTask.class);
            case 25:
                return ah2.d(FileSystemDownloadTask.class);
            case 26:
                return ah2.d(FileSystemWatcher.class);
            case 27:
                return ah2.d(URI.class);
            case 28:
                return ah2.d(FileSystemPath.class);
            default:
                return ah2.b(DownloadOptions.class);
        }
    }
}
