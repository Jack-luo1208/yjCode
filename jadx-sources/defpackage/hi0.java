package defpackage;

import android.net.Uri;
import com.swmansion.worklets.networking.WorkletsWebSocket;
import expo.modules.kotlin.exception.CodedException;
import io.github.expo.kolibri.binary.BinaryTag;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class hi0 extends CodedException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hi0(int i) {
        super("Cannot find task", null);
        switch (i) {
            case BinaryTag.LIST /* 6 */:
                super("okHttpClient is null", null);
                break;
            case BinaryTag.MAP /* 7 */:
                super("You have an unfinished permission request", null);
                break;
            case 8:
            case 10:
            case 11:
            case 12:
            case 14:
            case WorkletsWebSocket.OPCODE_MASK /* 15 */:
            case 16:
            case 21:
            case 24:
            case 25:
            case 28:
            default:
                break;
            case 9:
                super("Can't read Storage Access Framework directory, use StorageAccessFramework.readDirectoryAsync() instead", null);
                break;
            case 13:
                super("Invalid folly::dynamic extension format", null);
                break;
            case 17:
                super("Invalid resume data provided", null);
                break;
            case 18:
                super("Cannot convert provided JavaScriptObject to the SharedObject, because it doesn't contain valid id", null);
                break;
            case 19:
                super("A folder with the same name already exists in the file location", null);
                break;
            case 20:
                super("A file with the same name already exists in the folder location", null);
                break;
            case 22:
                super("Method does not exist.", null);
                break;
            case 23:
                super("The app context is missing.", null);
                break;
            case 26:
                super("Cannot assigned null to not nullable type.", null);
                break;
            case 27:
                super("SecureStore keys must not be null", null);
                break;
            case 29:
                super("The file picker was cancelled by the user", null);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hi0(Uri uri, int i) {
        super(st2.i("Uri '", uri, "' doesn't exist or isn't a directory"), null);
        switch (i) {
            case 4:
                super(st2.i("File '", uri, "' could not be copied because it could not be found"), null);
                break;
            case BinaryTag.DOUBLE /* 5 */:
                super(st2.i("File '", uri, "' could not be deleted because it could not be found"), null);
                break;
            default:
                break;
        }
    }

    public hi0(Uri uri, Uri uri2) {
        super("File '" + uri + "' could not be moved to '" + uri2 + "'", null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hi0(Class cls, Class cls2) {
        super(st2.l("Argument type '", cls.getSimpleName(), "' is not compatible with expected type '", cls2.getSimpleName(), "'."), null);
        cls.getClass();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hi0(String str, int i) {
        super("No readable files with the uri '" + str + "'. Please use other uri", null);
        switch (i) {
            case 21:
                super("An error occurred when accessing the keystore: ".concat(str), null);
                break;
            default:
                str.getClass();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hi0(r63 r63Var) {
        super("Cannot find type converter for '" + r63Var + "'. Make sure the class implements `expo.modules.kotlin.records.Record` (i.e. `class MyObj : Record`).", null);
        r63Var.getClass();
    }
}
