package androidx.compose.foundation.text.modifiers;
/* compiled from: MinLinesConstrainer.kt */
@kotlin.Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"DefaultWidthCharCount", "", "EmptyTextReplacement", "", "TwoLineTextReplacement", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class MinLinesConstrainerKt {
    private static final int DefaultWidthCharCount = 10;
    private static final java.lang.String EmptyTextReplacement = null;
    private static final java.lang.String TwoLineTextReplacement = null;

    static {
            java.lang.String r0 = "H"
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            r1 = 10
            java.lang.String r0 = kotlin.text.StringsKt.repeat(r0, r1)
            androidx.compose.foundation.text.modifiers.MinLinesConstrainerKt.EmptyTextReplacement = r0
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.StringBuilder r2 = r2.append(r0)
            java.lang.StringBuilder r1 = r2.append(r1)
            java.lang.StringBuilder r0 = r1.append(r0)
            java.lang.String r0 = r0.toString()
            androidx.compose.foundation.text.modifiers.MinLinesConstrainerKt.TwoLineTextReplacement = r0
            return
    }

    public static final /* synthetic */ java.lang.String access$getEmptyTextReplacement$p() {
            java.lang.String r0 = androidx.compose.foundation.text.modifiers.MinLinesConstrainerKt.EmptyTextReplacement
            return r0
    }

    public static final /* synthetic */ java.lang.String access$getTwoLineTextReplacement$p() {
            java.lang.String r0 = androidx.compose.foundation.text.modifiers.MinLinesConstrainerKt.TwoLineTextReplacement
            return r0
    }
}
