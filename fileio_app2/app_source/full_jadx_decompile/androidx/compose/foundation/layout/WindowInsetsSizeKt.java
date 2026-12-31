package androidx.compose.foundation.layout;
/* compiled from: WindowInsetsSize.kt */
@kotlin.Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0007\u001a\u0014\u0010\u0004\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0007\u001a\u0014\u0010\u0005\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0007\u001a\u0014\u0010\u0006\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0007¨\u0006\u0007"}, d2 = {"windowInsetsBottomHeight", "Landroidx/compose/ui/Modifier;", "insets", "Landroidx/compose/foundation/layout/WindowInsets;", "windowInsetsEndWidth", "windowInsetsStartWidth", "windowInsetsTopHeight", "foundation-layout_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class WindowInsetsSizeKt {
    public static final androidx.compose.ui.Modifier windowInsetsBottomHeight(androidx.compose.ui.Modifier r3, androidx.compose.foundation.layout.WindowInsets r4) {
            androidx.compose.foundation.layout.DerivedHeightModifier r0 = new androidx.compose.foundation.layout.DerivedHeightModifier
            boolean r1 = androidx.compose.ui.platform.InspectableValueKt.isDebugInspectorInfoEnabled()
            if (r1 == 0) goto L10
            androidx.compose.foundation.layout.WindowInsetsSizeKt$windowInsetsBottomHeight$$inlined$debugInspectorInfo$1 r1 = new androidx.compose.foundation.layout.WindowInsetsSizeKt$windowInsetsBottomHeight$$inlined$debugInspectorInfo$1
            r1.<init>(r4)
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            goto L14
        L10:
            kotlin.jvm.functions.Function1 r1 = androidx.compose.ui.platform.InspectableValueKt.getNoInspectorInfo()
        L14:
            androidx.compose.foundation.layout.WindowInsetsSizeKt$windowInsetsBottomHeight$2 r2 = androidx.compose.foundation.layout.WindowInsetsSizeKt$windowInsetsBottomHeight$2.INSTANCE
            kotlin.jvm.functions.Function2 r2 = (kotlin.jvm.functions.Function2) r2
            r0.<init>(r4, r1, r2)
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            androidx.compose.ui.Modifier r3 = r3.then(r0)
            return r3
    }

    public static final androidx.compose.ui.Modifier windowInsetsEndWidth(androidx.compose.ui.Modifier r3, androidx.compose.foundation.layout.WindowInsets r4) {
            androidx.compose.foundation.layout.DerivedWidthModifier r0 = new androidx.compose.foundation.layout.DerivedWidthModifier
            boolean r1 = androidx.compose.ui.platform.InspectableValueKt.isDebugInspectorInfoEnabled()
            if (r1 == 0) goto L10
            androidx.compose.foundation.layout.WindowInsetsSizeKt$windowInsetsEndWidth$$inlined$debugInspectorInfo$1 r1 = new androidx.compose.foundation.layout.WindowInsetsSizeKt$windowInsetsEndWidth$$inlined$debugInspectorInfo$1
            r1.<init>(r4)
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            goto L14
        L10:
            kotlin.jvm.functions.Function1 r1 = androidx.compose.ui.platform.InspectableValueKt.getNoInspectorInfo()
        L14:
            androidx.compose.foundation.layout.WindowInsetsSizeKt$windowInsetsEndWidth$2 r2 = androidx.compose.foundation.layout.WindowInsetsSizeKt$windowInsetsEndWidth$2.INSTANCE
            kotlin.jvm.functions.Function3 r2 = (kotlin.jvm.functions.Function3) r2
            r0.<init>(r4, r1, r2)
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            androidx.compose.ui.Modifier r3 = r3.then(r0)
            return r3
    }

    public static final androidx.compose.ui.Modifier windowInsetsStartWidth(androidx.compose.ui.Modifier r3, androidx.compose.foundation.layout.WindowInsets r4) {
            androidx.compose.foundation.layout.DerivedWidthModifier r0 = new androidx.compose.foundation.layout.DerivedWidthModifier
            boolean r1 = androidx.compose.ui.platform.InspectableValueKt.isDebugInspectorInfoEnabled()
            if (r1 == 0) goto L10
            androidx.compose.foundation.layout.WindowInsetsSizeKt$windowInsetsStartWidth$$inlined$debugInspectorInfo$1 r1 = new androidx.compose.foundation.layout.WindowInsetsSizeKt$windowInsetsStartWidth$$inlined$debugInspectorInfo$1
            r1.<init>(r4)
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            goto L14
        L10:
            kotlin.jvm.functions.Function1 r1 = androidx.compose.ui.platform.InspectableValueKt.getNoInspectorInfo()
        L14:
            androidx.compose.foundation.layout.WindowInsetsSizeKt$windowInsetsStartWidth$2 r2 = androidx.compose.foundation.layout.WindowInsetsSizeKt$windowInsetsStartWidth$2.INSTANCE
            kotlin.jvm.functions.Function3 r2 = (kotlin.jvm.functions.Function3) r2
            r0.<init>(r4, r1, r2)
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            androidx.compose.ui.Modifier r3 = r3.then(r0)
            return r3
    }

    public static final androidx.compose.ui.Modifier windowInsetsTopHeight(androidx.compose.ui.Modifier r3, androidx.compose.foundation.layout.WindowInsets r4) {
            androidx.compose.foundation.layout.DerivedHeightModifier r0 = new androidx.compose.foundation.layout.DerivedHeightModifier
            boolean r1 = androidx.compose.ui.platform.InspectableValueKt.isDebugInspectorInfoEnabled()
            if (r1 == 0) goto L10
            androidx.compose.foundation.layout.WindowInsetsSizeKt$windowInsetsTopHeight$$inlined$debugInspectorInfo$1 r1 = new androidx.compose.foundation.layout.WindowInsetsSizeKt$windowInsetsTopHeight$$inlined$debugInspectorInfo$1
            r1.<init>(r4)
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            goto L14
        L10:
            kotlin.jvm.functions.Function1 r1 = androidx.compose.ui.platform.InspectableValueKt.getNoInspectorInfo()
        L14:
            androidx.compose.foundation.layout.WindowInsetsSizeKt$windowInsetsTopHeight$2 r2 = androidx.compose.foundation.layout.WindowInsetsSizeKt$windowInsetsTopHeight$2.INSTANCE
            kotlin.jvm.functions.Function2 r2 = (kotlin.jvm.functions.Function2) r2
            r0.<init>(r4, r1, r2)
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            androidx.compose.ui.Modifier r3 = r3.then(r0)
            return r3
    }
}
