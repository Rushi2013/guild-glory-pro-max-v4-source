package androidx.compose.ui.node;
/* compiled from: ComposeUiNode.kt */
@kotlin.Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\ba\u0018\u0000 .2\u00020\u0001:\u0001.R\"\u0010\u0002\u001a\u00020\u00038&@&X§\u000e¢\u0006\u0012\u0012\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u0018\u0010\n\u001a\u00020\u000bX¦\u000e¢\u0006\f\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0010\u001a\u00020\u0011X¦\u000e¢\u0006\f\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0018\u0010\u0016\u001a\u00020\u0017X¦\u000e¢\u0006\f\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u0018\u0010\u001c\u001a\u00020\u001dX¦\u000e¢\u0006\f\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u0018\u0010\"\u001a\u00020#X¦\u000e¢\u0006\f\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u0018\u0010(\u001a\u00020)X¦\u000e¢\u0006\f\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006/À\u0006\u0001"}, d2 = {"Landroidx/compose/ui/node/ComposeUiNode;", "", "compositeKeyHash", "", "getCompositeKeyHash$annotations", "()V", "getCompositeKeyHash", "()I", "setCompositeKeyHash", "(I)V", "compositionLocalMap", "Landroidx/compose/runtime/CompositionLocalMap;", "getCompositionLocalMap", "()Landroidx/compose/runtime/CompositionLocalMap;", "setCompositionLocalMap", "(Landroidx/compose/runtime/CompositionLocalMap;)V", "density", "Landroidx/compose/ui/unit/Density;", "getDensity", "()Landroidx/compose/ui/unit/Density;", "setDensity", "(Landroidx/compose/ui/unit/Density;)V", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "getLayoutDirection", "()Landroidx/compose/ui/unit/LayoutDirection;", "setLayoutDirection", "(Landroidx/compose/ui/unit/LayoutDirection;)V", "measurePolicy", "Landroidx/compose/ui/layout/MeasurePolicy;", "getMeasurePolicy", "()Landroidx/compose/ui/layout/MeasurePolicy;", "setMeasurePolicy", "(Landroidx/compose/ui/layout/MeasurePolicy;)V", "modifier", "Landroidx/compose/ui/Modifier;", "getModifier", "()Landroidx/compose/ui/Modifier;", "setModifier", "(Landroidx/compose/ui/Modifier;)V", "viewConfiguration", "Landroidx/compose/ui/platform/ViewConfiguration;", "getViewConfiguration", "()Landroidx/compose/ui/platform/ViewConfiguration;", "setViewConfiguration", "(Landroidx/compose/ui/platform/ViewConfiguration;)V", "Companion", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public interface ComposeUiNode {
    public static final androidx.compose.ui.node.ComposeUiNode.Companion Companion = null;

    /* compiled from: ComposeUiNode.kt */
    @kotlin.Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R3\u0010\b\u001a\u0019\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0002\b\f8GX\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\r\u0010\u0002\u001a\u0004\b\u000e\u0010\u000fR(\u0010\u0010\u001a\u0019\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0002\b\f¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR(\u0010\u0013\u001a\u0019\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0002\b\f¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR(\u0010\u0016\u001a\u0019\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0002\b\f¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u000fR(\u0010\u0019\u001a\u0019\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0002\b\f¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u000fR(\u0010\u001c\u001a\u0019\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0002\b\f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u000fR(\u0010\u001f\u001a\u0019\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0002\b\f¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u000fR\u0017\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0007¨\u0006$"}, d2 = {"Landroidx/compose/ui/node/ComposeUiNode$Companion;", "", "()V", "Constructor", "Lkotlin/Function0;", "Landroidx/compose/ui/node/ComposeUiNode;", "getConstructor", "()Lkotlin/jvm/functions/Function0;", "SetCompositeKeyHash", "Lkotlin/Function2;", "", "", "Lkotlin/ExtensionFunctionType;", "getSetCompositeKeyHash$annotations", "getSetCompositeKeyHash", "()Lkotlin/jvm/functions/Function2;", "SetDensity", "Landroidx/compose/ui/unit/Density;", "getSetDensity", "SetLayoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "getSetLayoutDirection", "SetMeasurePolicy", "Landroidx/compose/ui/layout/MeasurePolicy;", "getSetMeasurePolicy", "SetModifier", "Landroidx/compose/ui/Modifier;", "getSetModifier", "SetResolvedCompositionLocals", "Landroidx/compose/runtime/CompositionLocalMap;", "getSetResolvedCompositionLocals", "SetViewConfiguration", "Landroidx/compose/ui/platform/ViewConfiguration;", "getSetViewConfiguration", "VirtualConstructor", "getVirtualConstructor", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Companion {
        static final /* synthetic */ androidx.compose.ui.node.ComposeUiNode.Companion $$INSTANCE = null;
        private static final kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> Constructor = null;
        private static final kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> SetCompositeKeyHash = null;
        private static final kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, androidx.compose.ui.unit.Density, kotlin.Unit> SetDensity = null;
        private static final kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, androidx.compose.ui.unit.LayoutDirection, kotlin.Unit> SetLayoutDirection = null;
        private static final kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, androidx.compose.ui.layout.MeasurePolicy, kotlin.Unit> SetMeasurePolicy = null;
        private static final kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, androidx.compose.ui.Modifier, kotlin.Unit> SetModifier = null;
        private static final kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, androidx.compose.runtime.CompositionLocalMap, kotlin.Unit> SetResolvedCompositionLocals = null;
        private static final kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, androidx.compose.ui.platform.ViewConfiguration, kotlin.Unit> SetViewConfiguration = null;
        private static final kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> VirtualConstructor = null;

        static {
                androidx.compose.ui.node.ComposeUiNode$Companion r0 = new androidx.compose.ui.node.ComposeUiNode$Companion
                r0.<init>()
                androidx.compose.ui.node.ComposeUiNode.Companion.$$INSTANCE = r0
                androidx.compose.ui.node.LayoutNode$Companion r0 = androidx.compose.ui.node.LayoutNode.Companion
                kotlin.jvm.functions.Function0 r0 = r0.getConstructor$ui_release()
                androidx.compose.ui.node.ComposeUiNode.Companion.Constructor = r0
                androidx.compose.ui.node.ComposeUiNode$Companion$VirtualConstructor$1 r0 = androidx.compose.ui.node.ComposeUiNode$Companion$VirtualConstructor$1.INSTANCE
                kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
                androidx.compose.ui.node.ComposeUiNode.Companion.VirtualConstructor = r0
                androidx.compose.ui.node.ComposeUiNode$Companion$SetModifier$1 r0 = androidx.compose.ui.node.ComposeUiNode$Companion$SetModifier$1.INSTANCE
                kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
                androidx.compose.ui.node.ComposeUiNode.Companion.SetModifier = r0
                androidx.compose.ui.node.ComposeUiNode$Companion$SetDensity$1 r0 = androidx.compose.ui.node.ComposeUiNode$Companion$SetDensity$1.INSTANCE
                kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
                androidx.compose.ui.node.ComposeUiNode.Companion.SetDensity = r0
                androidx.compose.ui.node.ComposeUiNode$Companion$SetResolvedCompositionLocals$1 r0 = androidx.compose.ui.node.ComposeUiNode$Companion$SetResolvedCompositionLocals$1.INSTANCE
                kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
                androidx.compose.ui.node.ComposeUiNode.Companion.SetResolvedCompositionLocals = r0
                androidx.compose.ui.node.ComposeUiNode$Companion$SetMeasurePolicy$1 r0 = androidx.compose.ui.node.ComposeUiNode$Companion$SetMeasurePolicy$1.INSTANCE
                kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
                androidx.compose.ui.node.ComposeUiNode.Companion.SetMeasurePolicy = r0
                androidx.compose.ui.node.ComposeUiNode$Companion$SetLayoutDirection$1 r0 = androidx.compose.ui.node.ComposeUiNode$Companion$SetLayoutDirection$1.INSTANCE
                kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
                androidx.compose.ui.node.ComposeUiNode.Companion.SetLayoutDirection = r0
                androidx.compose.ui.node.ComposeUiNode$Companion$SetViewConfiguration$1 r0 = androidx.compose.ui.node.ComposeUiNode$Companion$SetViewConfiguration$1.INSTANCE
                kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
                androidx.compose.ui.node.ComposeUiNode.Companion.SetViewConfiguration = r0
                androidx.compose.ui.node.ComposeUiNode$Companion$SetCompositeKeyHash$1 r0 = androidx.compose.ui.node.ComposeUiNode$Companion$SetCompositeKeyHash$1.INSTANCE
                kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
                androidx.compose.ui.node.ComposeUiNode.Companion.SetCompositeKeyHash = r0
                return
        }

        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public static /* synthetic */ void getSetCompositeKeyHash$annotations() {
                return
        }

        public final kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> getConstructor() {
                r1 = this;
                kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> r0 = androidx.compose.ui.node.ComposeUiNode.Companion.Constructor
                return r0
        }

        public final kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> getSetCompositeKeyHash() {
                r1 = this;
                kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> r0 = androidx.compose.ui.node.ComposeUiNode.Companion.SetCompositeKeyHash
                return r0
        }

        public final kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, androidx.compose.ui.unit.Density, kotlin.Unit> getSetDensity() {
                r1 = this;
                kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, androidx.compose.ui.unit.Density, kotlin.Unit> r0 = androidx.compose.ui.node.ComposeUiNode.Companion.SetDensity
                return r0
        }

        public final kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, androidx.compose.ui.unit.LayoutDirection, kotlin.Unit> getSetLayoutDirection() {
                r1 = this;
                kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, androidx.compose.ui.unit.LayoutDirection, kotlin.Unit> r0 = androidx.compose.ui.node.ComposeUiNode.Companion.SetLayoutDirection
                return r0
        }

        public final kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, androidx.compose.ui.layout.MeasurePolicy, kotlin.Unit> getSetMeasurePolicy() {
                r1 = this;
                kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, androidx.compose.ui.layout.MeasurePolicy, kotlin.Unit> r0 = androidx.compose.ui.node.ComposeUiNode.Companion.SetMeasurePolicy
                return r0
        }

        public final kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, androidx.compose.ui.Modifier, kotlin.Unit> getSetModifier() {
                r1 = this;
                kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, androidx.compose.ui.Modifier, kotlin.Unit> r0 = androidx.compose.ui.node.ComposeUiNode.Companion.SetModifier
                return r0
        }

        public final kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, androidx.compose.runtime.CompositionLocalMap, kotlin.Unit> getSetResolvedCompositionLocals() {
                r1 = this;
                kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, androidx.compose.runtime.CompositionLocalMap, kotlin.Unit> r0 = androidx.compose.ui.node.ComposeUiNode.Companion.SetResolvedCompositionLocals
                return r0
        }

        public final kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, androidx.compose.ui.platform.ViewConfiguration, kotlin.Unit> getSetViewConfiguration() {
                r1 = this;
                kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, androidx.compose.ui.platform.ViewConfiguration, kotlin.Unit> r0 = androidx.compose.ui.node.ComposeUiNode.Companion.SetViewConfiguration
                return r0
        }

        public final kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> getVirtualConstructor() {
                r1 = this;
                kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> r0 = androidx.compose.ui.node.ComposeUiNode.Companion.VirtualConstructor
                return r0
        }
    }

    static {
            androidx.compose.ui.node.ComposeUiNode$Companion r0 = androidx.compose.ui.node.ComposeUiNode.Companion.$$INSTANCE
            androidx.compose.ui.node.ComposeUiNode.Companion = r0
            return
    }

    static /* synthetic */ void getCompositeKeyHash$annotations() {
            return
    }

    int getCompositeKeyHash();

    androidx.compose.runtime.CompositionLocalMap getCompositionLocalMap();

    androidx.compose.ui.unit.Density getDensity();

    androidx.compose.ui.unit.LayoutDirection getLayoutDirection();

    androidx.compose.ui.layout.MeasurePolicy getMeasurePolicy();

    androidx.compose.ui.Modifier getModifier();

    androidx.compose.ui.platform.ViewConfiguration getViewConfiguration();

    void setCompositeKeyHash(int r1);

    void setCompositionLocalMap(androidx.compose.runtime.CompositionLocalMap r1);

    void setDensity(androidx.compose.ui.unit.Density r1);

    void setLayoutDirection(androidx.compose.ui.unit.LayoutDirection r1);

    void setMeasurePolicy(androidx.compose.ui.layout.MeasurePolicy r1);

    void setModifier(androidx.compose.ui.Modifier r1);

    void setViewConfiguration(androidx.compose.ui.platform.ViewConfiguration r1);
}
