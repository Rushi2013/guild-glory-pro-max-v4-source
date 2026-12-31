package androidx.compose.foundation.contextmenu;
/* compiled from: ContextMenuUi.android.kt */
@kotlin.Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0007\b\u0000¢\u0006\u0002\u0010\u0002J\u0017\u0010\f\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\nH\u0000¢\u0006\u0002\b\u0010Jl\u0010\u0011\u001a\u00020\n2\u0011\u0010\u0012\u001a\r\u0012\u0004\u0012\u00020\u00140\u0013¢\u0006\u0002\b\u000b2\b\b\u0002\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u00182*\b\u0002\u0010\u0019\u001a$\u0012\u0013\u0012\u00110\u001a¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u00020\n\u0018\u00010\u0005¢\u0006\u0002\b\u000b2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\n0\u0013¢\u0006\u0002\u0010\u001dR4\u0010\u0003\u001a(\u0012$\u0012\"\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0005¢\u0006\u0002\b\u000b0\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Landroidx/compose/foundation/contextmenu/ContextMenuScope;", "", "()V", "composables", "Landroidx/compose/runtime/snapshots/SnapshotStateList;", "Lkotlin/Function1;", "Landroidx/compose/foundation/contextmenu/ContextMenuColors;", "Lkotlin/ParameterName;", "name", "colors", "", "Landroidx/compose/runtime/Composable;", "Content", "Content$foundation_release", "(Landroidx/compose/foundation/contextmenu/ContextMenuColors;Landroidx/compose/runtime/Composer;I)V", "clear", "clear$foundation_release", "item", "label", "Lkotlin/Function0;", "", "modifier", "Landroidx/compose/ui/Modifier;", "enabled", "", "leadingIcon", "Landroidx/compose/ui/graphics/Color;", "iconColor", "onClick", "(Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function0;)V", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ContextMenuScope {
    public static final int $stable = 0;
    private final androidx.compose.runtime.snapshots.SnapshotStateList<kotlin.jvm.functions.Function3<androidx.compose.foundation.contextmenu.ContextMenuColors, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>> composables;

    static {
            return
    }

    public ContextMenuScope() {
            r1 = this;
            r1.<init>()
            androidx.compose.runtime.snapshots.SnapshotStateList r0 = androidx.compose.runtime.SnapshotStateKt.mutableStateListOf()
            r1.composables = r0
            return
    }

    public static /* synthetic */ void item$default(androidx.compose.foundation.contextmenu.ContextMenuScope r6, kotlin.jvm.functions.Function2 r7, androidx.compose.ui.Modifier r8, boolean r9, kotlin.jvm.functions.Function3 r10, kotlin.jvm.functions.Function0 r11, int r12, java.lang.Object r13) {
            r13 = r12 & 2
            if (r13 == 0) goto L8
            androidx.compose.ui.Modifier$Companion r8 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r8 = (androidx.compose.ui.Modifier) r8
        L8:
            r2 = r8
            r8 = r12 & 4
            if (r8 == 0) goto Le
            r9 = 1
        Le:
            r3 = r9
            r8 = r12 & 8
            if (r8 == 0) goto L14
            r10 = 0
        L14:
            r4 = r10
            r0 = r6
            r1 = r7
            r5 = r11
            r0.item(r1, r2, r3, r4, r5)
            return
    }

    public final void Content$foundation_release(androidx.compose.foundation.contextmenu.ContextMenuColors r7, androidx.compose.runtime.Composer r8, int r9) {
            r6 = this;
            r0 = 1320309496(0x4eb252f8, float:1.495891E9)
            androidx.compose.runtime.Composer r8 = r8.startRestartGroup(r0)
            java.lang.String r1 = "C(Content)*234@8533L18:ContextMenuUi.android.kt#3xeu6s"
            androidx.compose.runtime.ComposerKt.sourceInformation(r8, r1)
            r1 = r9 & 6
            if (r1 != 0) goto L1b
            boolean r1 = r8.changed(r7)
            if (r1 == 0) goto L18
            r1 = 4
            goto L19
        L18:
            r1 = 2
        L19:
            r1 = r1 | r9
            goto L1c
        L1b:
            r1 = r9
        L1c:
            r2 = r9 & 48
            if (r2 != 0) goto L2c
            boolean r2 = r8.changed(r6)
            if (r2 == 0) goto L29
            r2 = 32
            goto L2b
        L29:
            r2 = 16
        L2b:
            r1 = r1 | r2
        L2c:
            r2 = r1 & 19
            r3 = 18
            if (r2 != r3) goto L3d
            boolean r2 = r8.getSkipping()
            if (r2 != 0) goto L39
            goto L3d
        L39:
            r8.skipToGroupEnd()
            goto L6f
        L3d:
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L49
            r2 = -1
            java.lang.String r3 = "androidx.compose.foundation.contextmenu.ContextMenuScope.Content (ContextMenuUi.android.kt:233)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r1, r2, r3)
        L49:
            androidx.compose.runtime.snapshots.SnapshotStateList<kotlin.jvm.functions.Function3<androidx.compose.foundation.contextmenu.ContextMenuColors, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>> r0 = r6.composables
            java.util.List r0 = (java.util.List) r0
            int r2 = r0.size()
            r3 = 0
        L52:
            if (r3 >= r2) goto L66
            java.lang.Object r4 = r0.get(r3)
            kotlin.jvm.functions.Function3 r4 = (kotlin.jvm.functions.Function3) r4
            r5 = r1 & 14
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            r4.invoke(r7, r8, r5)
            int r3 = r3 + 1
            goto L52
        L66:
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L6f
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L6f:
            androidx.compose.runtime.ScopeUpdateScope r8 = r8.endRestartGroup()
            if (r8 == 0) goto L7f
            androidx.compose.foundation.contextmenu.ContextMenuScope$Content$2 r0 = new androidx.compose.foundation.contextmenu.ContextMenuScope$Content$2
            r0.<init>(r6, r7, r9)
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r8.updateScope(r0)
        L7f:
            return
    }

    public final void clear$foundation_release() {
            r1 = this;
            androidx.compose.runtime.snapshots.SnapshotStateList<kotlin.jvm.functions.Function3<androidx.compose.foundation.contextmenu.ContextMenuColors, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>> r0 = r1.composables
            r0.clear()
            return
    }

    public final void item(kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, java.lang.String> r9, androidx.compose.ui.Modifier r10, boolean r11, kotlin.jvm.functions.Function3<? super androidx.compose.ui.graphics.Color, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r12, kotlin.jvm.functions.Function0<kotlin.Unit> r13) {
            r8 = this;
            androidx.compose.runtime.snapshots.SnapshotStateList<kotlin.jvm.functions.Function3<androidx.compose.foundation.contextmenu.ContextMenuColors, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>> r0 = r8.composables
            java.util.Collection r0 = (java.util.Collection) r0
            androidx.compose.foundation.contextmenu.ContextMenuScope$item$1 r7 = new androidx.compose.foundation.contextmenu.ContextMenuScope$item$1
            r1 = r7
            r2 = r9
            r3 = r11
            r4 = r10
            r5 = r12
            r6 = r13
            r1.<init>(r2, r3, r4, r5, r6)
            r9 = 262103052(0xf9f600c, float:1.5715606E-29)
            r10 = 1
            androidx.compose.runtime.internal.ComposableLambda r9 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(r9, r10, r7)
            r0.add(r9)
            return
    }
}
