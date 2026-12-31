package androidx.compose.foundation.text;
/* compiled from: TextFieldCursor.kt */
@kotlin.Metadata(d1 = {"\u00008\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u001a4\u0010\b\u001a\u00020\t*\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0000\"\u0016\u0010\u0000\u001a\u00020\u0001X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\u0002\u0010\u0003\"\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"DefaultCursorThickness", "Landroidx/compose/ui/unit/Dp;", "getDefaultCursorThickness", "()F", "F", "cursorAnimationSpec", "Landroidx/compose/animation/core/AnimationSpec;", "", "cursor", "Landroidx/compose/ui/Modifier;", "state", "Landroidx/compose/foundation/text/LegacyTextFieldState;", "value", "Landroidx/compose/ui/text/input/TextFieldValue;", "offsetMapping", "Landroidx/compose/ui/text/input/OffsetMapping;", "cursorBrush", "Landroidx/compose/ui/graphics/Brush;", "enabled", "", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TextFieldCursorKt {
    private static final float DefaultCursorThickness = 0.0f;
    private static final androidx.compose.animation.core.AnimationSpec<java.lang.Float> cursorAnimationSpec = null;

    static {
            androidx.compose.foundation.text.TextFieldCursorKt$cursorAnimationSpec$1 r0 = androidx.compose.foundation.text.TextFieldCursorKt$cursorAnimationSpec$1.INSTANCE
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            androidx.compose.animation.core.KeyframesSpec r0 = androidx.compose.animation.core.AnimationSpecKt.keyframes(r0)
            r1 = r0
            androidx.compose.animation.core.DurationBasedAnimationSpec r1 = (androidx.compose.animation.core.DurationBasedAnimationSpec) r1
            r5 = 6
            r6 = 0
            r2 = 0
            r3 = 0
            androidx.compose.animation.core.InfiniteRepeatableSpec r0 = androidx.compose.animation.core.AnimationSpecKt.m139infiniteRepeatable9IiC70o$default(r1, r2, r3, r5, r6)
            androidx.compose.animation.core.AnimationSpec r0 = (androidx.compose.animation.core.AnimationSpec) r0
            androidx.compose.foundation.text.TextFieldCursorKt.cursorAnimationSpec = r0
            r0 = 2
            float r0 = (float) r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.foundation.text.TextFieldCursorKt.DefaultCursorThickness = r0
            return
    }

    public static final androidx.compose.ui.Modifier cursor(androidx.compose.ui.Modifier r0, androidx.compose.foundation.text.LegacyTextFieldState r1, androidx.compose.ui.text.input.TextFieldValue r2, androidx.compose.ui.text.input.OffsetMapping r3, androidx.compose.ui.graphics.Brush r4, boolean r5) {
            if (r5 == 0) goto Lf
            androidx.compose.foundation.text.TextFieldCursorKt$cursor$1 r5 = new androidx.compose.foundation.text.TextFieldCursorKt$cursor$1
            r5.<init>(r4, r1, r2, r3)
            kotlin.jvm.functions.Function3 r5 = (kotlin.jvm.functions.Function3) r5
            r1 = 1
            r2 = 0
            androidx.compose.ui.Modifier r0 = androidx.compose.ui.ComposedModifierKt.composed$default(r0, r2, r5, r1, r2)
        Lf:
            return r0
    }

    public static final float getDefaultCursorThickness() {
            float r0 = androidx.compose.foundation.text.TextFieldCursorKt.DefaultCursorThickness
            return r0
    }
}
