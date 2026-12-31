package androidx.compose.ui;
/* compiled from: Modifier.kt */
@kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\bg\u0018\u0000 \u00112\u00020\u0001:\u0003\u0011\u0012\u0013J\u001c\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005H&J\u001c\u0010\u0007\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005H&J5\u0010\b\u001a\u0002H\t\"\u0004\b\u0000\u0010\t2\u0006\u0010\n\u001a\u0002H\t2\u0018\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u0002H\t\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u0002H\t0\fH&¢\u0006\u0002\u0010\rJ5\u0010\u000e\u001a\u0002H\t\"\u0004\b\u0000\u0010\t2\u0006\u0010\n\u001a\u0002H\t2\u0018\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u0002H\t\u0012\u0004\u0012\u0002H\t0\fH&¢\u0006\u0002\u0010\rJ\u0011\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0000H\u0096\u0004ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0014À\u0006\u0003"}, d2 = {"Landroidx/compose/ui/Modifier;", "", "all", "", "predicate", "Lkotlin/Function1;", "Landroidx/compose/ui/Modifier$Element;", "any", "foldIn", "R", "initial", "operation", "Lkotlin/Function2;", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "foldOut", "then", "other", "Companion", "Element", "Node", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public interface Modifier {
    public static final androidx.compose.ui.Modifier.Companion Companion = null;

    /* compiled from: Modifier.kt */
    @kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0003\u001a\u00020\u00042\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00040\u0006H\u0016J\u001c\u0010\b\u001a\u00020\u00042\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00040\u0006H\u0016J5\u0010\t\u001a\u0002H\n\"\u0004\b\u0000\u0010\n2\u0006\u0010\u000b\u001a\u0002H\n2\u0018\u0010\f\u001a\u0014\u0012\u0004\u0012\u0002H\n\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u0002H\n0\rH\u0016¢\u0006\u0002\u0010\u000eJ5\u0010\u000f\u001a\u0002H\n\"\u0004\b\u0000\u0010\n2\u0006\u0010\u000b\u001a\u0002H\n2\u0018\u0010\f\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u0002H\n\u0012\u0004\u0012\u0002H\n0\rH\u0016¢\u0006\u0002\u0010\u000eJ\u0011\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u0001H\u0096\u0004J\b\u0010\u0012\u001a\u00020\u0013H\u0016¨\u0006\u0014"}, d2 = {"Landroidx/compose/ui/Modifier$Companion;", "Landroidx/compose/ui/Modifier;", "()V", "all", "", "predicate", "Lkotlin/Function1;", "Landroidx/compose/ui/Modifier$Element;", "any", "foldIn", "R", "initial", "operation", "Lkotlin/Function2;", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "foldOut", "then", "other", "toString", "", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Companion implements androidx.compose.ui.Modifier {
        static final /* synthetic */ androidx.compose.ui.Modifier.Companion $$INSTANCE = null;

        static {
                androidx.compose.ui.Modifier$Companion r0 = new androidx.compose.ui.Modifier$Companion
                r0.<init>()
                androidx.compose.ui.Modifier.Companion.$$INSTANCE = r0
                return
        }

        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        @Override // androidx.compose.ui.Modifier
        public boolean all(kotlin.jvm.functions.Function1<? super androidx.compose.ui.Modifier.Element, java.lang.Boolean> r1) {
                r0 = this;
                r1 = 1
                return r1
        }

        @Override // androidx.compose.ui.Modifier
        public boolean any(kotlin.jvm.functions.Function1<? super androidx.compose.ui.Modifier.Element, java.lang.Boolean> r1) {
                r0 = this;
                r1 = 0
                return r1
        }

        @Override // androidx.compose.ui.Modifier
        public <R> R foldIn(R r1, kotlin.jvm.functions.Function2<? super R, ? super androidx.compose.ui.Modifier.Element, ? extends R> r2) {
                r0 = this;
                return r1
        }

        @Override // androidx.compose.ui.Modifier
        public <R> R foldOut(R r1, kotlin.jvm.functions.Function2<? super androidx.compose.ui.Modifier.Element, ? super R, ? extends R> r2) {
                r0 = this;
                return r1
        }

        @Override // androidx.compose.ui.Modifier
        public androidx.compose.ui.Modifier then(androidx.compose.ui.Modifier r1) {
                r0 = this;
                return r1
        }

        public java.lang.String toString() {
                r1 = this;
                java.lang.String r0 = "Modifier"
                return r0
        }
    }

    /* compiled from: Modifier.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class DefaultImpls {
        @java.lang.Deprecated
        public static androidx.compose.ui.Modifier then(androidx.compose.ui.Modifier r0, androidx.compose.ui.Modifier r1) {
                androidx.compose.ui.Modifier r0 = androidx.compose.ui.Modifier.access$then$jd(r0, r1)
                return r0
        }
    }

    /* compiled from: Modifier.kt */
    @kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0005H\u0016J\u001c\u0010\u0006\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0005H\u0016J5\u0010\u0007\u001a\u0002H\b\"\u0004\b\u0000\u0010\b2\u0006\u0010\t\u001a\u0002H\b2\u0018\u0010\n\u001a\u0014\u0012\u0004\u0012\u0002H\b\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u0002H\b0\u000bH\u0016¢\u0006\u0002\u0010\fJ5\u0010\r\u001a\u0002H\b\"\u0004\b\u0000\u0010\b2\u0006\u0010\t\u001a\u0002H\b2\u0018\u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u0002H\b\u0012\u0004\u0012\u0002H\b0\u000bH\u0016¢\u0006\u0002\u0010\fø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Landroidx/compose/ui/Modifier$Element;", "Landroidx/compose/ui/Modifier;", "all", "", "predicate", "Lkotlin/Function1;", "any", "foldIn", "R", "initial", "operation", "Lkotlin/Function2;", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "foldOut", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public interface Element extends androidx.compose.ui.Modifier {

        /* compiled from: Modifier.kt */
        @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
        /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
        public static final class DefaultImpls {
            @java.lang.Deprecated
            public static boolean all(androidx.compose.ui.Modifier.Element r0, kotlin.jvm.functions.Function1<? super androidx.compose.ui.Modifier.Element, java.lang.Boolean> r1) {
                    boolean r0 = androidx.compose.ui.Modifier.Element.access$all$jd(r0, r1)
                    return r0
            }

            @java.lang.Deprecated
            public static boolean any(androidx.compose.ui.Modifier.Element r0, kotlin.jvm.functions.Function1<? super androidx.compose.ui.Modifier.Element, java.lang.Boolean> r1) {
                    boolean r0 = androidx.compose.ui.Modifier.Element.access$any$jd(r0, r1)
                    return r0
            }

            @java.lang.Deprecated
            public static <R> R foldIn(androidx.compose.ui.Modifier.Element r0, R r1, kotlin.jvm.functions.Function2<? super R, ? super androidx.compose.ui.Modifier.Element, ? extends R> r2) {
                    java.lang.Object r0 = androidx.compose.ui.Modifier.Element.access$foldIn$jd(r0, r1, r2)
                    return r0
            }

            @java.lang.Deprecated
            public static <R> R foldOut(androidx.compose.ui.Modifier.Element r0, R r1, kotlin.jvm.functions.Function2<? super androidx.compose.ui.Modifier.Element, ? super R, ? extends R> r2) {
                    java.lang.Object r0 = androidx.compose.ui.Modifier.Element.access$foldOut$jd(r0, r1, r2)
                    return r0
            }

            @java.lang.Deprecated
            public static androidx.compose.ui.Modifier then(androidx.compose.ui.Modifier.Element r0, androidx.compose.ui.Modifier r1) {
                    androidx.compose.ui.Modifier r0 = androidx.compose.ui.Modifier.Element.access$then$jd(r0, r1)
                    return r0
            }
        }

        static /* synthetic */ boolean access$all$jd(androidx.compose.ui.Modifier.Element r0, kotlin.jvm.functions.Function1 r1) {
                boolean r0 = super.all(r1)
                return r0
        }

        static /* synthetic */ boolean access$any$jd(androidx.compose.ui.Modifier.Element r0, kotlin.jvm.functions.Function1 r1) {
                boolean r0 = super.any(r1)
                return r0
        }

        static /* synthetic */ java.lang.Object access$foldIn$jd(androidx.compose.ui.Modifier.Element r0, java.lang.Object r1, kotlin.jvm.functions.Function2 r2) {
                java.lang.Object r0 = super.foldIn(r1, r2)
                return r0
        }

        static /* synthetic */ java.lang.Object access$foldOut$jd(androidx.compose.ui.Modifier.Element r0, java.lang.Object r1, kotlin.jvm.functions.Function2 r2) {
                java.lang.Object r0 = super.foldOut(r1, r2)
                return r0
        }

        static /* synthetic */ androidx.compose.ui.Modifier access$then$jd(androidx.compose.ui.Modifier.Element r0, androidx.compose.ui.Modifier r1) {
                androidx.compose.ui.Modifier r0 = super.then(r1)
                return r0
        }

        @Override // androidx.compose.ui.Modifier
        default boolean all(kotlin.jvm.functions.Function1<? super androidx.compose.ui.Modifier.Element, java.lang.Boolean> r1) {
                r0 = this;
                java.lang.Object r1 = r1.invoke(r0)
                java.lang.Boolean r1 = (java.lang.Boolean) r1
                boolean r1 = r1.booleanValue()
                return r1
        }

        @Override // androidx.compose.ui.Modifier
        default boolean any(kotlin.jvm.functions.Function1<? super androidx.compose.ui.Modifier.Element, java.lang.Boolean> r1) {
                r0 = this;
                java.lang.Object r1 = r1.invoke(r0)
                java.lang.Boolean r1 = (java.lang.Boolean) r1
                boolean r1 = r1.booleanValue()
                return r1
        }

        @Override // androidx.compose.ui.Modifier
        default <R> R foldIn(R r1, kotlin.jvm.functions.Function2<? super R, ? super androidx.compose.ui.Modifier.Element, ? extends R> r2) {
                r0 = this;
                java.lang.Object r1 = r2.invoke(r1, r0)
                return r1
        }

        @Override // androidx.compose.ui.Modifier
        default <R> R foldOut(R r1, kotlin.jvm.functions.Function2<? super androidx.compose.ui.Modifier.Element, ? super R, ? extends R> r2) {
                r0 = this;
                java.lang.Object r1 = r2.invoke(r0, r1)
                return r1
        }
    }

    /* compiled from: Modifier.kt */
    @kotlin.Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001f\u00106\u001a\u00020\u00182\n\u00107\u001a\u0006\u0012\u0002\b\u000308H\u0080\bø\u0001\u0000¢\u0006\u0004\b9\u0010:J\r\u0010;\u001a\u00020<H\u0010¢\u0006\u0002\b=J\r\u0010>\u001a\u00020<H\u0010¢\u0006\u0002\b?J\b\u0010@\u001a\u00020<H\u0016J\b\u0010A\u001a\u00020<H\u0016J\b\u0010B\u001a\u00020<H\u0016J\r\u0010C\u001a\u00020<H\u0010¢\u0006\u0002\bDJ\r\u0010E\u001a\u00020<H\u0010¢\u0006\u0002\bFJ\r\u0010G\u001a\u00020<H\u0010¢\u0006\u0002\bHJ\u0015\u0010I\u001a\u00020<2\u0006\u0010J\u001a\u00020\u0000H\u0010¢\u0006\u0002\bKJ\u0016\u0010L\u001a\u00020<2\f\u0010M\u001a\b\u0012\u0004\u0012\u00020<0NH\u0007J\u0017\u0010O\u001a\u00020<2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0010¢\u0006\u0002\bPR\u001a\u0010\u0003\u001a\u00020\u0004X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0000X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\"\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f@BX\u0080\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0013\u001a\u00020\u00148F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\u00020\u0018X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001e\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u000e\u001a\u00020\u0018@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001aR\u001a\u0010\u001e\u001a\u00020\u0004X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0006\"\u0004\b \u0010\bR$\u0010!\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u0000@BX\u0086\u000e¢\u0006\u000e\n\u0000\u0012\u0004\b\"\u0010\u0002\u001a\u0004\b#\u0010\u000bR\u000e\u0010$\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010&\u001a\u0004\u0018\u00010'X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u001c\u0010,\u001a\u0004\u0018\u00010\u0000X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010\u000b\"\u0004\b.\u0010\rR\u0010\u0010/\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u00100\u001a\u00020\u00188VX\u0096\u0004¢\u0006\f\u0012\u0004\b1\u0010\u0002\u001a\u0004\b2\u0010\u001aR\u001a\u00103\u001a\u00020\u0018X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010\u001a\"\u0004\b5\u0010\u001c\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006Q"}, d2 = {"Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/ui/node/DelegatableNode;", "()V", "aggregateChildKindSet", "", "getAggregateChildKindSet$ui_release", "()I", "setAggregateChildKindSet$ui_release", "(I)V", "child", "getChild$ui_release", "()Landroidx/compose/ui/Modifier$Node;", "setChild$ui_release", "(Landroidx/compose/ui/Modifier$Node;)V", "<set-?>", "Landroidx/compose/ui/node/NodeCoordinator;", "coordinator", "getCoordinator$ui_release", "()Landroidx/compose/ui/node/NodeCoordinator;", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "getCoroutineScope", "()Lkotlinx/coroutines/CoroutineScope;", "insertedNodeAwaitingAttachForInvalidation", "", "getInsertedNodeAwaitingAttachForInvalidation$ui_release", "()Z", "setInsertedNodeAwaitingAttachForInvalidation$ui_release", "(Z)V", "isAttached", "kindSet", "getKindSet$ui_release", "setKindSet$ui_release", "node", "getNode$annotations", "getNode", "onAttachRunExpected", "onDetachRunExpected", "ownerScope", "Landroidx/compose/ui/node/ObserverNodeOwnerScope;", "getOwnerScope$ui_release", "()Landroidx/compose/ui/node/ObserverNodeOwnerScope;", "setOwnerScope$ui_release", "(Landroidx/compose/ui/node/ObserverNodeOwnerScope;)V", "parent", "getParent$ui_release", "setParent$ui_release", "scope", "shouldAutoInvalidate", "getShouldAutoInvalidate$annotations", "getShouldAutoInvalidate", "updatedNodeAwaitingAttachForInvalidation", "getUpdatedNodeAwaitingAttachForInvalidation$ui_release", "setUpdatedNodeAwaitingAttachForInvalidation$ui_release", "isKind", "kind", "Landroidx/compose/ui/node/NodeKind;", "isKind-H91voCI$ui_release", "(I)Z", "markAsAttached", "", "markAsAttached$ui_release", "markAsDetached", "markAsDetached$ui_release", "onAttach", "onDetach", "onReset", "reset", "reset$ui_release", "runAttachLifecycle", "runAttachLifecycle$ui_release", "runDetachLifecycle", "runDetachLifecycle$ui_release", "setAsDelegateTo", "owner", "setAsDelegateTo$ui_release", "sideEffect", "effect", "Lkotlin/Function0;", "updateCoordinator", "updateCoordinator$ui_release", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static abstract class Node implements androidx.compose.ui.node.DelegatableNode {
        public static final int $stable = 8;
        private int aggregateChildKindSet;
        private androidx.compose.ui.Modifier.Node child;
        private androidx.compose.ui.node.NodeCoordinator coordinator;
        private boolean insertedNodeAwaitingAttachForInvalidation;
        private boolean isAttached;
        private int kindSet;
        private androidx.compose.ui.Modifier.Node node;
        private boolean onAttachRunExpected;
        private boolean onDetachRunExpected;
        private androidx.compose.ui.node.ObserverNodeOwnerScope ownerScope;
        private androidx.compose.ui.Modifier.Node parent;
        private kotlinx.coroutines.CoroutineScope scope;
        private boolean updatedNodeAwaitingAttachForInvalidation;

        static {
                return
        }

        public Node() {
                r1 = this;
                r1.<init>()
                r1.node = r1
                r0 = -1
                r1.aggregateChildKindSet = r0
                return
        }

        public static /* synthetic */ void getNode$annotations() {
                return
        }

        public static /* synthetic */ void getShouldAutoInvalidate$annotations() {
                return
        }

        public final int getAggregateChildKindSet$ui_release() {
                r1 = this;
                int r0 = r1.aggregateChildKindSet
                return r0
        }

        public final androidx.compose.ui.Modifier.Node getChild$ui_release() {
                r1 = this;
                androidx.compose.ui.Modifier$Node r0 = r1.child
                return r0
        }

        public final androidx.compose.ui.node.NodeCoordinator getCoordinator$ui_release() {
                r1 = this;
                androidx.compose.ui.node.NodeCoordinator r0 = r1.coordinator
                return r0
        }

        public final kotlinx.coroutines.CoroutineScope getCoroutineScope() {
                r3 = this;
                kotlinx.coroutines.CoroutineScope r0 = r3.scope
                if (r0 != 0) goto L31
                r0 = r3
                androidx.compose.ui.node.DelegatableNode r0 = (androidx.compose.ui.node.DelegatableNode) r0
                androidx.compose.ui.node.Owner r1 = androidx.compose.ui.node.DelegatableNodeKt.requireOwner(r0)
                kotlin.coroutines.CoroutineContext r1 = r1.getCoroutineContext()
                androidx.compose.ui.node.Owner r0 = androidx.compose.ui.node.DelegatableNodeKt.requireOwner(r0)
                kotlin.coroutines.CoroutineContext r0 = r0.getCoroutineContext()
                kotlinx.coroutines.Job$Key r2 = kotlinx.coroutines.Job.Key
                kotlin.coroutines.CoroutineContext$Key r2 = (kotlin.coroutines.CoroutineContext.Key) r2
                kotlin.coroutines.CoroutineContext$Element r0 = r0.get(r2)
                kotlinx.coroutines.Job r0 = (kotlinx.coroutines.Job) r0
                kotlinx.coroutines.CompletableJob r0 = kotlinx.coroutines.JobKt.Job(r0)
                kotlin.coroutines.CoroutineContext r0 = (kotlin.coroutines.CoroutineContext) r0
                kotlin.coroutines.CoroutineContext r0 = r1.plus(r0)
                kotlinx.coroutines.CoroutineScope r0 = kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(r0)
                r3.scope = r0
            L31:
                return r0
        }

        public final boolean getInsertedNodeAwaitingAttachForInvalidation$ui_release() {
                r1 = this;
                boolean r0 = r1.insertedNodeAwaitingAttachForInvalidation
                return r0
        }

        public final int getKindSet$ui_release() {
                r1 = this;
                int r0 = r1.kindSet
                return r0
        }

        @Override // androidx.compose.ui.node.DelegatableNode
        public final androidx.compose.ui.Modifier.Node getNode() {
                r1 = this;
                androidx.compose.ui.Modifier$Node r0 = r1.node
                return r0
        }

        public final androidx.compose.ui.node.ObserverNodeOwnerScope getOwnerScope$ui_release() {
                r1 = this;
                androidx.compose.ui.node.ObserverNodeOwnerScope r0 = r1.ownerScope
                return r0
        }

        public final androidx.compose.ui.Modifier.Node getParent$ui_release() {
                r1 = this;
                androidx.compose.ui.Modifier$Node r0 = r1.parent
                return r0
        }

        public boolean getShouldAutoInvalidate() {
                r1 = this;
                r0 = 1
                return r0
        }

        public final boolean getUpdatedNodeAwaitingAttachForInvalidation$ui_release() {
                r1 = this;
                boolean r0 = r1.updatedNodeAwaitingAttachForInvalidation
                return r0
        }

        public final boolean isAttached() {
                r1 = this;
                boolean r0 = r1.isAttached
                return r0
        }

        /* renamed from: isKind-H91voCI$ui_release  reason: not valid java name */
        public final boolean m3446isKindH91voCI$ui_release(int r2) {
                r1 = this;
                int r0 = r1.getKindSet$ui_release()
                r2 = r2 & r0
                if (r2 == 0) goto L9
                r2 = 1
                goto La
            L9:
                r2 = 0
            La:
                return r2
        }

        public void markAsAttached$ui_release() {
                r2 = this;
                boolean r0 = r2.isAttached
                if (r0 == 0) goto L9
                java.lang.String r0 = "node attached multiple times"
                androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateException(r0)
            L9:
                androidx.compose.ui.node.NodeCoordinator r0 = r2.coordinator
                r1 = 1
                if (r0 == 0) goto L10
                r0 = r1
                goto L11
            L10:
                r0 = 0
            L11:
                if (r0 != 0) goto L18
                java.lang.String r0 = "attach invoked on a node without a coordinator"
                androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateException(r0)
            L18:
                r2.isAttached = r1
                r2.onAttachRunExpected = r1
                return
        }

        public void markAsDetached$ui_release() {
                r2 = this;
                boolean r0 = r2.isAttached
                if (r0 != 0) goto L9
                java.lang.String r0 = "Cannot detach a node that is not attached"
                androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateException(r0)
            L9:
                boolean r0 = r2.onAttachRunExpected
                if (r0 == 0) goto L12
                java.lang.String r0 = "Must run runAttachLifecycle() before markAsDetached()"
                androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateException(r0)
            L12:
                boolean r0 = r2.onDetachRunExpected
                if (r0 == 0) goto L1b
                java.lang.String r0 = "Must run runDetachLifecycle() before markAsDetached()"
                androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateException(r0)
            L1b:
                r0 = 0
                r2.isAttached = r0
                kotlinx.coroutines.CoroutineScope r0 = r2.scope
                if (r0 == 0) goto L2f
                androidx.compose.ui.ModifierNodeDetachedCancellationException r1 = new androidx.compose.ui.ModifierNodeDetachedCancellationException
                r1.<init>()
                java.util.concurrent.CancellationException r1 = (java.util.concurrent.CancellationException) r1
                kotlinx.coroutines.CoroutineScopeKt.cancel(r0, r1)
                r0 = 0
                r2.scope = r0
            L2f:
                return
        }

        public void onAttach() {
                r0 = this;
                return
        }

        public void onDetach() {
                r0 = this;
                return
        }

        public void onReset() {
                r0 = this;
                return
        }

        public void reset$ui_release() {
                r1 = this;
                boolean r0 = r1.isAttached
                if (r0 != 0) goto L9
                java.lang.String r0 = "reset() called on an unattached node"
                androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateException(r0)
            L9:
                r1.onReset()
                return
        }

        public void runAttachLifecycle$ui_release() {
                r1 = this;
                boolean r0 = r1.isAttached
                if (r0 != 0) goto L9
                java.lang.String r0 = "Must run markAsAttached() prior to runAttachLifecycle"
                androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateException(r0)
            L9:
                boolean r0 = r1.onAttachRunExpected
                if (r0 != 0) goto L12
                java.lang.String r0 = "Must run runAttachLifecycle() only once after markAsAttached()"
                androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateException(r0)
            L12:
                r0 = 0
                r1.onAttachRunExpected = r0
                r1.onAttach()
                r0 = 1
                r1.onDetachRunExpected = r0
                return
        }

        public void runDetachLifecycle$ui_release() {
                r2 = this;
                boolean r0 = r2.isAttached
                if (r0 != 0) goto L9
                java.lang.String r0 = "node detached multiple times"
                androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateException(r0)
            L9:
                androidx.compose.ui.node.NodeCoordinator r0 = r2.coordinator
                r1 = 0
                if (r0 == 0) goto L10
                r0 = 1
                goto L11
            L10:
                r0 = r1
            L11:
                if (r0 != 0) goto L18
                java.lang.String r0 = "detach invoked on a node without a coordinator"
                androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateException(r0)
            L18:
                boolean r0 = r2.onDetachRunExpected
                if (r0 != 0) goto L21
                java.lang.String r0 = "Must run runDetachLifecycle() once after runAttachLifecycle() and before markAsDetached()"
                androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateException(r0)
            L21:
                r2.onDetachRunExpected = r1
                r2.onDetach()
                return
        }

        public final void setAggregateChildKindSet$ui_release(int r1) {
                r0 = this;
                r0.aggregateChildKindSet = r1
                return
        }

        public void setAsDelegateTo$ui_release(androidx.compose.ui.Modifier.Node r1) {
                r0 = this;
                r0.node = r1
                return
        }

        public final void setChild$ui_release(androidx.compose.ui.Modifier.Node r1) {
                r0 = this;
                r0.child = r1
                return
        }

        public final void setInsertedNodeAwaitingAttachForInvalidation$ui_release(boolean r1) {
                r0 = this;
                r0.insertedNodeAwaitingAttachForInvalidation = r1
                return
        }

        public final void setKindSet$ui_release(int r1) {
                r0 = this;
                r0.kindSet = r1
                return
        }

        public final void setOwnerScope$ui_release(androidx.compose.ui.node.ObserverNodeOwnerScope r1) {
                r0 = this;
                r0.ownerScope = r1
                return
        }

        public final void setParent$ui_release(androidx.compose.ui.Modifier.Node r1) {
                r0 = this;
                r0.parent = r1
                return
        }

        public final void setUpdatedNodeAwaitingAttachForInvalidation$ui_release(boolean r1) {
                r0 = this;
                r0.updatedNodeAwaitingAttachForInvalidation = r1
                return
        }

        public final void sideEffect(kotlin.jvm.functions.Function0<kotlin.Unit> r2) {
                r1 = this;
                r0 = r1
                androidx.compose.ui.node.DelegatableNode r0 = (androidx.compose.ui.node.DelegatableNode) r0
                androidx.compose.ui.node.Owner r0 = androidx.compose.ui.node.DelegatableNodeKt.requireOwner(r0)
                r0.registerOnEndApplyChangesListener(r2)
                return
        }

        public void updateCoordinator$ui_release(androidx.compose.ui.node.NodeCoordinator r1) {
                r0 = this;
                r0.coordinator = r1
                return
        }
    }

    static {
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion.$$INSTANCE
            androidx.compose.ui.Modifier.Companion = r0
            return
    }

    static /* synthetic */ androidx.compose.ui.Modifier access$then$jd(androidx.compose.ui.Modifier r0, androidx.compose.ui.Modifier r1) {
            androidx.compose.ui.Modifier r0 = super.then(r1)
            return r0
    }

    boolean all(kotlin.jvm.functions.Function1<? super androidx.compose.ui.Modifier.Element, java.lang.Boolean> r1);

    boolean any(kotlin.jvm.functions.Function1<? super androidx.compose.ui.Modifier.Element, java.lang.Boolean> r1);

    <R> R foldIn(R r1, kotlin.jvm.functions.Function2<? super R, ? super androidx.compose.ui.Modifier.Element, ? extends R> r2);

    <R> R foldOut(R r1, kotlin.jvm.functions.Function2<? super androidx.compose.ui.Modifier.Element, ? super R, ? extends R> r2);

    default androidx.compose.ui.Modifier then(androidx.compose.ui.Modifier r2) {
            r1 = this;
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            if (r2 != r0) goto L6
            r0 = r1
            goto Ld
        L6:
            androidx.compose.ui.CombinedModifier r0 = new androidx.compose.ui.CombinedModifier
            r0.<init>(r1, r2)
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
        Ld:
            return r0
    }
}
