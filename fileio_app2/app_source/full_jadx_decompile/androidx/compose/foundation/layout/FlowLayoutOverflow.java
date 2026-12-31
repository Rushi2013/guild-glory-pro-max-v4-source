package androidx.compose.foundation.layout;
/* compiled from: FlowLayoutOverflow.kt */
@kotlin.Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0001\u001aB\u0087\u0001\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u00120\b\u0002\u0010\u0007\u001a*\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u000f\u0012\r\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0002\b\u000f\u0018\u00010\b\u00120\b\u0002\u0010\u0010\u001a*\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u000f\u0012\r\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0002\b\u000f\u0018\u00010\b¢\u0006\u0002\u0010\u0011J.\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\t2\u0017\u0010\u0015\u001a\u0013\u0012\u000f\u0012\r\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0002\b\u000f0\u0016H\u0000¢\u0006\u0002\b\u0017J\r\u0010\u0018\u001a\u00020\tH\u0000¢\u0006\u0002\b\u0019R6\u0010\u0010\u001a*\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u000f\u0012\r\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0002\b\u000f\u0018\u00010\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R6\u0010\u0007\u001a*\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u000f\u0012\r\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0002\b\u000f\u0018\u00010\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013\u0082\u0001\u0004\u001b\u001c\u001d\u001e¨\u0006\u001f"}, d2 = {"Landroidx/compose/foundation/layout/FlowLayoutOverflow;", "", "type", "Landroidx/compose/foundation/layout/FlowLayoutOverflow$OverflowType;", "minLinesToShowCollapse", "", "minCrossAxisSizeToShowCollapse", "seeMoreGetter", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/FlowLayoutOverflowState;", "Lkotlin/ParameterName;", "name", "state", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/Composable;", "collapseGetter", "(Landroidx/compose/foundation/layout/FlowLayoutOverflow$OverflowType;IILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "getType$foundation_layout_release", "()Landroidx/compose/foundation/layout/FlowLayoutOverflow$OverflowType;", "addOverflowComposables", "list", "", "addOverflowComposables$foundation_layout_release", "createOverflowState", "createOverflowState$foundation_layout_release", "OverflowType", "Landroidx/compose/foundation/layout/ContextualFlowColumnOverflow;", "Landroidx/compose/foundation/layout/ContextualFlowRowOverflow;", "Landroidx/compose/foundation/layout/FlowColumnOverflow;", "Landroidx/compose/foundation/layout/FlowRowOverflow;", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public abstract class FlowLayoutOverflow {
    public static final int $stable = 0;
    private final kotlin.jvm.functions.Function1<androidx.compose.foundation.layout.FlowLayoutOverflowState, kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>> collapseGetter;
    private final int minCrossAxisSizeToShowCollapse;
    private final int minLinesToShowCollapse;
    private final kotlin.jvm.functions.Function1<androidx.compose.foundation.layout.FlowLayoutOverflowState, kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>> seeMoreGetter;
    private final androidx.compose.foundation.layout.FlowLayoutOverflow.OverflowType type;

    /* compiled from: FlowLayoutOverflow.kt */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/foundation/layout/FlowLayoutOverflow$OverflowType;", "", "(Ljava/lang/String;I)V", "Visible", "Clip", "ExpandIndicator", "ExpandOrCollapseIndicator", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public enum OverflowType extends java.lang.Enum<androidx.compose.foundation.layout.FlowLayoutOverflow.OverflowType> {
        private static final /* synthetic */ androidx.compose.foundation.layout.FlowLayoutOverflow.OverflowType[] $VALUES = null;
        public static final androidx.compose.foundation.layout.FlowLayoutOverflow.OverflowType Clip = null;
        public static final androidx.compose.foundation.layout.FlowLayoutOverflow.OverflowType ExpandIndicator = null;
        public static final androidx.compose.foundation.layout.FlowLayoutOverflow.OverflowType ExpandOrCollapseIndicator = null;
        public static final androidx.compose.foundation.layout.FlowLayoutOverflow.OverflowType Visible = null;

        private static final /* synthetic */ androidx.compose.foundation.layout.FlowLayoutOverflow.OverflowType[] $values() {
                androidx.compose.foundation.layout.FlowLayoutOverflow$OverflowType r0 = androidx.compose.foundation.layout.FlowLayoutOverflow.OverflowType.Visible
                androidx.compose.foundation.layout.FlowLayoutOverflow$OverflowType r1 = androidx.compose.foundation.layout.FlowLayoutOverflow.OverflowType.Clip
                androidx.compose.foundation.layout.FlowLayoutOverflow$OverflowType r2 = androidx.compose.foundation.layout.FlowLayoutOverflow.OverflowType.ExpandIndicator
                androidx.compose.foundation.layout.FlowLayoutOverflow$OverflowType r3 = androidx.compose.foundation.layout.FlowLayoutOverflow.OverflowType.ExpandOrCollapseIndicator
                androidx.compose.foundation.layout.FlowLayoutOverflow$OverflowType[] r0 = new androidx.compose.foundation.layout.FlowLayoutOverflow.OverflowType[]{r0, r1, r2, r3}
                return r0
        }

        static {
                androidx.compose.foundation.layout.FlowLayoutOverflow$OverflowType r0 = new androidx.compose.foundation.layout.FlowLayoutOverflow$OverflowType
                java.lang.String r1 = "Visible"
                r2 = 0
                r0.<init>(r1, r2)
                androidx.compose.foundation.layout.FlowLayoutOverflow.OverflowType.Visible = r0
                androidx.compose.foundation.layout.FlowLayoutOverflow$OverflowType r0 = new androidx.compose.foundation.layout.FlowLayoutOverflow$OverflowType
                java.lang.String r1 = "Clip"
                r2 = 1
                r0.<init>(r1, r2)
                androidx.compose.foundation.layout.FlowLayoutOverflow.OverflowType.Clip = r0
                androidx.compose.foundation.layout.FlowLayoutOverflow$OverflowType r0 = new androidx.compose.foundation.layout.FlowLayoutOverflow$OverflowType
                java.lang.String r1 = "ExpandIndicator"
                r2 = 2
                r0.<init>(r1, r2)
                androidx.compose.foundation.layout.FlowLayoutOverflow.OverflowType.ExpandIndicator = r0
                androidx.compose.foundation.layout.FlowLayoutOverflow$OverflowType r0 = new androidx.compose.foundation.layout.FlowLayoutOverflow$OverflowType
                java.lang.String r1 = "ExpandOrCollapseIndicator"
                r2 = 3
                r0.<init>(r1, r2)
                androidx.compose.foundation.layout.FlowLayoutOverflow.OverflowType.ExpandOrCollapseIndicator = r0
                androidx.compose.foundation.layout.FlowLayoutOverflow$OverflowType[] r0 = $values()
                androidx.compose.foundation.layout.FlowLayoutOverflow.OverflowType.$VALUES = r0
                return
        }

        OverflowType(java.lang.String r1, int r2) {
                r0 = this;
                r0.<init>(r1, r2)
                return
        }

        public static androidx.compose.foundation.layout.FlowLayoutOverflow.OverflowType valueOf(java.lang.String r1) {
                java.lang.Class<androidx.compose.foundation.layout.FlowLayoutOverflow$OverflowType> r0 = androidx.compose.foundation.layout.FlowLayoutOverflow.OverflowType.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                androidx.compose.foundation.layout.FlowLayoutOverflow$OverflowType r1 = (androidx.compose.foundation.layout.FlowLayoutOverflow.OverflowType) r1
                return r1
        }

        public static androidx.compose.foundation.layout.FlowLayoutOverflow.OverflowType[] values() {
                androidx.compose.foundation.layout.FlowLayoutOverflow$OverflowType[] r0 = androidx.compose.foundation.layout.FlowLayoutOverflow.OverflowType.$VALUES
                java.lang.Object r0 = r0.clone()
                androidx.compose.foundation.layout.FlowLayoutOverflow$OverflowType[] r0 = (androidx.compose.foundation.layout.FlowLayoutOverflow.OverflowType[]) r0
                return r0
        }
    }

    /* compiled from: FlowLayoutOverflow.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
                androidx.compose.foundation.layout.FlowLayoutOverflow$OverflowType[] r0 = androidx.compose.foundation.layout.FlowLayoutOverflow.OverflowType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                androidx.compose.foundation.layout.FlowLayoutOverflow$OverflowType r1 = androidx.compose.foundation.layout.FlowLayoutOverflow.OverflowType.ExpandIndicator     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                androidx.compose.foundation.layout.FlowLayoutOverflow$OverflowType r1 = androidx.compose.foundation.layout.FlowLayoutOverflow.OverflowType.ExpandOrCollapseIndicator     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                androidx.compose.foundation.layout.FlowLayoutOverflow.WhenMappings.$EnumSwitchMapping$0 = r0
                return
        }
    }

    static {
            return
    }

    private FlowLayoutOverflow(androidx.compose.foundation.layout.FlowLayoutOverflow.OverflowType r1, int r2, int r3, kotlin.jvm.functions.Function1<? super androidx.compose.foundation.layout.FlowLayoutOverflowState, ? extends kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit>> r4, kotlin.jvm.functions.Function1<? super androidx.compose.foundation.layout.FlowLayoutOverflowState, ? extends kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit>> r5) {
            r0 = this;
            r0.<init>()
            r0.type = r1
            r0.minLinesToShowCollapse = r2
            r0.minCrossAxisSizeToShowCollapse = r3
            r0.seeMoreGetter = r4
            r0.collapseGetter = r5
            return
    }

    public /* synthetic */ FlowLayoutOverflow(androidx.compose.foundation.layout.FlowLayoutOverflow.OverflowType r9, int r10, int r11, kotlin.jvm.functions.Function1 r12, kotlin.jvm.functions.Function1 r13, int r14, kotlin.jvm.internal.DefaultConstructorMarker r15) {
            r8 = this;
            r15 = r14 & 2
            r0 = 0
            if (r15 == 0) goto L7
            r3 = r0
            goto L8
        L7:
            r3 = r10
        L8:
            r10 = r14 & 4
            if (r10 == 0) goto Le
            r4 = r0
            goto Lf
        Le:
            r4 = r11
        Lf:
            r10 = r14 & 8
            r11 = 0
            if (r10 == 0) goto L16
            r5 = r11
            goto L17
        L16:
            r5 = r12
        L17:
            r10 = r14 & 16
            if (r10 == 0) goto L1d
            r6 = r11
            goto L1e
        L1d:
            r6 = r13
        L1e:
            r7 = 0
            r1 = r8
            r2 = r9
            r1.<init>(r2, r3, r4, r5, r6, r7)
            return
    }

    public /* synthetic */ FlowLayoutOverflow(androidx.compose.foundation.layout.FlowLayoutOverflow.OverflowType r1, int r2, int r3, kotlin.jvm.functions.Function1 r4, kotlin.jvm.functions.Function1 r5, kotlin.jvm.internal.DefaultConstructorMarker r6) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4, r5)
            return
    }

    public final void addOverflowComposables$foundation_layout_release(androidx.compose.foundation.layout.FlowLayoutOverflowState r4, java.util.List<kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>> r5) {
            r3 = this;
            kotlin.jvm.functions.Function1<androidx.compose.foundation.layout.FlowLayoutOverflowState, kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>> r0 = r3.seeMoreGetter
            r1 = 0
            if (r0 == 0) goto Lc
            java.lang.Object r0 = r0.invoke(r4)
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            goto Ld
        Lc:
            r0 = r1
        Ld:
            kotlin.jvm.functions.Function1<androidx.compose.foundation.layout.FlowLayoutOverflowState, kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>> r2 = r3.collapseGetter
            if (r2 == 0) goto L18
            java.lang.Object r4 = r2.invoke(r4)
            r1 = r4
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
        L18:
            androidx.compose.foundation.layout.FlowLayoutOverflow$OverflowType r4 = r3.type
            int[] r2 = androidx.compose.foundation.layout.FlowLayoutOverflow.WhenMappings.$EnumSwitchMapping$0
            int r4 = r4.ordinal()
            r4 = r2[r4]
            r2 = 1
            if (r4 == r2) goto L34
            r2 = 2
            if (r4 == r2) goto L29
            goto L39
        L29:
            if (r0 == 0) goto L2e
            r5.add(r0)
        L2e:
            if (r1 == 0) goto L39
            r5.add(r1)
            goto L39
        L34:
            if (r0 == 0) goto L39
            r5.add(r0)
        L39:
            return
    }

    public final androidx.compose.foundation.layout.FlowLayoutOverflowState createOverflowState$foundation_layout_release() {
            r4 = this;
            androidx.compose.foundation.layout.FlowLayoutOverflowState r0 = new androidx.compose.foundation.layout.FlowLayoutOverflowState
            androidx.compose.foundation.layout.FlowLayoutOverflow$OverflowType r1 = r4.type
            int r2 = r4.minLinesToShowCollapse
            int r3 = r4.minCrossAxisSizeToShowCollapse
            r0.<init>(r1, r2, r3)
            return r0
    }

    public final androidx.compose.foundation.layout.FlowLayoutOverflow.OverflowType getType$foundation_layout_release() {
            r1 = this;
            androidx.compose.foundation.layout.FlowLayoutOverflow$OverflowType r0 = r1.type
            return r0
    }
}
