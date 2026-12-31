package androidx.compose.foundation;
/* compiled from: Focusable.kt */
@kotlin.Metadata(d1 = {"\u0000%\n\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0001\u001a\f\u0010\u0005\u001a\u00020\u0006*\u00020\u0006H\u0007\u001a\"\u0010\u0007\u001a\u00020\u0006*\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0007\u001a\u001e\u0010\f\u001a\u00020\u0006*\u00020\u00062\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0000\"\u0010\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"FocusableInNonTouchModeElement", "androidx/compose/foundation/FocusableKt$FocusableInNonTouchModeElement$1", "Landroidx/compose/foundation/FocusableKt$FocusableInNonTouchModeElement$1;", "focusGroupInspectorInfo", "Landroidx/compose/ui/platform/InspectableModifier;", "focusGroup", "Landroidx/compose/ui/Modifier;", "focusable", "enabled", "", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "focusableInNonTouchMode", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class FocusableKt {
    private static final androidx.compose.foundation.FocusableKt$FocusableInNonTouchModeElement$1 FocusableInNonTouchModeElement = null;
    private static final androidx.compose.ui.platform.InspectableModifier focusGroupInspectorInfo = null;

    static {
            androidx.compose.ui.platform.InspectableModifier r0 = new androidx.compose.ui.platform.InspectableModifier
            boolean r1 = androidx.compose.ui.platform.InspectableValueKt.isDebugInspectorInfoEnabled()
            if (r1 == 0) goto L10
            androidx.compose.foundation.FocusableKt$special$$inlined$debugInspectorInfo$1 r1 = new androidx.compose.foundation.FocusableKt$special$$inlined$debugInspectorInfo$1
            r1.<init>()
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            goto L14
        L10:
            kotlin.jvm.functions.Function1 r1 = androidx.compose.ui.platform.InspectableValueKt.getNoInspectorInfo()
        L14:
            r0.<init>(r1)
            androidx.compose.foundation.FocusableKt.focusGroupInspectorInfo = r0
            androidx.compose.foundation.FocusableKt$FocusableInNonTouchModeElement$1 r0 = new androidx.compose.foundation.FocusableKt$FocusableInNonTouchModeElement$1
            r0.<init>()
            androidx.compose.foundation.FocusableKt.FocusableInNonTouchModeElement = r0
            return
    }

    public static final androidx.compose.ui.Modifier focusGroup(androidx.compose.ui.Modifier r1) {
            androidx.compose.ui.platform.InspectableModifier r0 = androidx.compose.foundation.FocusableKt.focusGroupInspectorInfo
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            androidx.compose.ui.Modifier r1 = r1.then(r0)
            androidx.compose.foundation.FocusableKt$focusGroup$1 r0 = androidx.compose.foundation.FocusableKt$focusGroup$1.INSTANCE
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            androidx.compose.ui.Modifier r1 = androidx.compose.ui.focus.FocusPropertiesKt.focusProperties(r1, r0)
            androidx.compose.ui.Modifier r1 = androidx.compose.ui.focus.FocusModifierKt.focusTarget(r1)
            return r1
    }

    public static final androidx.compose.ui.Modifier focusable(androidx.compose.ui.Modifier r0, boolean r1, androidx.compose.foundation.interaction.MutableInteractionSource r2) {
            if (r1 == 0) goto La
            androidx.compose.foundation.FocusableElement r1 = new androidx.compose.foundation.FocusableElement
            r1.<init>(r2)
            androidx.compose.ui.Modifier r1 = (androidx.compose.ui.Modifier) r1
            goto Le
        La:
            androidx.compose.ui.Modifier$Companion r1 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r1 = (androidx.compose.ui.Modifier) r1
        Le:
            androidx.compose.ui.Modifier r0 = r0.then(r1)
            return r0
    }

    public static /* synthetic */ androidx.compose.ui.Modifier focusable$default(androidx.compose.ui.Modifier r0, boolean r1, androidx.compose.foundation.interaction.MutableInteractionSource r2, int r3, java.lang.Object r4) {
            r4 = r3 & 1
            if (r4 == 0) goto L5
            r1 = 1
        L5:
            r3 = r3 & 2
            if (r3 == 0) goto La
            r2 = 0
        La:
            androidx.compose.ui.Modifier r0 = focusable(r0, r1, r2)
            return r0
    }

    public static final androidx.compose.ui.Modifier focusableInNonTouchMode(androidx.compose.ui.Modifier r1, boolean r2, androidx.compose.foundation.interaction.MutableInteractionSource r3) {
            if (r2 == 0) goto L5
            androidx.compose.foundation.FocusableKt$FocusableInNonTouchModeElement$1 r0 = androidx.compose.foundation.FocusableKt.FocusableInNonTouchModeElement
            goto L7
        L5:
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
        L7:
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            androidx.compose.ui.Modifier r1 = r1.then(r0)
            androidx.compose.ui.Modifier r1 = focusable(r1, r2, r3)
            return r1
    }
}
