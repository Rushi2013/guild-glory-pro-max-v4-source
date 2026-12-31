package androidx.compose.foundation;
/* compiled from: Indication.kt */
@kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bÂ\u0002\u0018\u00002\u00020\u0001:\u0001\rB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0013\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0096\u0002J\b\u0010\u000b\u001a\u00020\fH\u0016¨\u0006\u000e"}, d2 = {"Landroidx/compose/foundation/DefaultDebugIndication;", "Landroidx/compose/foundation/IndicationNodeFactory;", "()V", "create", "Landroidx/compose/ui/node/DelegatableNode;", "interactionSource", "Landroidx/compose/foundation/interaction/InteractionSource;", "equals", "", "other", "", "hashCode", "", "DefaultDebugIndicationInstance", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class DefaultDebugIndication implements androidx.compose.foundation.IndicationNodeFactory {
    public static final androidx.compose.foundation.DefaultDebugIndication INSTANCE = null;

    /* compiled from: Indication.kt */
    @kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\n\u001a\u00020\u000bH\u0016J\f\u0010\f\u001a\u00020\u000b*\u00020\rH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Landroidx/compose/foundation/DefaultDebugIndication$DefaultDebugIndicationInstance;", "Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/ui/node/DrawModifierNode;", "interactionSource", "Landroidx/compose/foundation/interaction/InteractionSource;", "(Landroidx/compose/foundation/interaction/InteractionSource;)V", "isFocused", "", "isHovered", "isPressed", "onAttach", "", "draw", "Landroidx/compose/ui/graphics/drawscope/ContentDrawScope;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    private static final class DefaultDebugIndicationInstance extends androidx.compose.ui.Modifier.Node implements androidx.compose.ui.node.DrawModifierNode {
        private final androidx.compose.foundation.interaction.InteractionSource interactionSource;
        private boolean isFocused;
        private boolean isHovered;
        private boolean isPressed;

        public DefaultDebugIndicationInstance(androidx.compose.foundation.interaction.InteractionSource r1) {
                r0 = this;
                r0.<init>()
                r0.interactionSource = r1
                return
        }

        public static final /* synthetic */ androidx.compose.foundation.interaction.InteractionSource access$getInteractionSource$p(androidx.compose.foundation.DefaultDebugIndication.DefaultDebugIndicationInstance r0) {
                androidx.compose.foundation.interaction.InteractionSource r0 = r0.interactionSource
                return r0
        }

        public static final /* synthetic */ boolean access$isFocused$p(androidx.compose.foundation.DefaultDebugIndication.DefaultDebugIndicationInstance r0) {
                boolean r0 = r0.isFocused
                return r0
        }

        public static final /* synthetic */ boolean access$isHovered$p(androidx.compose.foundation.DefaultDebugIndication.DefaultDebugIndicationInstance r0) {
                boolean r0 = r0.isHovered
                return r0
        }

        public static final /* synthetic */ boolean access$isPressed$p(androidx.compose.foundation.DefaultDebugIndication.DefaultDebugIndicationInstance r0) {
                boolean r0 = r0.isPressed
                return r0
        }

        public static final /* synthetic */ void access$setFocused$p(androidx.compose.foundation.DefaultDebugIndication.DefaultDebugIndicationInstance r0, boolean r1) {
                r0.isFocused = r1
                return
        }

        public static final /* synthetic */ void access$setHovered$p(androidx.compose.foundation.DefaultDebugIndication.DefaultDebugIndicationInstance r0, boolean r1) {
                r0.isHovered = r1
                return
        }

        public static final /* synthetic */ void access$setPressed$p(androidx.compose.foundation.DefaultDebugIndication.DefaultDebugIndicationInstance r0, boolean r1) {
                r0.isPressed = r1
                return
        }

        @Override // androidx.compose.ui.node.DrawModifierNode
        public void draw(androidx.compose.ui.graphics.drawscope.ContentDrawScope r15) {
                r14 = this;
                r15.drawContent()
                boolean r0 = r14.isPressed
                if (r0 == 0) goto L2d
                r1 = r15
                androidx.compose.ui.graphics.drawscope.DrawScope r1 = (androidx.compose.ui.graphics.drawscope.DrawScope) r1
                androidx.compose.ui.graphics.Color$Companion r0 = androidx.compose.ui.graphics.Color.Companion
                long r2 = r0.m3866getBlack0d7_KjU()
                r8 = 14
                r9 = 0
                r4 = 1050253722(0x3e99999a, float:0.3)
                r5 = 0
                r6 = 0
                r7 = 0
                long r2 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r2, r4, r5, r6, r7, r8, r9)
                long r6 = r15.mo4396getSizeNHjbRc()
                r12 = 122(0x7a, float:1.71E-43)
                r13 = 0
                r4 = 0
                r8 = 0
                r10 = 0
                r11 = 0
                androidx.compose.ui.graphics.drawscope.DrawScope.m4390drawRectnJ9OG0$default(r1, r2, r4, r6, r8, r9, r10, r11, r12, r13)
                goto L5a
            L2d:
                boolean r0 = r14.isHovered
                if (r0 != 0) goto L35
                boolean r0 = r14.isFocused
                if (r0 == 0) goto L5a
            L35:
                r1 = r15
                androidx.compose.ui.graphics.drawscope.DrawScope r1 = (androidx.compose.ui.graphics.drawscope.DrawScope) r1
                androidx.compose.ui.graphics.Color$Companion r0 = androidx.compose.ui.graphics.Color.Companion
                long r2 = r0.m3866getBlack0d7_KjU()
                r8 = 14
                r9 = 0
                r4 = 1036831949(0x3dcccccd, float:0.1)
                r5 = 0
                r6 = 0
                r7 = 0
                long r2 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r2, r4, r5, r6, r7, r8, r9)
                long r6 = r15.mo4396getSizeNHjbRc()
                r12 = 122(0x7a, float:1.71E-43)
                r13 = 0
                r4 = 0
                r8 = 0
                r10 = 0
                r11 = 0
                androidx.compose.ui.graphics.drawscope.DrawScope.m4390drawRectnJ9OG0$default(r1, r2, r4, r6, r8, r9, r10, r11, r12, r13)
            L5a:
                return
        }

        @Override // androidx.compose.ui.Modifier.Node
        public void onAttach() {
                r6 = this;
                kotlinx.coroutines.CoroutineScope r0 = r6.getCoroutineScope()
                androidx.compose.foundation.DefaultDebugIndication$DefaultDebugIndicationInstance$onAttach$1 r1 = new androidx.compose.foundation.DefaultDebugIndication$DefaultDebugIndicationInstance$onAttach$1
                r2 = 0
                r1.<init>(r6, r2)
                r3 = r1
                kotlin.jvm.functions.Function2 r3 = (kotlin.jvm.functions.Function2) r3
                r4 = 3
                r5 = 0
                r1 = 0
                kotlinx.coroutines.BuildersKt.launch$default(r0, r1, r2, r3, r4, r5)
                return
        }
    }

    static {
            androidx.compose.foundation.DefaultDebugIndication r0 = new androidx.compose.foundation.DefaultDebugIndication
            r0.<init>()
            androidx.compose.foundation.DefaultDebugIndication.INSTANCE = r0
            return
    }

    private DefaultDebugIndication() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // androidx.compose.foundation.IndicationNodeFactory
    public androidx.compose.ui.node.DelegatableNode create(androidx.compose.foundation.interaction.InteractionSource r2) {
            r1 = this;
            androidx.compose.foundation.DefaultDebugIndication$DefaultDebugIndicationInstance r0 = new androidx.compose.foundation.DefaultDebugIndication$DefaultDebugIndicationInstance
            r0.<init>(r2)
            androidx.compose.ui.node.DelegatableNode r0 = (androidx.compose.ui.node.DelegatableNode) r0
            return r0
    }

    @Override // androidx.compose.foundation.IndicationNodeFactory
    public boolean equals(java.lang.Object r1) {
            r0 = this;
            if (r1 != r0) goto L4
            r1 = 1
            goto L5
        L4:
            r1 = 0
        L5:
            return r1
    }

    @Override // androidx.compose.foundation.IndicationNodeFactory
    public int hashCode() {
            r1 = this;
            r0 = -1
            return r0
    }
}
