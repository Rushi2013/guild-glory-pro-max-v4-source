package androidx.compose.foundation.text.selection;
/* compiled from: SelectionManager.android.kt */
@kotlin.Metadata(d1 = {"\u00008\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\u001a\u001a\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a%\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\n*\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0000\u001a\u0014\u0010\u000e\u001a\u00020\u000f*\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000bH\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0011²\u0006\n\u0010\u0012\u001a\u00020\u0013X\u008a\u008e\u0002"}, d2 = {"isCopyKeyEvent", "", "keyEvent", "Landroidx/compose/ui/input/key/KeyEvent;", "isCopyKeyEvent-ZmokQxo", "(Landroid/view/KeyEvent;)Z", "contextMenuBuilder", "Lkotlin/Function1;", "Landroidx/compose/foundation/contextmenu/ContextMenuScope;", "", "Lkotlin/ExtensionFunctionType;", "Landroidx/compose/foundation/text/selection/SelectionManager;", "state", "Landroidx/compose/foundation/contextmenu/ContextMenuState;", "selectionMagnifier", "Landroidx/compose/ui/Modifier;", "manager", "foundation_release", "magnifierSize", "Landroidx/compose/ui/unit/IntSize;"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class SelectionManager_androidKt {
    public static final kotlin.jvm.functions.Function1<androidx.compose.foundation.contextmenu.ContextMenuScope, kotlin.Unit> contextMenuBuilder(androidx.compose.foundation.text.selection.SelectionManager r1, androidx.compose.foundation.contextmenu.ContextMenuState r2) {
            androidx.compose.foundation.text.selection.SelectionManager_androidKt$contextMenuBuilder$1 r0 = new androidx.compose.foundation.text.selection.SelectionManager_androidKt$contextMenuBuilder$1
            r0.<init>(r2, r1)
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            return r0
    }

    /* renamed from: isCopyKeyEvent-ZmokQxo  reason: not valid java name */
    public static final boolean m1382isCopyKeyEventZmokQxo(android.view.KeyEvent r1) {
            androidx.compose.foundation.text.KeyMapping r0 = androidx.compose.foundation.text.KeyMapping_androidKt.getPlatformDefaultKeyMapping()
            androidx.compose.foundation.text.KeyCommand r1 = r0.mo997mapZmokQxo(r1)
            androidx.compose.foundation.text.KeyCommand r0 = androidx.compose.foundation.text.KeyCommand.COPY
            if (r1 != r0) goto Le
            r1 = 1
            goto Lf
        Le:
            r1 = 0
        Lf:
            return r1
    }

    public static final androidx.compose.ui.Modifier selectionMagnifier(androidx.compose.ui.Modifier r3, androidx.compose.foundation.text.selection.SelectionManager r4) {
            r0 = 0
            r1 = 1
            r2 = 0
            boolean r0 = androidx.compose.foundation.Magnifier_androidKt.isPlatformMagnifierSupported$default(r0, r1, r2)
            if (r0 != 0) goto La
            return r3
        La:
            androidx.compose.foundation.text.selection.SelectionManager_androidKt$selectionMagnifier$1 r0 = new androidx.compose.foundation.text.selection.SelectionManager_androidKt$selectionMagnifier$1
            r0.<init>(r4)
            kotlin.jvm.functions.Function3 r0 = (kotlin.jvm.functions.Function3) r0
            androidx.compose.ui.Modifier r3 = androidx.compose.ui.ComposedModifierKt.composed$default(r3, r2, r0, r1, r2)
            return r3
    }
}
