package androidx.activity.compose;
/* compiled from: ReportDrawn.kt */
@kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0001¢\u0006\u0002\u0010\u0007J\t\u0010\f\u001a\u00020\u0002H\u0096\u0002J\u0016\u0010\r\u001a\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0001H\u0002J\u0006\u0010\u000e\u001a\u00020\u0002R \u0010\b\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0001\u0012\u0004\u0012\u00020\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Landroidx/activity/compose/ReportDrawnComposition;", "Lkotlin/Function0;", "", "fullyDrawnReporter", "Landroidx/activity/FullyDrawnReporter;", "predicate", "", "(Landroidx/activity/FullyDrawnReporter;Lkotlin/jvm/functions/Function0;)V", "checkReporter", "Lkotlin/Function1;", "snapshotStateObserver", "Landroidx/compose/runtime/snapshots/SnapshotStateObserver;", "invoke", "observeReporter", "removeReporter", "activity-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class ReportDrawnComposition implements kotlin.jvm.functions.Function0<kotlin.Unit> {
    private final kotlin.jvm.functions.Function1<kotlin.jvm.functions.Function0<java.lang.Boolean>, kotlin.Unit> checkReporter;
    private final androidx.activity.FullyDrawnReporter fullyDrawnReporter;
    private final kotlin.jvm.functions.Function0<java.lang.Boolean> predicate;
    private final androidx.compose.runtime.snapshots.SnapshotStateObserver snapshotStateObserver;

    public ReportDrawnComposition(androidx.activity.FullyDrawnReporter r3, kotlin.jvm.functions.Function0<java.lang.Boolean> r4) {
            r2 = this;
            r2.<init>()
            r2.fullyDrawnReporter = r3
            r2.predicate = r4
            androidx.compose.runtime.snapshots.SnapshotStateObserver r0 = new androidx.compose.runtime.snapshots.SnapshotStateObserver
            androidx.activity.compose.ReportDrawnComposition$snapshotStateObserver$1 r1 = androidx.activity.compose.ReportDrawnComposition$snapshotStateObserver$1.INSTANCE
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            r0.<init>(r1)
            r0.start()
            r2.snapshotStateObserver = r0
            androidx.activity.compose.ReportDrawnComposition$checkReporter$1 r0 = new androidx.activity.compose.ReportDrawnComposition$checkReporter$1
            r0.<init>(r2)
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            r2.checkReporter = r0
            r0 = r2
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            r3.addOnReportDrawnListener(r0)
            boolean r0 = r3.isFullyDrawnReported()
            if (r0 != 0) goto L30
            r3.addReporter()
            r2.observeReporter(r4)
        L30:
            return
    }

    public static final /* synthetic */ void access$observeReporter(androidx.activity.compose.ReportDrawnComposition r0, kotlin.jvm.functions.Function0 r1) {
            r0.observeReporter(r1)
            return
    }

    private final void observeReporter(kotlin.jvm.functions.Function0<java.lang.Boolean> r5) {
            r4 = this;
            kotlin.jvm.internal.Ref$BooleanRef r0 = new kotlin.jvm.internal.Ref$BooleanRef
            r0.<init>()
            androidx.compose.runtime.snapshots.SnapshotStateObserver r1 = r4.snapshotStateObserver
            kotlin.jvm.functions.Function1<kotlin.jvm.functions.Function0<java.lang.Boolean>, kotlin.Unit> r2 = r4.checkReporter
            androidx.activity.compose.ReportDrawnComposition$observeReporter$1 r3 = new androidx.activity.compose.ReportDrawnComposition$observeReporter$1
            r3.<init>(r0, r5)
            kotlin.jvm.functions.Function0 r3 = (kotlin.jvm.functions.Function0) r3
            r1.observeReads(r5, r2, r3)
            boolean r5 = r0.element
            if (r5 == 0) goto L1a
            r4.removeReporter()
        L1a:
            return
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ kotlin.Unit invoke() {
            r1 = this;
            r1.invoke2()
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
    }

    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public void invoke2() {
            r1 = this;
            androidx.compose.runtime.snapshots.SnapshotStateObserver r0 = r1.snapshotStateObserver
            r0.clear()
            androidx.compose.runtime.snapshots.SnapshotStateObserver r0 = r1.snapshotStateObserver
            r0.stop()
            return
    }

    public final void removeReporter() {
            r2 = this;
            androidx.compose.runtime.snapshots.SnapshotStateObserver r0 = r2.snapshotStateObserver
            kotlin.jvm.functions.Function0<java.lang.Boolean> r1 = r2.predicate
            r0.clear(r1)
            androidx.activity.FullyDrawnReporter r0 = r2.fullyDrawnReporter
            boolean r0 = r0.isFullyDrawnReported()
            if (r0 != 0) goto L14
            androidx.activity.FullyDrawnReporter r0 = r2.fullyDrawnReporter
            r0.removeReporter()
        L14:
            r2.invoke2()
            return
    }
}
