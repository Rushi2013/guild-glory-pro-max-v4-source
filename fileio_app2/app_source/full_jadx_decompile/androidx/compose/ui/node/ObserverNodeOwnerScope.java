package androidx.compose.ui.node;
/* compiled from: ObserverModifierNode.kt */
@kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0000\u0018\u0000 \n2\u00020\u0001:\u0001\nB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0007R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Landroidx/compose/ui/node/ObserverNodeOwnerScope;", "Landroidx/compose/ui/node/OwnerScope;", "observerNode", "Landroidx/compose/ui/node/ObserverModifierNode;", "(Landroidx/compose/ui/node/ObserverModifierNode;)V", "isValidOwnerScope", "", "()Z", "getObserverNode$ui_release", "()Landroidx/compose/ui/node/ObserverModifierNode;", "Companion", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ObserverNodeOwnerScope implements androidx.compose.ui.node.OwnerScope {
    public static final int $stable = 0;
    public static final androidx.compose.ui.node.ObserverNodeOwnerScope.Companion Companion = null;
    private static final kotlin.jvm.functions.Function1<androidx.compose.ui.node.ObserverNodeOwnerScope, kotlin.Unit> OnObserveReadsChanged = null;
    private final androidx.compose.ui.node.ObserverModifierNode observerNode;

    /* compiled from: ObserverModifierNode.kt */
    @kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R \u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/compose/ui/node/ObserverNodeOwnerScope$Companion;", "", "()V", "OnObserveReadsChanged", "Lkotlin/Function1;", "Landroidx/compose/ui/node/ObserverNodeOwnerScope;", "", "getOnObserveReadsChanged$ui_release", "()Lkotlin/jvm/functions/Function1;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public final kotlin.jvm.functions.Function1<androidx.compose.ui.node.ObserverNodeOwnerScope, kotlin.Unit> getOnObserveReadsChanged$ui_release() {
                r1 = this;
                kotlin.jvm.functions.Function1 r0 = androidx.compose.ui.node.ObserverNodeOwnerScope.access$getOnObserveReadsChanged$cp()
                return r0
        }
    }

    static {
            androidx.compose.ui.node.ObserverNodeOwnerScope$Companion r0 = new androidx.compose.ui.node.ObserverNodeOwnerScope$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.ui.node.ObserverNodeOwnerScope.Companion = r0
            r0 = 8
            androidx.compose.ui.node.ObserverNodeOwnerScope.$stable = r0
            androidx.compose.ui.node.ObserverNodeOwnerScope$Companion$OnObserveReadsChanged$1 r0 = androidx.compose.ui.node.ObserverNodeOwnerScope$Companion$OnObserveReadsChanged$1.INSTANCE
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            androidx.compose.ui.node.ObserverNodeOwnerScope.OnObserveReadsChanged = r0
            return
    }

    public ObserverNodeOwnerScope(androidx.compose.ui.node.ObserverModifierNode r1) {
            r0 = this;
            r0.<init>()
            r0.observerNode = r1
            return
    }

    public static final /* synthetic */ kotlin.jvm.functions.Function1 access$getOnObserveReadsChanged$cp() {
            kotlin.jvm.functions.Function1<androidx.compose.ui.node.ObserverNodeOwnerScope, kotlin.Unit> r0 = androidx.compose.ui.node.ObserverNodeOwnerScope.OnObserveReadsChanged
            return r0
    }

    public final androidx.compose.ui.node.ObserverModifierNode getObserverNode$ui_release() {
            r1 = this;
            androidx.compose.ui.node.ObserverModifierNode r0 = r1.observerNode
            return r0
    }

    @Override // androidx.compose.ui.node.OwnerScope
    public boolean isValidOwnerScope() {
            r1 = this;
            androidx.compose.ui.node.ObserverModifierNode r0 = r1.observerNode
            androidx.compose.ui.Modifier$Node r0 = r0.getNode()
            boolean r0 = r0.isAttached()
            return r0
    }
}
