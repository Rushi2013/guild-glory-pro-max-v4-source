package androidx.compose.foundation.layout;
/* compiled from: Intrinsic.kt */
@kotlin.Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0007\u001a\u0014\u0010\u0004\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0007\u001a\u0014\u0010\u0005\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0007\u001a\u0014\u0010\u0006\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0007¨\u0006\u0007"}, d2 = {"height", "Landroidx/compose/ui/Modifier;", "intrinsicSize", "Landroidx/compose/foundation/layout/IntrinsicSize;", "requiredHeight", "requiredWidth", "width", "foundation-layout_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class IntrinsicKt {
    public static final androidx.compose.ui.Modifier height(androidx.compose.ui.Modifier r3, androidx.compose.foundation.layout.IntrinsicSize r4) {
            androidx.compose.foundation.layout.IntrinsicHeightElement r0 = new androidx.compose.foundation.layout.IntrinsicHeightElement
            boolean r1 = androidx.compose.ui.platform.InspectableValueKt.isDebugInspectorInfoEnabled()
            if (r1 == 0) goto L10
            androidx.compose.foundation.layout.IntrinsicKt$height$$inlined$debugInspectorInfo$1 r1 = new androidx.compose.foundation.layout.IntrinsicKt$height$$inlined$debugInspectorInfo$1
            r1.<init>(r4)
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            goto L14
        L10:
            kotlin.jvm.functions.Function1 r1 = androidx.compose.ui.platform.InspectableValueKt.getNoInspectorInfo()
        L14:
            r2 = 1
            r0.<init>(r4, r2, r1)
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            androidx.compose.ui.Modifier r3 = r3.then(r0)
            return r3
    }

    public static final androidx.compose.ui.Modifier requiredHeight(androidx.compose.ui.Modifier r3, androidx.compose.foundation.layout.IntrinsicSize r4) {
            androidx.compose.foundation.layout.IntrinsicHeightElement r0 = new androidx.compose.foundation.layout.IntrinsicHeightElement
            boolean r1 = androidx.compose.ui.platform.InspectableValueKt.isDebugInspectorInfoEnabled()
            if (r1 == 0) goto L10
            androidx.compose.foundation.layout.IntrinsicKt$requiredHeight$$inlined$debugInspectorInfo$1 r1 = new androidx.compose.foundation.layout.IntrinsicKt$requiredHeight$$inlined$debugInspectorInfo$1
            r1.<init>(r4)
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            goto L14
        L10:
            kotlin.jvm.functions.Function1 r1 = androidx.compose.ui.platform.InspectableValueKt.getNoInspectorInfo()
        L14:
            r2 = 0
            r0.<init>(r4, r2, r1)
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            androidx.compose.ui.Modifier r3 = r3.then(r0)
            return r3
    }

    public static final androidx.compose.ui.Modifier requiredWidth(androidx.compose.ui.Modifier r3, androidx.compose.foundation.layout.IntrinsicSize r4) {
            androidx.compose.foundation.layout.IntrinsicWidthElement r0 = new androidx.compose.foundation.layout.IntrinsicWidthElement
            boolean r1 = androidx.compose.ui.platform.InspectableValueKt.isDebugInspectorInfoEnabled()
            if (r1 == 0) goto L10
            androidx.compose.foundation.layout.IntrinsicKt$requiredWidth$$inlined$debugInspectorInfo$1 r1 = new androidx.compose.foundation.layout.IntrinsicKt$requiredWidth$$inlined$debugInspectorInfo$1
            r1.<init>(r4)
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            goto L14
        L10:
            kotlin.jvm.functions.Function1 r1 = androidx.compose.ui.platform.InspectableValueKt.getNoInspectorInfo()
        L14:
            r2 = 0
            r0.<init>(r4, r2, r1)
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            androidx.compose.ui.Modifier r3 = r3.then(r0)
            return r3
    }

    public static final androidx.compose.ui.Modifier width(androidx.compose.ui.Modifier r3, androidx.compose.foundation.layout.IntrinsicSize r4) {
            androidx.compose.foundation.layout.IntrinsicWidthElement r0 = new androidx.compose.foundation.layout.IntrinsicWidthElement
            boolean r1 = androidx.compose.ui.platform.InspectableValueKt.isDebugInspectorInfoEnabled()
            if (r1 == 0) goto L10
            androidx.compose.foundation.layout.IntrinsicKt$width$$inlined$debugInspectorInfo$1 r1 = new androidx.compose.foundation.layout.IntrinsicKt$width$$inlined$debugInspectorInfo$1
            r1.<init>(r4)
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            goto L14
        L10:
            kotlin.jvm.functions.Function1 r1 = androidx.compose.ui.platform.InspectableValueKt.getNoInspectorInfo()
        L14:
            r2 = 1
            r0.<init>(r4, r2, r1)
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            androidx.compose.ui.Modifier r3 = r3.then(r0)
            return r3
    }
}
