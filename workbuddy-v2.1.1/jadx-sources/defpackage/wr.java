package defpackage;

import android.content.ClipData;
import android.content.ClipDescription;
import android.os.PersistableBundle;
import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import com.facebook.react.bridge.ReactApplicationContext;
import expo.modules.clipboard.GetStringOptions;
import expo.modules.clipboard.SetStringOptions;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class wr implements Function1 {
    public final /* synthetic */ int h;
    public final /* synthetic */ zr i;

    public /* synthetic */ wr(zr zrVar, int i) {
        this.h = i;
        this.i = zrVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String obj2;
        ClipData newPlainText;
        int i = this.h;
        String str = null;
        zr zrVar = this.i;
        boolean z = false;
        switch (i) {
            case 0:
                Object[] objArr = (Object[]) obj;
                objArr.getClass();
                GetStringOptions getStringOptions = (GetStringOptions) objArr[0];
                ClipData.Item d = zr.d(zrVar, zrVar.e());
                int i2 = ur.a[getStringOptions.getPreferredFormat().ordinal()];
                if (i2 != 1) {
                    if (i2 != 2) {
                        ka1.a();
                        return null;
                    }
                    if (d != null) {
                        str = d.coerceToHtmlText(zrVar.f());
                    }
                } else if (d != null) {
                    ReactApplicationContext f = zrVar.f();
                    String str2 = as.a;
                    if (d.getText() != null || d.getHtmlText() == null) {
                        obj2 = d.coerceToText(f).toString();
                    } else {
                        String htmlText = d.getHtmlText();
                        htmlText.getClass();
                        Spanned fromHtml = Html.fromHtml(htmlText, 0);
                        fromHtml.getClass();
                        char[] cArr = new char[fromHtml.length()];
                        TextUtils.getChars(fromHtml, 0, fromHtml.length(), cArr, 0);
                        obj2 = new String(cArr);
                    }
                    str = obj2;
                }
                return str == null ? "" : str;
            case 1:
                Object[] objArr2 = (Object[]) obj;
                objArr2.getClass();
                Object obj3 = objArr2[0];
                SetStringOptions setStringOptions = (SetStringOptions) objArr2[1];
                String str3 = (String) obj3;
                int i3 = ur.a[setStringOptions.getInputFormat().ordinal()];
                if (i3 == 1) {
                    newPlainText = ClipData.newPlainText(null, str3);
                } else {
                    if (i3 != 2) {
                        ka1.a();
                        return null;
                    }
                    String str4 = as.a;
                    Spanned fromHtml2 = Html.fromHtml(str3, 0);
                    fromHtml2.getClass();
                    char[] cArr2 = new char[fromHtml2.length()];
                    TextUtils.getChars(fromHtml2, 0, fromHtml2.length(), cArr2, 0);
                    newPlainText = ClipData.newHtmlText(null, new String(cArr2), str3);
                }
                newPlainText.getClass();
                boolean isSensitive = setStringOptions.getIsSensitive();
                String str5 = as.a;
                if (isSensitive) {
                    ClipDescription description = newPlainText.getDescription();
                    PersistableBundle persistableBundle = new PersistableBundle();
                    persistableBundle.putBoolean("android.content.extra.IS_SENSITIVE", true);
                    description.setExtras(persistableBundle);
                }
                zrVar.e().setPrimaryClip(newPlainText);
                return Boolean.TRUE;
            case 2:
                ((Object[]) obj).getClass();
                ClipDescription primaryClipDescription = zrVar.e().getPrimaryClipDescription();
                if (primaryClipDescription != null) {
                    String str6 = as.a;
                    if (!primaryClipDescription.hasMimeType("text/plain") && !primaryClipDescription.hasMimeType("text/html")) {
                        r3 = false;
                    }
                    z = r3;
                }
                return Boolean.valueOf(z);
            default:
                ((Object[]) obj).getClass();
                ClipDescription primaryClipDescription2 = zrVar.e().getPrimaryClipDescription();
                return Boolean.valueOf(primaryClipDescription2 != null && primaryClipDescription2.hasMimeType("image/*"));
        }
    }
}
