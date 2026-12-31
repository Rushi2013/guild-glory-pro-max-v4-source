package androidx.compose.ui.focus;
/* compiled from: FocusProperties.kt */
@kotlin.Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u001a#\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006¨\u0006\u0007"}, d2 = {"focusProperties", "Landroidx/compose/ui/Modifier;", "scope", "Lkotlin/Function1;", "Landroidx/compose/ui/focus/FocusProperties;", "", "Lkotlin/ExtensionFunctionType;", "ui_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class FocusPropertiesKt {
    public static final androidx.compose.ui.Modifier focusProperties(androidx.compose.ui.Modifier r2, kotlin.jvm.functions.Function1<? super androidx.compose.ui.focus.FocusProperties, kotlin.Unit> r3) {
            androidx.compose.ui.focus.FocusPropertiesElement r0 = new androidx.compose.ui.focus.FocusPropertiesElement
            androidx.compose.ui.focus.FocusPropertiesKt$sam$androidx_compose_ui_focus_FocusPropertiesScope$0 r1 = new androidx.compose.ui.focus.FocusPropertiesKt$sam$androidx_compose_ui_focus_FocusPropertiesScope$0
            r1.<init>(r3)
            androidx.compose.ui.focus.FocusPropertiesScope r1 = (androidx.compose.ui.focus.FocusPropertiesScope) r1
            r0.<init>(r1)
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            androidx.compose.ui.Modifier r2 = r2.then(r0)
            return r2
    }
}
