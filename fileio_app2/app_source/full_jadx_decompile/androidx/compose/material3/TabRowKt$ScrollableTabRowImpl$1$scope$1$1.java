package androidx.compose.material3;
/* compiled from: TabRow.kt */
@kotlin.Metadata(d1 = {"\u0000U\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u0016\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0016J=\u0010\f\u001a\u00020\r*\u00020\r2/\u0010\u000e\u001a+\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\u00130\u000f¢\u0006\u0002\b\u0014H\u0016J\u001c\u0010\u0015\u001a\u00020\r*\u00020\r2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0016R\u001d\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u001a"}, d2 = {"androidx/compose/material3/TabRowKt$ScrollableTabRowImpl$1$scope$1$1", "Landroidx/compose/material3/TabIndicatorScope;", "Landroidx/compose/material3/TabPositionsHolder;", "tabPositions", "Landroidx/compose/runtime/MutableState;", "", "Landroidx/compose/material3/TabPosition;", "getTabPositions", "()Landroidx/compose/runtime/MutableState;", "setTabPositions", "", "positions", "tabIndicatorLayout", "Landroidx/compose/ui/Modifier;", "measure", "Lkotlin/Function4;", "Landroidx/compose/ui/layout/MeasureScope;", "Landroidx/compose/ui/layout/Measurable;", "Landroidx/compose/ui/unit/Constraints;", "Landroidx/compose/ui/layout/MeasureResult;", "Lkotlin/ExtensionFunctionType;", "tabIndicatorOffset", "selectedTabIndex", "", "matchContentSize", "", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TabRowKt$ScrollableTabRowImpl$1$scope$1$1 implements androidx.compose.material3.TabIndicatorScope, androidx.compose.material3.TabPositionsHolder {
    private final androidx.compose.runtime.MutableState<java.util.List<androidx.compose.material3.TabPosition>> tabPositions;

    TabRowKt$ScrollableTabRowImpl$1$scope$1$1() {
            r3 = this;
            r3.<init>()
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
            r1 = 0
            r2 = 2
            androidx.compose.runtime.MutableState r0 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r0, r1, r2, r1)
            r3.tabPositions = r0
            return
    }

    public final androidx.compose.runtime.MutableState<java.util.List<androidx.compose.material3.TabPosition>> getTabPositions() {
            r1 = this;
            androidx.compose.runtime.MutableState<java.util.List<androidx.compose.material3.TabPosition>> r0 = r1.tabPositions
            return r0
    }

    @Override // androidx.compose.material3.TabPositionsHolder
    public void setTabPositions(java.util.List<androidx.compose.material3.TabPosition> r2) {
            r1 = this;
            androidx.compose.runtime.MutableState<java.util.List<androidx.compose.material3.TabPosition>> r0 = r1.tabPositions
            r0.setValue(r2)
            return
    }

    @Override // androidx.compose.material3.TabIndicatorScope
    public androidx.compose.ui.Modifier tabIndicatorLayout(androidx.compose.ui.Modifier r2, kotlin.jvm.functions.Function4<? super androidx.compose.ui.layout.MeasureScope, ? super androidx.compose.ui.layout.Measurable, ? super androidx.compose.ui.unit.Constraints, ? super java.util.List<androidx.compose.material3.TabPosition>, ? extends androidx.compose.ui.layout.MeasureResult> r3) {
            r1 = this;
            androidx.compose.material3.TabRowKt$ScrollableTabRowImpl$1$scope$1$1$tabIndicatorLayout$1 r0 = new androidx.compose.material3.TabRowKt$ScrollableTabRowImpl$1$scope$1$1$tabIndicatorLayout$1
            r0.<init>(r3, r1)
            kotlin.jvm.functions.Function3 r0 = (kotlin.jvm.functions.Function3) r0
            androidx.compose.ui.Modifier r2 = androidx.compose.ui.layout.LayoutModifierKt.layout(r2, r0)
            return r2
    }

    @Override // androidx.compose.material3.TabIndicatorScope
    public androidx.compose.ui.Modifier tabIndicatorOffset(androidx.compose.ui.Modifier r3, int r4, boolean r5) {
            r2 = this;
            androidx.compose.material3.TabIndicatorModifier r0 = new androidx.compose.material3.TabIndicatorModifier
            androidx.compose.runtime.MutableState<java.util.List<androidx.compose.material3.TabPosition>> r1 = r2.tabPositions
            androidx.compose.runtime.State r1 = (androidx.compose.runtime.State) r1
            r0.<init>(r1, r4, r5)
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            androidx.compose.ui.Modifier r3 = r3.then(r0)
            return r3
    }
}
