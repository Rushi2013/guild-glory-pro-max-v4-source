package androidx.compose.ui.node;
/* compiled from: TraversableNode.kt */
@kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\bf\u0018\u0000 \u00062\u00020\u0001:\u0001\u0006R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0001"}, d2 = {"Landroidx/compose/ui/node/TraversableNode;", "Landroidx/compose/ui/node/DelegatableNode;", "traverseKey", "", "getTraverseKey", "()Ljava/lang/Object;", "Companion", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public interface TraversableNode extends androidx.compose.ui.node.DelegatableNode {
    public static final androidx.compose.ui.node.TraversableNode.Companion Companion = null;

    /* compiled from: TraversableNode.kt */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0001\u0003B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/node/TraversableNode$Companion;", "", "()V", "TraverseDescendantsAction", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Companion {
        static final /* synthetic */ androidx.compose.ui.node.TraversableNode.Companion $$INSTANCE = null;

        /* compiled from: TraversableNode.kt */
        @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Landroidx/compose/ui/node/TraversableNode$Companion$TraverseDescendantsAction;", "", "(Ljava/lang/String;I)V", "ContinueTraversal", "SkipSubtreeAndContinueTraversal", "CancelTraversal", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
        public enum TraverseDescendantsAction extends java.lang.Enum<androidx.compose.ui.node.TraversableNode.Companion.TraverseDescendantsAction> {
            private static final /* synthetic */ androidx.compose.ui.node.TraversableNode.Companion.TraverseDescendantsAction[] $VALUES = null;
            public static final androidx.compose.ui.node.TraversableNode.Companion.TraverseDescendantsAction CancelTraversal = null;
            public static final androidx.compose.ui.node.TraversableNode.Companion.TraverseDescendantsAction ContinueTraversal = null;
            public static final androidx.compose.ui.node.TraversableNode.Companion.TraverseDescendantsAction SkipSubtreeAndContinueTraversal = null;

            private static final /* synthetic */ androidx.compose.ui.node.TraversableNode.Companion.TraverseDescendantsAction[] $values() {
                    androidx.compose.ui.node.TraversableNode$Companion$TraverseDescendantsAction r0 = androidx.compose.ui.node.TraversableNode.Companion.TraverseDescendantsAction.ContinueTraversal
                    androidx.compose.ui.node.TraversableNode$Companion$TraverseDescendantsAction r1 = androidx.compose.ui.node.TraversableNode.Companion.TraverseDescendantsAction.SkipSubtreeAndContinueTraversal
                    androidx.compose.ui.node.TraversableNode$Companion$TraverseDescendantsAction r2 = androidx.compose.ui.node.TraversableNode.Companion.TraverseDescendantsAction.CancelTraversal
                    androidx.compose.ui.node.TraversableNode$Companion$TraverseDescendantsAction[] r0 = new androidx.compose.ui.node.TraversableNode.Companion.TraverseDescendantsAction[]{r0, r1, r2}
                    return r0
            }

            static {
                    androidx.compose.ui.node.TraversableNode$Companion$TraverseDescendantsAction r0 = new androidx.compose.ui.node.TraversableNode$Companion$TraverseDescendantsAction
                    java.lang.String r1 = "ContinueTraversal"
                    r2 = 0
                    r0.<init>(r1, r2)
                    androidx.compose.ui.node.TraversableNode.Companion.TraverseDescendantsAction.ContinueTraversal = r0
                    androidx.compose.ui.node.TraversableNode$Companion$TraverseDescendantsAction r0 = new androidx.compose.ui.node.TraversableNode$Companion$TraverseDescendantsAction
                    java.lang.String r1 = "SkipSubtreeAndContinueTraversal"
                    r2 = 1
                    r0.<init>(r1, r2)
                    androidx.compose.ui.node.TraversableNode.Companion.TraverseDescendantsAction.SkipSubtreeAndContinueTraversal = r0
                    androidx.compose.ui.node.TraversableNode$Companion$TraverseDescendantsAction r0 = new androidx.compose.ui.node.TraversableNode$Companion$TraverseDescendantsAction
                    java.lang.String r1 = "CancelTraversal"
                    r2 = 2
                    r0.<init>(r1, r2)
                    androidx.compose.ui.node.TraversableNode.Companion.TraverseDescendantsAction.CancelTraversal = r0
                    androidx.compose.ui.node.TraversableNode$Companion$TraverseDescendantsAction[] r0 = $values()
                    androidx.compose.ui.node.TraversableNode.Companion.TraverseDescendantsAction.$VALUES = r0
                    return
            }

            TraverseDescendantsAction(java.lang.String r1, int r2) {
                    r0 = this;
                    r0.<init>(r1, r2)
                    return
            }

            public static androidx.compose.ui.node.TraversableNode.Companion.TraverseDescendantsAction valueOf(java.lang.String r1) {
                    java.lang.Class<androidx.compose.ui.node.TraversableNode$Companion$TraverseDescendantsAction> r0 = androidx.compose.ui.node.TraversableNode.Companion.TraverseDescendantsAction.class
                    java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                    androidx.compose.ui.node.TraversableNode$Companion$TraverseDescendantsAction r1 = (androidx.compose.ui.node.TraversableNode.Companion.TraverseDescendantsAction) r1
                    return r1
            }

            public static androidx.compose.ui.node.TraversableNode.Companion.TraverseDescendantsAction[] values() {
                    androidx.compose.ui.node.TraversableNode$Companion$TraverseDescendantsAction[] r0 = androidx.compose.ui.node.TraversableNode.Companion.TraverseDescendantsAction.$VALUES
                    java.lang.Object r0 = r0.clone()
                    androidx.compose.ui.node.TraversableNode$Companion$TraverseDescendantsAction[] r0 = (androidx.compose.ui.node.TraversableNode.Companion.TraverseDescendantsAction[]) r0
                    return r0
            }
        }

        static {
                androidx.compose.ui.node.TraversableNode$Companion r0 = new androidx.compose.ui.node.TraversableNode$Companion
                r0.<init>()
                androidx.compose.ui.node.TraversableNode.Companion.$$INSTANCE = r0
                return
        }

        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }
    }

    static {
            androidx.compose.ui.node.TraversableNode$Companion r0 = androidx.compose.ui.node.TraversableNode.Companion.$$INSTANCE
            androidx.compose.ui.node.TraversableNode.Companion = r0
            return
    }

    java.lang.Object getTraverseKey();
}
