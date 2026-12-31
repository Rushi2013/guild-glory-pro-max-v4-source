package androidx.compose.foundation.text;
/* compiled from: TextFieldScroll.kt */
@kotlin.Metadata(d1 = {"\u0000R\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a6\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0004H\u0002\u001a4\u0010\f\u001a\u00020\r*\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u000e\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u0015H\u0000\u001a*\u0010\u0017\u001a\u00020\r*\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00192\b\b\u0002\u0010\u001a\u001a\u00020\nH\u0000¨\u0006\u001b"}, d2 = {"getCursorRectInScroller", "Landroidx/compose/ui/geometry/Rect;", "Landroidx/compose/ui/unit/Density;", "cursorOffset", "", "transformedText", "Landroidx/compose/ui/text/input/TransformedText;", "textLayoutResult", "Landroidx/compose/ui/text/TextLayoutResult;", "rtl", "", "textFieldWidth", "textFieldScroll", "Landroidx/compose/ui/Modifier;", "scrollerPosition", "Landroidx/compose/foundation/text/TextFieldScrollerPosition;", "textFieldValue", "Landroidx/compose/ui/text/input/TextFieldValue;", "visualTransformation", "Landroidx/compose/ui/text/input/VisualTransformation;", "textLayoutResultProvider", "Lkotlin/Function0;", "Landroidx/compose/foundation/text/TextLayoutResultProxy;", "textFieldScrollable", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "enabled", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TextFieldScrollKt {

    /* compiled from: TextFieldScroll.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
                androidx.compose.foundation.gestures.Orientation[] r0 = androidx.compose.foundation.gestures.Orientation.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                androidx.compose.foundation.gestures.Orientation r1 = androidx.compose.foundation.gestures.Orientation.Vertical     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                androidx.compose.foundation.gestures.Orientation r1 = androidx.compose.foundation.gestures.Orientation.Horizontal     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                androidx.compose.foundation.text.TextFieldScrollKt.WhenMappings.$EnumSwitchMapping$0 = r0
                return
        }
    }

    public static final /* synthetic */ androidx.compose.ui.geometry.Rect access$getCursorRectInScroller(androidx.compose.ui.unit.Density r0, int r1, androidx.compose.ui.text.input.TransformedText r2, androidx.compose.ui.text.TextLayoutResult r3, boolean r4, int r5) {
            androidx.compose.ui.geometry.Rect r0 = getCursorRectInScroller(r0, r1, r2, r3, r4, r5)
            return r0
    }

    private static final androidx.compose.ui.geometry.Rect getCursorRectInScroller(androidx.compose.ui.unit.Density r7, int r8, androidx.compose.ui.text.input.TransformedText r9, androidx.compose.ui.text.TextLayoutResult r10, boolean r11, int r12) {
            if (r10 == 0) goto L10
            androidx.compose.ui.text.input.OffsetMapping r9 = r9.getOffsetMapping()
            int r8 = r9.originalToTransformed(r8)
            androidx.compose.ui.geometry.Rect r8 = r10.getCursorRect(r8)
            if (r8 != 0) goto L16
        L10:
            androidx.compose.ui.geometry.Rect$Companion r8 = androidx.compose.ui.geometry.Rect.Companion
            androidx.compose.ui.geometry.Rect r8 = r8.getZero()
        L16:
            r0 = r8
            float r8 = androidx.compose.foundation.text.TextFieldCursorKt.getDefaultCursorThickness()
            int r7 = r7.mo367roundToPx0680j_4(r8)
            if (r11 == 0) goto L2a
            float r8 = (float) r12
            float r9 = r0.getLeft()
            float r8 = r8 - r9
            float r9 = (float) r7
            float r8 = r8 - r9
            goto L2e
        L2a:
            float r8 = r0.getLeft()
        L2e:
            r1 = r8
            if (r11 == 0) goto L39
            float r7 = (float) r12
            float r8 = r0.getLeft()
            float r7 = r7 - r8
            r3 = r7
            goto L40
        L39:
            float r8 = r0.getLeft()
            float r7 = (float) r7
            float r8 = r8 + r7
            r3 = r8
        L40:
            r5 = 10
            r6 = 0
            r2 = 0
            r4 = 0
            androidx.compose.ui.geometry.Rect r7 = androidx.compose.ui.geometry.Rect.copy$default(r0, r1, r2, r3, r4, r5, r6)
            return r7
    }

    public static final androidx.compose.ui.Modifier textFieldScroll(androidx.compose.ui.Modifier r4, androidx.compose.foundation.text.TextFieldScrollerPosition r5, androidx.compose.ui.text.input.TextFieldValue r6, androidx.compose.ui.text.input.VisualTransformation r7, kotlin.jvm.functions.Function0<androidx.compose.foundation.text.TextLayoutResultProxy> r8) {
            androidx.compose.foundation.gestures.Orientation r0 = r5.getOrientation()
            long r1 = r6.m6031getSelectiond9O1mEE()
            int r1 = r5.m1082getOffsetToFollow5zctL8(r1)
            long r2 = r6.m6031getSelectiond9O1mEE()
            r5.m1084setPreviousSelection5zctL8(r2)
            androidx.compose.ui.text.AnnotatedString r6 = r6.getAnnotatedString()
            androidx.compose.ui.text.input.TransformedText r6 = androidx.compose.foundation.text.ValidatingOffsetMappingKt.filterWithValidation(r7, r6)
            int[] r7 = androidx.compose.foundation.text.TextFieldScrollKt.WhenMappings.$EnumSwitchMapping$0
            int r0 = r0.ordinal()
            r7 = r7[r0]
            r0 = 1
            if (r7 == r0) goto L37
            r0 = 2
            if (r7 != r0) goto L31
            androidx.compose.foundation.text.HorizontalScrollLayoutModifier r7 = new androidx.compose.foundation.text.HorizontalScrollLayoutModifier
            r7.<init>(r5, r1, r6, r8)
            androidx.compose.ui.layout.LayoutModifier r7 = (androidx.compose.ui.layout.LayoutModifier) r7
            goto L3e
        L31:
            kotlin.NoWhenBranchMatchedException r4 = new kotlin.NoWhenBranchMatchedException
            r4.<init>()
            throw r4
        L37:
            androidx.compose.foundation.text.VerticalScrollLayoutModifier r7 = new androidx.compose.foundation.text.VerticalScrollLayoutModifier
            r7.<init>(r5, r1, r6, r8)
            androidx.compose.ui.layout.LayoutModifier r7 = (androidx.compose.ui.layout.LayoutModifier) r7
        L3e:
            androidx.compose.ui.Modifier r4 = androidx.compose.ui.draw.ClipKt.clipToBounds(r4)
            androidx.compose.ui.Modifier r7 = (androidx.compose.ui.Modifier) r7
            androidx.compose.ui.Modifier r4 = r4.then(r7)
            return r4
    }

    public static final androidx.compose.ui.Modifier textFieldScrollable(androidx.compose.ui.Modifier r2, androidx.compose.foundation.text.TextFieldScrollerPosition r3, androidx.compose.foundation.interaction.MutableInteractionSource r4, boolean r5) {
            boolean r0 = androidx.compose.ui.platform.InspectableValueKt.isDebugInspectorInfoEnabled()
            if (r0 == 0) goto Le
            androidx.compose.foundation.text.TextFieldScrollKt$textFieldScrollable$$inlined$debugInspectorInfo$1 r0 = new androidx.compose.foundation.text.TextFieldScrollKt$textFieldScrollable$$inlined$debugInspectorInfo$1
            r0.<init>(r3, r4, r5)
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            goto L12
        Le:
            kotlin.jvm.functions.Function1 r0 = androidx.compose.ui.platform.InspectableValueKt.getNoInspectorInfo()
        L12:
            androidx.compose.foundation.text.TextFieldScrollKt$textFieldScrollable$2 r1 = new androidx.compose.foundation.text.TextFieldScrollKt$textFieldScrollable$2
            r1.<init>(r3, r5, r4)
            kotlin.jvm.functions.Function3 r1 = (kotlin.jvm.functions.Function3) r1
            androidx.compose.ui.Modifier r2 = androidx.compose.ui.ComposedModifierKt.composed(r2, r0, r1)
            return r2
    }

    public static /* synthetic */ androidx.compose.ui.Modifier textFieldScrollable$default(androidx.compose.ui.Modifier r0, androidx.compose.foundation.text.TextFieldScrollerPosition r1, androidx.compose.foundation.interaction.MutableInteractionSource r2, boolean r3, int r4, java.lang.Object r5) {
            r5 = r4 & 2
            if (r5 == 0) goto L5
            r2 = 0
        L5:
            r4 = r4 & 4
            if (r4 == 0) goto La
            r3 = 1
        La:
            androidx.compose.ui.Modifier r0 = textFieldScrollable(r0, r1, r2, r3)
            return r0
    }
}
