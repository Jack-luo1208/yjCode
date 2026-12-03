package defpackage;

import android.content.Context;
import android.net.Uri;
import android.os.AsyncTask;
import android.provider.Settings;
import com.facebook.react.devsupport.CxxInspectorPackagerConnection;
import com.facebook.react.devsupport.InspectorFlags;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.Locale;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class h60 extends AsyncTask {
    public final /* synthetic */ l a;

    public h60(l lVar) {
        this.a = lVar;
    }

    @Override // android.os.AsyncTask
    public final Object doInBackground(Object[] objArr) {
        ((Void[]) objArr).getClass();
        l lVar = this.a;
        Context context = (Context) lVar.i;
        String str = (String) lVar.k;
        String str2 = (String) is1.p(context).get("deviceName");
        if (str2 == null) {
            wg0.t("ReactNative", "Could not get device name from Inspector Host Metadata.");
            return null;
        }
        Locale locale = Locale.US;
        vt1 vt1Var = j60.a;
        hw1 hw1Var = (hw1) lVar.j;
        String a = hw1Var.a();
        a.getClass();
        String str3 = a.endsWith(":443") ? "https" : "http";
        String a2 = hw1Var.a();
        String encode = Uri.encode(is1.n());
        String encode2 = Uri.encode(str);
        String format = String.format(Locale.US, "android-%s-%s-%s", Arrays.copyOf(new Object[]{(String) lVar.k, Settings.Secure.getString(((Context) lVar.i).getContentResolver(), "android_id"), InspectorFlags.getFuseboxEnabled() ? "fusebox" : "legacy"}, 3));
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            messageDigest.reset();
            try {
                Charset forName = Charset.forName("UTF-8");
                forName.getClass();
                byte[] bytes = format.getBytes(forName);
                bytes.getClass();
                byte[] digest = messageDigest.digest(bytes);
                CxxInspectorPackagerConnection cxxInspectorPackagerConnection = new CxxInspectorPackagerConnection(String.format(locale, "%s://%s/inspector/device?name=%s&app=%s&device=%s&profiling=%b", Arrays.copyOf(new Object[]{str3, a2, encode, encode2, Uri.encode(String.format("%02x%02x%02x%02x%02x%02x%02x%02x%02x%02x%02x%02x%02x%02x%02x%02x%02x%02x%02x%02x", Arrays.copyOf(new Object[]{Byte.valueOf(digest[0]), Byte.valueOf(digest[1]), Byte.valueOf(digest[2]), Byte.valueOf(digest[3]), Byte.valueOf(digest[4]), Byte.valueOf(digest[5]), Byte.valueOf(digest[6]), Byte.valueOf(digest[7]), Byte.valueOf(digest[8]), Byte.valueOf(digest[9]), Byte.valueOf(digest[10]), Byte.valueOf(digest[11]), Byte.valueOf(digest[12]), Byte.valueOf(digest[13]), Byte.valueOf(digest[14]), Byte.valueOf(digest[15]), Byte.valueOf(digest[16]), Byte.valueOf(digest[17]), Byte.valueOf(digest[18]), Byte.valueOf(digest[19])}, 20))), Boolean.valueOf(InspectorFlags.getIsProfilingBuild())}, 6)), str2, str);
                cxxInspectorPackagerConnection.connect();
                lVar.l = cxxInspectorPackagerConnection;
                return null;
            } catch (UnsupportedEncodingException e) {
                throw new AssertionError("This environment doesn't support UTF-8 encoding", e);
            }
        } catch (NoSuchAlgorithmException e2) {
            throw new AssertionError("Could not get standard SHA-256 algorithm", e2);
        }
    }
}
