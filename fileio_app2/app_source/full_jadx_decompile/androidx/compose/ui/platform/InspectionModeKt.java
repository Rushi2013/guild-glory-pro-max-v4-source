package androidx.compose.ui.platform;
/* compiled from: InspectionMode.kt */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\"\u0017\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"LocalInspectionMode", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "", "getLocalInspectionMode", "()Landroidx/compose/runtime/ProvidableCompositionLocal;", "ui_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class InspectionModeKt {
    private static final androidx.compose.runtime.ProvidableCompositionLocal<java.lang.Boolean> LocalInspectionMode = null;

    static {
            androidx.compose.ui.platform.InspectionModeKt$LocalInspectionMode$1 r0 = androidx.compose.ui.platform.InspectionModeKt$LocalInspectionMode$1.INSTANCE
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            androidx.compose.runtime.ProvidableCompositionLocal r0 = androidx.compose.runtime.CompositionLocalKt.staticCompositionLocalOf(r0)
            androidx.compose.ui.platform.InspectionModeKt.LocalInspectionMode = r0
            return
    }

    public static final androidx.compose.runtime.ProvidableCompositionLocal<java.lang.Boolean> getLocalInspectionMode() {
            androidx.compose.runtime.ProvidableCompositionLocal<java.lang.Boolean> r0 = androidx.compose.ui.platform.InspectionModeKt.LocalInspectionMode
            return r0
    }
}
