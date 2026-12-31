package androidx.compose.ui.focus;
/* compiled from: FocusOrderModifier.kt */
@kotlin.Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a%\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0007\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0007\u001a\u00020\bH\u0007\u001a-\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0007\u001a\u00020\b2\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0007¨\u0006\t"}, d2 = {"focusOrder", "Landroidx/compose/ui/Modifier;", "focusOrderReceiver", "Lkotlin/Function1;", "Landroidx/compose/ui/focus/FocusOrder;", "", "Lkotlin/ExtensionFunctionType;", "focusRequester", "Landroidx/compose/ui/focus/FocusRequester;", "ui_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class FocusOrderModifierKt {
    @kotlin.Deprecated(message = "Use focusRequester() instead", replaceWith = @kotlin.ReplaceWith(expression = "this.focusRequester(focusRequester)", imports = {"androidx.compose.ui.focus.focusRequester"}))
    public static final androidx.compose.ui.Modifier focusOrder(androidx.compose.ui.Modifier r0, androidx.compose.ui.focus.FocusRequester r1) {
            androidx.compose.ui.Modifier r0 = androidx.compose.ui.focus.FocusRequesterModifierKt.focusRequester(r0, r1)
            return r0
    }

    @kotlin.Deprecated(message = "Use focusProperties() and focusRequester() instead", replaceWith = @kotlin.ReplaceWith(expression = "this.focusRequester(focusRequester).focusProperties(focusOrderReceiver)", imports = {"androidx.compose.ui.focus.focusProperties, androidx.compose.ui.focus.focusRequester"}))
    public static final androidx.compose.ui.Modifier focusOrder(androidx.compose.ui.Modifier r1, androidx.compose.ui.focus.FocusRequester r2, kotlin.jvm.functions.Function1<? super androidx.compose.ui.focus.FocusOrder, kotlin.Unit> r3) {
            androidx.compose.ui.focus.FocusOrderToProperties r0 = new androidx.compose.ui.focus.FocusOrderToProperties
            r0.<init>(r3)
            androidx.compose.ui.Modifier r1 = androidx.compose.ui.focus.FocusRequesterModifierKt.focusRequester(r1, r2)
            androidx.compose.ui.focus.FocusOrderModifierKt$focusOrder$2 r2 = new androidx.compose.ui.focus.FocusOrderModifierKt$focusOrder$2
            r2.<init>(r0)
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            androidx.compose.ui.Modifier r1 = androidx.compose.ui.focus.FocusPropertiesKt.focusProperties(r1, r2)
            return r1
    }

    @kotlin.Deprecated(message = "Use focusProperties() instead", replaceWith = @kotlin.ReplaceWith(expression = "this.focusProperties(focusOrderReceiver)", imports = {"androidx.compose.ui.focus.focusProperties"}))
    public static final androidx.compose.ui.Modifier focusOrder(androidx.compose.ui.Modifier r1, kotlin.jvm.functions.Function1<? super androidx.compose.ui.focus.FocusOrder, kotlin.Unit> r2) {
            androidx.compose.ui.focus.FocusOrderToProperties r0 = new androidx.compose.ui.focus.FocusOrderToProperties
            r0.<init>(r2)
            androidx.compose.ui.focus.FocusOrderModifierKt$focusOrder$1 r2 = new androidx.compose.ui.focus.FocusOrderModifierKt$focusOrder$1
            r2.<init>(r0)
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            androidx.compose.ui.Modifier r1 = androidx.compose.ui.focus.FocusPropertiesKt.focusProperties(r1, r2)
            return r1
    }
}
