package defpackage;

import android.content.ActivityNotFoundException;
import android.net.Uri;
import com.swmansion.worklets.networking.WorkletsWebSocket;
import expo.modules.kotlin.exception.CodedException;
import io.github.expo.kolibri.binary.BinaryTag;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class bs extends CodedException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bs(int i) {
        super("'CLIPBOARD_SERVICE' is unavailable on this device", null);
        switch (i) {
            case 2:
                super("Unable to copy or move a folder to a file", null);
                break;
            case 3:
            case 4:
            case 8:
            case 9:
            case 12:
            case 13:
            case 14:
            case 18:
            case 19:
            default:
                break;
            case BinaryTag.DOUBLE /* 5 */:
                super("Destination already exists", null);
                break;
            case BinaryTag.LIST /* 6 */:
                super("The destination path does not exist", null);
                break;
            case BinaryTag.MAP /* 7 */:
                super("Download was cancelled", null);
                break;
            case 10:
                super("The app context has been lost", null);
                break;
            case 11:
                super("The converter context has been lost", null);
                break;
            case WorkletsWebSocket.OPCODE_MASK /* 15 */:
                super("The current activity is no longer available", null);
                break;
            case 16:
                super("The react context has been lost", null);
                break;
            case 17:
                super("The runtime has been lost", null);
                break;
            case 20:
                super("The Android context has been lost", null);
                break;
            case 21:
                super("Unable to store the response body as a blob because React Native's BlobModule is not available. Make sure your app includes the React Native blob support or read the body with arrayBuffer() instead", null);
                break;
            case 22:
                super("Redirect is not allowed when redirect mode is 'error'", null);
                break;
            case 23:
                super("Fetch request has been canceled", null);
                break;
            case 24:
                super("Unknown error", null);
                break;
        }
    }

    public bs(Uri uri) {
        super(st2.i("Directory '", uri, "' could not be created or already exists"), null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bs(String str) {
        super("Value for field '" + str + "' is required, got nil", null);
        str.getClass();
    }

    public bs(String str, ActivityNotFoundException activityNotFoundException) {
        super(str != null ? jv1.g("No app can preview files of type '", str, "'.") : "No MIME type could be resolved for this file.", activityNotFoundException);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public bs(java.lang.String r4, java.lang.String r5, java.lang.String r6, java.lang.Exception r7, int r8) {
        /*
            r3 = this;
            java.lang.String r0 = "'. Caused by: "
            java.lang.String r1 = "' under keychain '"
            java.lang.String r2 = "unknown"
            r5.getClass()
            r6.getClass()
            switch(r8) {
                case 4: goto L23;
                default: goto Lf;
            }
        Lf:
            if (r4 != 0) goto L12
            r4 = r2
        L12:
            java.lang.String r8 = "Could not decrypt the value for key '"
            java.lang.StringBuilder r5 = defpackage.jv1.h(r8, r5, r1, r6, r0)
            r5.append(r4)
            java.lang.String r4 = r5.toString()
            r3.<init>(r4, r7)
            return
        L23:
            if (r4 != 0) goto L26
            r4 = r2
        L26:
            java.lang.String r8 = "Could not delete the value for key '"
            java.lang.StringBuilder r5 = defpackage.jv1.h(r8, r5, r1, r6, r0)
            r5.append(r4)
            java.lang.String r4 = r5.toString()
            r3.<init>(r4, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bs.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.Exception, int):void");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public bs(java.lang.String r4, java.lang.String r5, java.lang.String r6, java.security.GeneralSecurityException r7) {
        /*
            r3 = this;
            r5.getClass()
            r6.getClass()
            if (r4 != 0) goto La
            java.lang.String r4 = "unknown"
        La:
            java.lang.String r0 = "' under keychain '"
            java.lang.String r1 = "'. Caused by: "
            java.lang.String r2 = "Could not encrypt the value for key '"
            java.lang.StringBuilder r5 = defpackage.jv1.h(r2, r5, r0, r6, r1)
            r5.append(r4)
            java.lang.String r4 = r5.toString()
            r3.<init>(r4, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bs.<init>(java.lang.String, java.lang.String, java.lang.String, java.security.GeneralSecurityException):void");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public bs(o91 o91Var) {
        this(o91Var.toString());
        o91Var.getClass();
    }
}
