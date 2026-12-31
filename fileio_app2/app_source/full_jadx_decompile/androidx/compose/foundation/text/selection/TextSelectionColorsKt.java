package androidx.compose.foundation.text.selection;
/* compiled from: TextSelectionColors.kt */
@kotlin.Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0016\u0010\u0003\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u0005\u0010\u0006\"\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"DefaultSelectionColor", "Landroidx/compose/ui/graphics/Color;", "J", "DefaultTextSelectionColors", "Landroidx/compose/foundation/text/selection/TextSelectionColors;", "getDefaultTextSelectionColors$annotations", "()V", "LocalTextSelectionColors", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "getLocalTextSelectionColors", "()Landroidx/compose/runtime/ProvidableCompositionLocal;", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TextSelectionColorsKt {
    private static final long DefaultSelectionColor = 0;
    private static final androidx.compose.foundation.text.selection.TextSelectionColors DefaultTextSelectionColors = null;
    private static final androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.foundation.text.selection.TextSelectionColors> LocalTextSelectionColors = null;

    static {
            androidx.compose.foundation.text.selection.TextSelectionColorsKt$LocalTextSelectionColors$1 r0 = androidx.compose.foundation.text.selection.TextSelectionColorsKt$LocalTextSelectionColors$1.INSTANCE
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            r1 = 1
            r2 = 0
            androidx.compose.runtime.ProvidableCompositionLocal r0 = androidx.compose.runtime.CompositionLocalKt.compositionLocalOf$default(r2, r0, r1, r2)
            androidx.compose.foundation.text.selection.TextSelectionColorsKt.LocalTextSelectionColors = r0
            r0 = 4282550004(0xff4286f4, double:2.1158608336E-314)
            long r0 = androidx.compose.ui.graphics.ColorKt.Color(r0)
            androidx.compose.foundation.text.selection.TextSelectionColorsKt.DefaultSelectionColor = r0
            androidx.compose.foundation.text.selection.TextSelectionColors r10 = new androidx.compose.foundation.text.selection.TextSelectionColors
            r8 = 14
            r9 = 0
            r4 = 1053609165(0x3ecccccd, float:0.4)
            r5 = 0
            r6 = 0
            r7 = 0
            r2 = r0
            long r5 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r2, r4, r5, r6, r7, r8, r9)
            r7 = 0
            r2 = r10
            r3 = r0
            r2.<init>(r3, r5, r7)
            androidx.compose.foundation.text.selection.TextSelectionColorsKt.DefaultTextSelectionColors = r10
            return
    }

    public static final /* synthetic */ androidx.compose.foundation.text.selection.TextSelectionColors access$getDefaultTextSelectionColors$p() {
            androidx.compose.foundation.text.selection.TextSelectionColors r0 = androidx.compose.foundation.text.selection.TextSelectionColorsKt.DefaultTextSelectionColors
            return r0
    }

    private static /* synthetic */ void getDefaultTextSelectionColors$annotations() {
            return
    }

    public static final androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.foundation.text.selection.TextSelectionColors> getLocalTextSelectionColors() {
            androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.foundation.text.selection.TextSelectionColors> r0 = androidx.compose.foundation.text.selection.TextSelectionColorsKt.LocalTextSelectionColors
            return r0
    }
}
