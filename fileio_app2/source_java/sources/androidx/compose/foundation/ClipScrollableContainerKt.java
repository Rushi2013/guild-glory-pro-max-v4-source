package androidx.compose.foundation;
/* compiled from: ClipScrollableContainer.kt */
@kotlin.Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\u001a\u0014\u0010\b\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\t\u001a\u00020\nH\u0007\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0016\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0006\u001a\u0004\b\u0004\u0010\u0005\"\u000e\u0010\u0007\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"HorizontalScrollableClipModifier", "Landroidx/compose/ui/Modifier;", "MaxSupportedElevation", "Landroidx/compose/ui/unit/Dp;", "getMaxSupportedElevation", "()F", "F", "VerticalScrollableClipModifier", "clipScrollableContainer", "orientation", "Landroidx/compose/foundation/gestures/Orientation;", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ClipScrollableContainerKt {
    private static final androidx.compose.ui.Modifier HorizontalScrollableClipModifier = null;
    private static final float MaxSupportedElevation = 0.0f;
    private static final androidx.compose.ui.Modifier VerticalScrollableClipModifier = null;

    static {
            r0 = 30
            float r0 = (float) r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.foundation.ClipScrollableContainerKt.MaxSupportedElevation = r0
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            androidx.compose.foundation.ClipScrollableContainerKt$HorizontalScrollableClipModifier$1 r1 = new androidx.compose.foundation.ClipScrollableContainerKt$HorizontalScrollableClipModifier$1
            r1.<init>()
            androidx.compose.ui.graphics.Shape r1 = (androidx.compose.ui.graphics.Shape) r1
            androidx.compose.ui.Modifier r0 = androidx.compose.ui.draw.ClipKt.clip(r0, r1)
            androidx.compose.foundation.ClipScrollableContainerKt.HorizontalScrollableClipModifier = r0
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            androidx.compose.foundation.ClipScrollableContainerKt$VerticalScrollableClipModifier$1 r1 = new androidx.compose.foundation.ClipScrollableContainerKt$VerticalScrollableClipModifier$1
            r1.<init>()
            androidx.compose.ui.graphics.Shape r1 = (androidx.compose.ui.graphics.Shape) r1
            androidx.compose.ui.Modifier r0 = androidx.compose.ui.draw.ClipKt.clip(r0, r1)
            androidx.compose.foundation.ClipScrollableContainerKt.VerticalScrollableClipModifier = r0
            return
    }

    public static final androidx.compose.ui.Modifier clipScrollableContainer(androidx.compose.ui.Modifier r1, androidx.compose.foundation.gestures.Orientation r2) {
            androidx.compose.foundation.gestures.Orientation r0 = androidx.compose.foundation.gestures.Orientation.Vertical
            if (r2 != r0) goto L7
            androidx.compose.ui.Modifier r2 = androidx.compose.foundation.ClipScrollableContainerKt.VerticalScrollableClipModifier
            goto L9
        L7:
            androidx.compose.ui.Modifier r2 = androidx.compose.foundation.ClipScrollableContainerKt.HorizontalScrollableClipModifier
        L9:
            androidx.compose.ui.Modifier r1 = r1.then(r2)
            return r1
    }

    public static final float getMaxSupportedElevation() {
            float r0 = androidx.compose.foundation.ClipScrollableContainerKt.MaxSupportedElevation
            return r0
    }
}
