package androidx.compose.ui.text.style;
/* compiled from: TextIndent.kt */
@kotlin.Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\u001a\u001e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"lerp", "Landroidx/compose/ui/text/style/TextIndent;", "start", "stop", "fraction", "", "ui-text_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TextIndentKt {
    public static final androidx.compose.ui.text.style.TextIndent lerp(androidx.compose.ui.text.style.TextIndent r7, androidx.compose.ui.text.style.TextIndent r8, float r9) {
            androidx.compose.ui.text.style.TextIndent r6 = new androidx.compose.ui.text.style.TextIndent
            long r0 = r7.m6212getFirstLineXSAIIZE()
            long r2 = r8.m6212getFirstLineXSAIIZE()
            long r1 = androidx.compose.ui.text.SpanStyleKt.m5740lerpTextUnitInheritableC3pnCVY(r0, r2, r9)
            long r3 = r7.m6213getRestLineXSAIIZE()
            long r7 = r8.m6213getRestLineXSAIIZE()
            long r3 = androidx.compose.ui.text.SpanStyleKt.m5740lerpTextUnitInheritableC3pnCVY(r3, r7, r9)
            r5 = 0
            r0 = r6
            r0.<init>(r1, r3, r5)
            return r6
    }
}
