package defpackage;

import android.net.Uri;
import android.os.Environment;
import android.os.StatFs;
import com.swmansion.worklets.networking.WorkletsWebSocket;
import expo.modules.fetch.NativeRequest;
import expo.modules.filesystem.CreateOptions;
import expo.modules.filesystem.FileInfo;
import expo.modules.filesystem.FileSystemFile;
import expo.modules.filesystem.FileSystemFileHandle;
import expo.modules.filesystem.FileSystemPath;
import expo.modules.filesystem.InfoOptions;
import expo.modules.filesystem.RelocationOptions;
import io.github.expo.kolibri.binary.BinaryTag;
import java.math.BigInteger;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class wf0 implements Function1 {
    public final /* synthetic */ int h;

    public /* synthetic */ wf0(int i) {
        this.h = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Long valueOf;
        switch (this.h) {
            case 0:
                Object[] objArr = (Object[]) obj;
                objArr.getClass();
                ((NativeRequest) objArr[0]).r();
                break;
            case 1:
                ((Object[]) obj).getClass();
                Uri uri = bg0.d;
                if (uri != null) {
                    break;
                }
                break;
            case 2:
                ((Object[]) obj).getClass();
                bg0.d = null;
                break;
            case 3:
                ((Object[]) obj).getClass();
                StatFs statFs = new StatFs(Environment.getDataDirectory().getAbsolutePath());
                double doubleValue = BigInteger.valueOf(statFs.getBlockCountLong()).multiply(BigInteger.valueOf(statFs.getBlockSizeLong())).doubleValue();
                double pow = Math.pow(2.0d, 53.0d) - 1.0d;
                if (doubleValue > pow) {
                    doubleValue = pow;
                }
                break;
            case 4:
                ((Object[]) obj).getClass();
                StatFs statFs2 = new StatFs(Environment.getDataDirectory().getAbsolutePath());
                double doubleValue2 = BigInteger.valueOf(statFs2.getAvailableBlocksLong()).multiply(BigInteger.valueOf(statFs2.getBlockSizeLong())).doubleValue();
                double pow2 = Math.pow(2.0d, 53.0d) - 1.0d;
                if (doubleValue2 > pow2) {
                    doubleValue2 = pow2;
                }
                break;
            case BinaryTag.DOUBLE /* 5 */:
                Object[] objArr2 = (Object[]) obj;
                objArr2.getClass();
                break;
            case BinaryTag.LIST /* 6 */:
                Object[] objArr3 = (Object[]) obj;
                objArr3.getClass();
                break;
            case BinaryTag.MAP /* 7 */:
                Object[] objArr4 = (Object[]) obj;
                objArr4.getClass();
                break;
            case 8:
                Object[] objArr5 = (Object[]) obj;
                objArr5.getClass();
                break;
            case 9:
                Object[] objArr6 = (Object[]) obj;
                objArr6.getClass();
                Object obj2 = objArr6[0];
                InfoOptions infoOptions = (InfoOptions) objArr6[1];
                FileSystemFile fileSystemFile = (FileSystemFile) obj2;
                fileSystemFile.P();
                fileSystemFile.O(yh0.h);
                if (!fileSystemFile.J().exists()) {
                    break;
                } else {
                    String X = a21.X(fileSystemFile.J().m().toString());
                    valueOf = fileSystemFile.J().exists() ? Long.valueOf(fileSystemFile.J().length()) : null;
                    fileSystemFile.P();
                    FileInfo fileInfo = new FileInfo(true, X, null, valueOf, fileSystemFile.J().l(), fileSystemFile.J().getCreationTime(), 4, null);
                    if (infoOptions != null && a21.h(infoOptions.getMd5(), Boolean.TRUE)) {
                        fileInfo.setMd5(fileSystemFile.V("MD5"));
                    }
                    break;
                }
                break;
            case 10:
                Object[] objArr7 = (Object[]) obj;
                objArr7.getClass();
                wa2.Z(new ij0((FileSystemFile) objArr7[0], (FileSystemPath) objArr7[1], (RelocationOptions) objArr7[2], null, 0));
                break;
            case 11:
                Object[] objArr8 = (Object[]) obj;
                objArr8.getClass();
                wa2.Z(new ij0((FileSystemFile) objArr8[0], (FileSystemPath) objArr8[1], (RelocationOptions) objArr8[2], null, 1));
                break;
            case 12:
                Object[] objArr9 = (Object[]) obj;
                objArr9.getClass();
                ((FileSystemFile) objArr9[0]).D();
                break;
            case 13:
                Object[] objArr10 = (Object[]) obj;
                objArr10.getClass();
                ((FileSystemFile) objArr10[0]).N((String) objArr10[1]);
                break;
            case 14:
                Object[] objArr11 = (Object[]) obj;
                objArr11.getClass();
                break;
            case WorkletsWebSocket.OPCODE_MASK /* 15 */:
                Object[] objArr12 = (Object[]) obj;
                objArr12.getClass();
                ((FileSystemFile) objArr12[0]).getClass();
                break;
            case 16:
                Object[] objArr13 = (Object[]) obj;
                objArr13.getClass();
                Object obj3 = objArr13[0];
                CreateOptions createOptions = (CreateOptions) objArr13[1];
                FileSystemFile fileSystemFile2 = (FileSystemFile) obj3;
                if (createOptions == null) {
                    createOptions = new CreateOptions(false, false, false, 7, null);
                }
                fileSystemFile2.T(createOptions);
                break;
            case 17:
                Object[] objArr14 = (Object[]) obj;
                objArr14.getClass();
                break;
            case 18:
                Object[] objArr15 = (Object[]) obj;
                objArr15.getClass();
                FileSystemFile fileSystemFile3 = (FileSystemFile) objArr15[0];
                fileSystemFile3.P();
                break;
            case 19:
                Object[] objArr16 = (Object[]) obj;
                objArr16.getClass();
                FileSystemFile fileSystemFile4 = (FileSystemFile) objArr16[0];
                fileSystemFile4.P();
                break;
            case 20:
                Object[] objArr17 = (Object[]) obj;
                objArr17.getClass();
                break;
            case 21:
                Object[] objArr18 = (Object[]) obj;
                objArr18.getClass();
                String uri2 = ((FileSystemFile) objArr18[0]).J().m().toString();
                uri2.getClass();
                if (uri2.endsWith("/")) {
                    break;
                }
                break;
            case 22:
                Object[] objArr19 = (Object[]) obj;
                objArr19.getClass();
                break;
            case 23:
                Object[] objArr20 = (Object[]) obj;
                objArr20.getClass();
                try {
                    break;
                } catch (Exception unused) {
                    return null;
                }
            case 24:
                Object[] objArr21 = (Object[]) obj;
                objArr21.getClass();
                FileSystemFile fileSystemFile5 = (FileSystemFile) objArr21[0];
                long j = 0;
                try {
                    valueOf = fileSystemFile5.J().exists() ? Long.valueOf(fileSystemFile5.J().length()) : null;
                    if (valueOf != null) {
                        j = valueOf.longValue();
                    }
                } catch (Exception unused2) {
                }
                break;
            case 25:
                Object[] objArr22 = (Object[]) obj;
                objArr22.getClass();
                break;
            case 26:
                Object[] objArr23 = (Object[]) obj;
                objArr23.getClass();
                break;
            case 27:
                Object[] objArr24 = (Object[]) obj;
                objArr24.getClass();
                break;
            case 28:
                Object[] objArr25 = (Object[]) obj;
                objArr25.getClass();
                ((FileSystemFileHandle) objArr25[0]).write((byte[]) objArr25[1]);
                break;
            default:
                Object[] objArr26 = (Object[]) obj;
                objArr26.getClass();
                ((FileSystemFileHandle) objArr26[0]).close();
                break;
        }
        return Unit.INSTANCE;
    }
}
