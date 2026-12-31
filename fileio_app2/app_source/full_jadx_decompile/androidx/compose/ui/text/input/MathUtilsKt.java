package androidx.compose.ui.text.input;
/* compiled from: MathUtils.kt */
@kotlin.Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a#\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u0004H\u0080\b\u001a#\u0010\u0005\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u0004H\u0080\b¨\u0006\u0006"}, d2 = {"addExactOrElse", "", "right", "defaultValue", "Lkotlin/Function0;", "subtractExactOrElse", "ui-text_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class MathUtilsKt {
    public static final int addExactOrElse(int r1, int r2, kotlin.jvm.functions.Function0<java.lang.Integer> r3) {
            int r0 = r1 + r2
            r1 = r1 ^ r0
            r2 = r2 ^ r0
            r1 = r1 & r2
            if (r1 >= 0) goto L11
            java.lang.Object r1 = r3.invoke()
            java.lang.Number r1 = (java.lang.Number) r1
            int r0 = r1.intValue()
        L11:
            return r0
    }

    public static final int subtractExactOrElse(int r1, int r2, kotlin.jvm.functions.Function0<java.lang.Integer> r3) {
            int r0 = r1 - r2
            r2 = r2 ^ r1
            r1 = r1 ^ r0
            r1 = r1 & r2
            if (r1 >= 0) goto L11
            java.lang.Object r1 = r3.invoke()
            java.lang.Number r1 = (java.lang.Number) r1
            int r0 = r1.intValue()
        L11:
            return r0
    }
}
