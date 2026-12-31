package androidx.compose.material3.internal;
/* compiled from: AccessibilityUtil.kt */
@kotlin.Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u001e\u0010\u0000\u001a\u00020\u00018\u0000X\u0081\u0004¢\u0006\u0010\n\u0002\u0010\u0006\u0012\u0004\b\u0002\u0010\u0003\u001a\u0004\b\u0004\u0010\u0005\"\u0014\u0010\u0007\u001a\u00020\bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"HorizontalSemanticsBoundsPadding", "Landroidx/compose/ui/unit/Dp;", "getHorizontalSemanticsBoundsPadding$annotations", "()V", "getHorizontalSemanticsBoundsPadding", "()F", "F", "IncreaseHorizontalSemanticsBounds", "Landroidx/compose/ui/Modifier;", "getIncreaseHorizontalSemanticsBounds", "()Landroidx/compose/ui/Modifier;", "material3_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AccessibilityUtilKt {
    private static final float HorizontalSemanticsBoundsPadding = 0.0f;
    private static final androidx.compose.ui.Modifier IncreaseHorizontalSemanticsBounds = null;

    static {
            r0 = 10
            float r0 = (float) r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.internal.AccessibilityUtilKt.HorizontalSemanticsBoundsPadding = r0
            androidx.compose.ui.Modifier$Companion r1 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r1 = (androidx.compose.ui.Modifier) r1
            androidx.compose.material3.internal.AccessibilityUtilKt$IncreaseHorizontalSemanticsBounds$1 r2 = androidx.compose.material3.internal.AccessibilityUtilKt$IncreaseHorizontalSemanticsBounds$1.INSTANCE
            kotlin.jvm.functions.Function3 r2 = (kotlin.jvm.functions.Function3) r2
            androidx.compose.ui.Modifier r1 = androidx.compose.ui.layout.LayoutModifierKt.layout(r1, r2)
            androidx.compose.material3.internal.AccessibilityUtilKt$IncreaseHorizontalSemanticsBounds$2 r2 = androidx.compose.material3.internal.AccessibilityUtilKt$IncreaseHorizontalSemanticsBounds$2.INSTANCE
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            r3 = 1
            androidx.compose.ui.Modifier r1 = androidx.compose.ui.semantics.SemanticsModifierKt.semantics(r1, r3, r2)
            r2 = 2
            r3 = 0
            r4 = 0
            androidx.compose.ui.Modifier r0 = androidx.compose.foundation.layout.PaddingKt.m683paddingVpY3zN4$default(r1, r0, r4, r2, r3)
            androidx.compose.material3.internal.AccessibilityUtilKt.IncreaseHorizontalSemanticsBounds = r0
            return
    }

    public static final float getHorizontalSemanticsBoundsPadding() {
            float r0 = androidx.compose.material3.internal.AccessibilityUtilKt.HorizontalSemanticsBoundsPadding
            return r0
    }

    public static /* synthetic */ void getHorizontalSemanticsBoundsPadding$annotations() {
            return
    }

    public static final androidx.compose.ui.Modifier getIncreaseHorizontalSemanticsBounds() {
            androidx.compose.ui.Modifier r0 = androidx.compose.material3.internal.AccessibilityUtilKt.IncreaseHorizontalSemanticsBounds
            return r0
    }
}
