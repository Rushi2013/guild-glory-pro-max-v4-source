package androidx.compose.foundation.text.selection;
/* compiled from: SelectionRegistrarImpl.kt */
@kotlin.Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b \b\u0000\u0018\u0000 d2\u00020\u0001:\u0001dB\u0007\b\u0016¢\u0006\u0002\u0010\u0002B\u000f\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010L\u001a\u00020\u0004H\u0016J\u0010\u0010M\u001a\u00020\r2\u0006\u0010N\u001a\u00020\u0004H\u0016J\u0010\u0010O\u001a\u00020\r2\u0006\u0010N\u001a\u00020\u0004H\u0016JB\u0010P\u001a\u00020\u001d2\u0006\u0010Q\u001a\u00020\u001e2\u0006\u0010R\u001a\u00020\u001f2\u0006\u0010S\u001a\u00020\u001f2\u0006\u0010T\u001a\u00020\u001d2\u0006\u0010U\u001a\u00020 2\u0006\u0010V\u001a\u00020\u001dH\u0016ø\u0001\u0000¢\u0006\u0004\bW\u0010XJ\b\u0010Y\u001a\u00020\rH\u0016J\u0018\u0010Z\u001a\u00020\r2\u0006\u0010N\u001a\u00020\u00042\u0006\u0010V\u001a\u00020\u001dH\u0016J2\u0010[\u001a\u00020\r2\u0006\u0010Q\u001a\u00020\u001e2\u0006\u0010\\\u001a\u00020\u001f2\u0006\u0010U\u001a\u00020 2\u0006\u0010V\u001a\u00020\u001dH\u0016ø\u0001\u0000¢\u0006\u0004\b]\u0010^J\u0014\u0010_\u001a\b\u0012\u0004\u0012\u00020\b0<2\u0006\u0010`\u001a\u00020\u001eJ\u0010\u0010a\u001a\u00020\b2\u0006\u0010b\u001a\u00020\bH\u0016J\u0010\u0010c\u001a\u00020\r2\u0006\u0010b\u001a\u00020\bH\u0016R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R(\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\r\u0018\u00010\fX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0012\u0010\u0012\u001a\u00060\u0013j\u0002`\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R(\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\r\u0018\u00010\fX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u000f\"\u0004\b\u0017\u0010\u0011R(\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\r\u0018\u00010\fX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u000f\"\u0004\b\u001a\u0010\u0011RF\u0010\u001b\u001a.\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001cX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\"\u0010%\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010&X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R.\u0010+\u001a\u0016\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\r\u0018\u00010,X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R:\u00101\u001a\"\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\r\u0018\u000102X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\u001a\u00107\u001a\b\u0012\u0004\u0012\u00020\b088@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b9\u0010:R\u001a\u0010;\u001a\b\u0012\u0004\u0012\u00020\b0<8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b=\u0010>R\u001a\u0010?\u001a\u00020\u001dX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR7\u0010F\u001a\b\u0012\u0004\u0012\u00020E082\f\u0010D\u001a\b\u0012\u0004\u0012\u00020E088V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\bJ\u0010K\u001a\u0004\bG\u0010:\"\u0004\bH\u0010I\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006e"}, d2 = {"Landroidx/compose/foundation/text/selection/SelectionRegistrarImpl;", "Landroidx/compose/foundation/text/selection/SelectionRegistrar;", "()V", "initialIncrementId", "", "(J)V", "_selectableMap", "Landroidx/collection/MutableLongObjectMap;", "Landroidx/compose/foundation/text/selection/Selectable;", "_selectables", "", "afterSelectableUnsubscribe", "Lkotlin/Function1;", "", "getAfterSelectableUnsubscribe$foundation_release", "()Lkotlin/jvm/functions/Function1;", "setAfterSelectableUnsubscribe$foundation_release", "(Lkotlin/jvm/functions/Function1;)V", "incrementId", "Ljava/util/concurrent/atomic/AtomicLong;", "Landroidx/compose/foundation/AtomicLong;", "onPositionChangeCallback", "getOnPositionChangeCallback$foundation_release", "setOnPositionChangeCallback$foundation_release", "onSelectableChangeCallback", "getOnSelectableChangeCallback$foundation_release", "setOnSelectableChangeCallback$foundation_release", "onSelectionUpdateCallback", "Lkotlin/Function6;", "", "Landroidx/compose/ui/layout/LayoutCoordinates;", "Landroidx/compose/ui/geometry/Offset;", "Landroidx/compose/foundation/text/selection/SelectionAdjustment;", "getOnSelectionUpdateCallback$foundation_release", "()Lkotlin/jvm/functions/Function6;", "setOnSelectionUpdateCallback$foundation_release", "(Lkotlin/jvm/functions/Function6;)V", "onSelectionUpdateEndCallback", "Lkotlin/Function0;", "getOnSelectionUpdateEndCallback$foundation_release", "()Lkotlin/jvm/functions/Function0;", "setOnSelectionUpdateEndCallback$foundation_release", "(Lkotlin/jvm/functions/Function0;)V", "onSelectionUpdateSelectAll", "Lkotlin/Function2;", "getOnSelectionUpdateSelectAll$foundation_release", "()Lkotlin/jvm/functions/Function2;", "setOnSelectionUpdateSelectAll$foundation_release", "(Lkotlin/jvm/functions/Function2;)V", "onSelectionUpdateStartCallback", "Lkotlin/Function4;", "getOnSelectionUpdateStartCallback$foundation_release", "()Lkotlin/jvm/functions/Function4;", "setOnSelectionUpdateStartCallback$foundation_release", "(Lkotlin/jvm/functions/Function4;)V", "selectableMap", "Landroidx/collection/LongObjectMap;", "getSelectableMap$foundation_release", "()Landroidx/collection/LongObjectMap;", "selectables", "", "getSelectables$foundation_release", "()Ljava/util/List;", "sorted", "getSorted$foundation_release", "()Z", "setSorted$foundation_release", "(Z)V", "<set-?>", "Landroidx/compose/foundation/text/selection/Selection;", "subselections", "getSubselections", "setSubselections", "(Landroidx/collection/LongObjectMap;)V", "subselections$delegate", "Landroidx/compose/runtime/MutableState;", "nextSelectableId", "notifyPositionChange", "selectableId", "notifySelectableChange", "notifySelectionUpdate", "layoutCoordinates", "newPosition", "previousPosition", "isStartHandle", "adjustment", "isInTouchMode", "notifySelectionUpdate-njBpvok", "(Landroidx/compose/ui/layout/LayoutCoordinates;JJZLandroidx/compose/foundation/text/selection/SelectionAdjustment;Z)Z", "notifySelectionUpdateEnd", "notifySelectionUpdateSelectAll", "notifySelectionUpdateStart", "startPosition", "notifySelectionUpdateStart-ubNVwUQ", "(Landroidx/compose/ui/layout/LayoutCoordinates;JLandroidx/compose/foundation/text/selection/SelectionAdjustment;Z)V", "sort", "containerLayoutCoordinates", "subscribe", "selectable", "unsubscribe", "Companion", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class SelectionRegistrarImpl implements androidx.compose.foundation.text.selection.SelectionRegistrar {
    public static final int $stable = 0;
    public static final androidx.compose.foundation.text.selection.SelectionRegistrarImpl.Companion Companion = null;
    private static final androidx.compose.runtime.saveable.Saver<androidx.compose.foundation.text.selection.SelectionRegistrarImpl, java.lang.Long> Saver = null;
    private final androidx.collection.MutableLongObjectMap<androidx.compose.foundation.text.selection.Selectable> _selectableMap;
    private final java.util.List<androidx.compose.foundation.text.selection.Selectable> _selectables;
    private kotlin.jvm.functions.Function1<? super java.lang.Long, kotlin.Unit> afterSelectableUnsubscribe;
    private java.util.concurrent.atomic.AtomicLong incrementId;
    private kotlin.jvm.functions.Function1<? super java.lang.Long, kotlin.Unit> onPositionChangeCallback;
    private kotlin.jvm.functions.Function1<? super java.lang.Long, kotlin.Unit> onSelectableChangeCallback;
    private kotlin.jvm.functions.Function6<? super java.lang.Boolean, ? super androidx.compose.ui.layout.LayoutCoordinates, ? super androidx.compose.ui.geometry.Offset, ? super androidx.compose.ui.geometry.Offset, ? super java.lang.Boolean, ? super androidx.compose.foundation.text.selection.SelectionAdjustment, java.lang.Boolean> onSelectionUpdateCallback;
    private kotlin.jvm.functions.Function0<kotlin.Unit> onSelectionUpdateEndCallback;
    private kotlin.jvm.functions.Function2<? super java.lang.Boolean, ? super java.lang.Long, kotlin.Unit> onSelectionUpdateSelectAll;
    private kotlin.jvm.functions.Function4<? super java.lang.Boolean, ? super androidx.compose.ui.layout.LayoutCoordinates, ? super androidx.compose.ui.geometry.Offset, ? super androidx.compose.foundation.text.selection.SelectionAdjustment, kotlin.Unit> onSelectionUpdateStartCallback;
    private boolean sorted;
    private final androidx.compose.runtime.MutableState subselections$delegate;

    /* compiled from: SelectionRegistrarImpl.kt */
    @kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001d\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/compose/foundation/text/selection/SelectionRegistrarImpl$Companion;", "", "()V", "Saver", "Landroidx/compose/runtime/saveable/Saver;", "Landroidx/compose/foundation/text/selection/SelectionRegistrarImpl;", "", "getSaver", "()Landroidx/compose/runtime/saveable/Saver;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

        public final androidx.compose.runtime.saveable.Saver<androidx.compose.foundation.text.selection.SelectionRegistrarImpl, java.lang.Long> getSaver() {
                r1 = this;
                androidx.compose.runtime.saveable.Saver r0 = androidx.compose.foundation.text.selection.SelectionRegistrarImpl.access$getSaver$cp()
                return r0
        }
    }

    public static /* synthetic */ int $r8$lambda$dpnOI5tFKRQkFSVXxW6mS6uMcAk(kotlin.jvm.functions.Function2 r0, java.lang.Object r1, java.lang.Object r2) {
            int r0 = sort$lambda$2(r0, r1, r2)
            return r0
    }

    static {
            androidx.compose.foundation.text.selection.SelectionRegistrarImpl$Companion r0 = new androidx.compose.foundation.text.selection.SelectionRegistrarImpl$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.foundation.text.selection.SelectionRegistrarImpl.Companion = r0
            r0 = 8
            androidx.compose.foundation.text.selection.SelectionRegistrarImpl.$stable = r0
            androidx.compose.foundation.text.selection.SelectionRegistrarImpl$Companion$Saver$1 r0 = androidx.compose.foundation.text.selection.SelectionRegistrarImpl$Companion$Saver$1.INSTANCE
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            androidx.compose.foundation.text.selection.SelectionRegistrarImpl$Companion$Saver$2 r1 = androidx.compose.foundation.text.selection.SelectionRegistrarImpl$Companion$Saver$2.INSTANCE
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            androidx.compose.runtime.saveable.Saver r0 = androidx.compose.runtime.saveable.SaverKt.Saver(r0, r1)
            androidx.compose.foundation.text.selection.SelectionRegistrarImpl.Saver = r0
            return
    }

    public SelectionRegistrarImpl() {
            r2 = this;
            r0 = 1
            r2.<init>(r0)
            return
    }

    private SelectionRegistrarImpl(long r2) {
            r1 = this;
            r1.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.List r0 = (java.util.List) r0
            r1._selectables = r0
            androidx.collection.MutableLongObjectMap r0 = androidx.collection.LongObjectMapKt.mutableLongObjectMapOf()
            r1._selectableMap = r0
            java.util.concurrent.atomic.AtomicLong r0 = new java.util.concurrent.atomic.AtomicLong
            r0.<init>(r2)
            r1.incrementId = r0
            androidx.collection.LongObjectMap r2 = androidx.collection.LongObjectMapKt.emptyLongObjectMap()
            r3 = 0
            r0 = 2
            androidx.compose.runtime.MutableState r2 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r2, r3, r0, r3)
            r1.subselections$delegate = r2
            return
    }

    public /* synthetic */ SelectionRegistrarImpl(long r1, kotlin.jvm.internal.DefaultConstructorMarker r3) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    public static final /* synthetic */ java.util.concurrent.atomic.AtomicLong access$getIncrementId$p(androidx.compose.foundation.text.selection.SelectionRegistrarImpl r0) {
            java.util.concurrent.atomic.AtomicLong r0 = r0.incrementId
            return r0
    }

    public static final /* synthetic */ androidx.compose.runtime.saveable.Saver access$getSaver$cp() {
            androidx.compose.runtime.saveable.Saver<androidx.compose.foundation.text.selection.SelectionRegistrarImpl, java.lang.Long> r0 = androidx.compose.foundation.text.selection.SelectionRegistrarImpl.Saver
            return r0
    }

    private static final int sort$lambda$2(kotlin.jvm.functions.Function2 r0, java.lang.Object r1, java.lang.Object r2) {
            java.lang.Object r0 = r0.invoke(r1, r2)
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            return r0
    }

    public final kotlin.jvm.functions.Function1<java.lang.Long, kotlin.Unit> getAfterSelectableUnsubscribe$foundation_release() {
            r1 = this;
            kotlin.jvm.functions.Function1<? super java.lang.Long, kotlin.Unit> r0 = r1.afterSelectableUnsubscribe
            return r0
    }

    public final kotlin.jvm.functions.Function1<java.lang.Long, kotlin.Unit> getOnPositionChangeCallback$foundation_release() {
            r1 = this;
            kotlin.jvm.functions.Function1<? super java.lang.Long, kotlin.Unit> r0 = r1.onPositionChangeCallback
            return r0
    }

    public final kotlin.jvm.functions.Function1<java.lang.Long, kotlin.Unit> getOnSelectableChangeCallback$foundation_release() {
            r1 = this;
            kotlin.jvm.functions.Function1<? super java.lang.Long, kotlin.Unit> r0 = r1.onSelectableChangeCallback
            return r0
    }

    public final kotlin.jvm.functions.Function6<java.lang.Boolean, androidx.compose.ui.layout.LayoutCoordinates, androidx.compose.ui.geometry.Offset, androidx.compose.ui.geometry.Offset, java.lang.Boolean, androidx.compose.foundation.text.selection.SelectionAdjustment, java.lang.Boolean> getOnSelectionUpdateCallback$foundation_release() {
            r1 = this;
            kotlin.jvm.functions.Function6<? super java.lang.Boolean, ? super androidx.compose.ui.layout.LayoutCoordinates, ? super androidx.compose.ui.geometry.Offset, ? super androidx.compose.ui.geometry.Offset, ? super java.lang.Boolean, ? super androidx.compose.foundation.text.selection.SelectionAdjustment, java.lang.Boolean> r0 = r1.onSelectionUpdateCallback
            return r0
    }

    public final kotlin.jvm.functions.Function0<kotlin.Unit> getOnSelectionUpdateEndCallback$foundation_release() {
            r1 = this;
            kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r1.onSelectionUpdateEndCallback
            return r0
    }

    public final kotlin.jvm.functions.Function2<java.lang.Boolean, java.lang.Long, kotlin.Unit> getOnSelectionUpdateSelectAll$foundation_release() {
            r1 = this;
            kotlin.jvm.functions.Function2<? super java.lang.Boolean, ? super java.lang.Long, kotlin.Unit> r0 = r1.onSelectionUpdateSelectAll
            return r0
    }

    public final kotlin.jvm.functions.Function4<java.lang.Boolean, androidx.compose.ui.layout.LayoutCoordinates, androidx.compose.ui.geometry.Offset, androidx.compose.foundation.text.selection.SelectionAdjustment, kotlin.Unit> getOnSelectionUpdateStartCallback$foundation_release() {
            r1 = this;
            kotlin.jvm.functions.Function4<? super java.lang.Boolean, ? super androidx.compose.ui.layout.LayoutCoordinates, ? super androidx.compose.ui.geometry.Offset, ? super androidx.compose.foundation.text.selection.SelectionAdjustment, kotlin.Unit> r0 = r1.onSelectionUpdateStartCallback
            return r0
    }

    public final androidx.collection.LongObjectMap<androidx.compose.foundation.text.selection.Selectable> getSelectableMap$foundation_release() {
            r1 = this;
            androidx.collection.MutableLongObjectMap<androidx.compose.foundation.text.selection.Selectable> r0 = r1._selectableMap
            androidx.collection.LongObjectMap r0 = (androidx.collection.LongObjectMap) r0
            return r0
    }

    public final java.util.List<androidx.compose.foundation.text.selection.Selectable> getSelectables$foundation_release() {
            r1 = this;
            java.util.List<androidx.compose.foundation.text.selection.Selectable> r0 = r1._selectables
            return r0
    }

    public final boolean getSorted$foundation_release() {
            r1 = this;
            boolean r0 = r1.sorted
            return r0
    }

    @Override // androidx.compose.foundation.text.selection.SelectionRegistrar
    public androidx.collection.LongObjectMap<androidx.compose.foundation.text.selection.Selection> getSubselections() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.subselections$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            androidx.collection.LongObjectMap r0 = (androidx.collection.LongObjectMap) r0
            return r0
    }

    @Override // androidx.compose.foundation.text.selection.SelectionRegistrar
    public long nextSelectableId() {
            r4 = this;
            java.util.concurrent.atomic.AtomicLong r0 = r4.incrementId
            long r0 = r0.getAndIncrement()
        L6:
            r2 = 0
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 != 0) goto L13
            java.util.concurrent.atomic.AtomicLong r0 = r4.incrementId
            long r0 = r0.getAndIncrement()
            goto L6
        L13:
            return r0
    }

    @Override // androidx.compose.foundation.text.selection.SelectionRegistrar
    public void notifyPositionChange(long r2) {
            r1 = this;
            r0 = 0
            r1.sorted = r0
            kotlin.jvm.functions.Function1<? super java.lang.Long, kotlin.Unit> r0 = r1.onPositionChangeCallback
            if (r0 == 0) goto Le
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            r0.invoke(r2)
        Le:
            return
    }

    @Override // androidx.compose.foundation.text.selection.SelectionRegistrar
    public void notifySelectableChange(long r2) {
            r1 = this;
            kotlin.jvm.functions.Function1<? super java.lang.Long, kotlin.Unit> r0 = r1.onSelectableChangeCallback
            if (r0 == 0) goto Lb
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            r0.invoke(r2)
        Lb:
            return
    }

    @Override // androidx.compose.foundation.text.selection.SelectionRegistrar
    /* renamed from: notifySelectionUpdate-njBpvok */
    public boolean mo1389notifySelectionUpdatenjBpvok(androidx.compose.ui.layout.LayoutCoordinates r8, long r9, long r11, boolean r13, androidx.compose.foundation.text.selection.SelectionAdjustment r14, boolean r15) {
            r7 = this;
            kotlin.jvm.functions.Function6<? super java.lang.Boolean, ? super androidx.compose.ui.layout.LayoutCoordinates, ? super androidx.compose.ui.geometry.Offset, ? super androidx.compose.ui.geometry.Offset, ? super java.lang.Boolean, ? super androidx.compose.foundation.text.selection.SelectionAdjustment, java.lang.Boolean> r0 = r7.onSelectionUpdateCallback
            if (r0 == 0) goto L21
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r15)
            androidx.compose.ui.geometry.Offset r3 = androidx.compose.ui.geometry.Offset.m3588boximpl(r9)
            androidx.compose.ui.geometry.Offset r4 = androidx.compose.ui.geometry.Offset.m3588boximpl(r11)
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r13)
            r2 = r8
            r6 = r14
            java.lang.Object r8 = r0.invoke(r1, r2, r3, r4, r5, r6)
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            goto L22
        L21:
            r8 = 1
        L22:
            return r8
    }

    @Override // androidx.compose.foundation.text.selection.SelectionRegistrar
    public void notifySelectionUpdateEnd() {
            r1 = this;
            kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r1.onSelectionUpdateEndCallback
            if (r0 == 0) goto L7
            r0.invoke()
        L7:
            return
    }

    @Override // androidx.compose.foundation.text.selection.SelectionRegistrar
    public void notifySelectionUpdateSelectAll(long r2, boolean r4) {
            r1 = this;
            kotlin.jvm.functions.Function2<? super java.lang.Boolean, ? super java.lang.Long, kotlin.Unit> r0 = r1.onSelectionUpdateSelectAll
            if (r0 == 0) goto Lf
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            r0.invoke(r4, r2)
        Lf:
            return
    }

    @Override // androidx.compose.foundation.text.selection.SelectionRegistrar
    /* renamed from: notifySelectionUpdateStart-ubNVwUQ */
    public void mo1390notifySelectionUpdateStartubNVwUQ(androidx.compose.ui.layout.LayoutCoordinates r2, long r3, androidx.compose.foundation.text.selection.SelectionAdjustment r5, boolean r6) {
            r1 = this;
            kotlin.jvm.functions.Function4<? super java.lang.Boolean, ? super androidx.compose.ui.layout.LayoutCoordinates, ? super androidx.compose.ui.geometry.Offset, ? super androidx.compose.foundation.text.selection.SelectionAdjustment, kotlin.Unit> r0 = r1.onSelectionUpdateStartCallback
            if (r0 == 0) goto Lf
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)
            androidx.compose.ui.geometry.Offset r3 = androidx.compose.ui.geometry.Offset.m3588boximpl(r3)
            r0.invoke(r6, r2, r3, r5)
        Lf:
            return
    }

    public final void setAfterSelectableUnsubscribe$foundation_release(kotlin.jvm.functions.Function1<? super java.lang.Long, kotlin.Unit> r1) {
            r0 = this;
            r0.afterSelectableUnsubscribe = r1
            return
    }

    public final void setOnPositionChangeCallback$foundation_release(kotlin.jvm.functions.Function1<? super java.lang.Long, kotlin.Unit> r1) {
            r0 = this;
            r0.onPositionChangeCallback = r1
            return
    }

    public final void setOnSelectableChangeCallback$foundation_release(kotlin.jvm.functions.Function1<? super java.lang.Long, kotlin.Unit> r1) {
            r0 = this;
            r0.onSelectableChangeCallback = r1
            return
    }

    public final void setOnSelectionUpdateCallback$foundation_release(kotlin.jvm.functions.Function6<? super java.lang.Boolean, ? super androidx.compose.ui.layout.LayoutCoordinates, ? super androidx.compose.ui.geometry.Offset, ? super androidx.compose.ui.geometry.Offset, ? super java.lang.Boolean, ? super androidx.compose.foundation.text.selection.SelectionAdjustment, java.lang.Boolean> r1) {
            r0 = this;
            r0.onSelectionUpdateCallback = r1
            return
    }

    public final void setOnSelectionUpdateEndCallback$foundation_release(kotlin.jvm.functions.Function0<kotlin.Unit> r1) {
            r0 = this;
            r0.onSelectionUpdateEndCallback = r1
            return
    }

    public final void setOnSelectionUpdateSelectAll$foundation_release(kotlin.jvm.functions.Function2<? super java.lang.Boolean, ? super java.lang.Long, kotlin.Unit> r1) {
            r0 = this;
            r0.onSelectionUpdateSelectAll = r1
            return
    }

    public final void setOnSelectionUpdateStartCallback$foundation_release(kotlin.jvm.functions.Function4<? super java.lang.Boolean, ? super androidx.compose.ui.layout.LayoutCoordinates, ? super androidx.compose.ui.geometry.Offset, ? super androidx.compose.foundation.text.selection.SelectionAdjustment, kotlin.Unit> r1) {
            r0 = this;
            r0.onSelectionUpdateStartCallback = r1
            return
    }

    public final void setSorted$foundation_release(boolean r1) {
            r0 = this;
            r0.sorted = r1
            return
    }

    public void setSubselections(androidx.collection.LongObjectMap<androidx.compose.foundation.text.selection.Selection> r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.subselections$delegate
            r0.setValue(r2)
            return
    }

    public final java.util.List<androidx.compose.foundation.text.selection.Selectable> sort(androidx.compose.ui.layout.LayoutCoordinates r3) {
            r2 = this;
            boolean r0 = r2.sorted
            if (r0 != 0) goto L18
            java.util.List<androidx.compose.foundation.text.selection.Selectable> r0 = r2._selectables
            androidx.compose.foundation.text.selection.SelectionRegistrarImpl$sort$1 r1 = new androidx.compose.foundation.text.selection.SelectionRegistrarImpl$sort$1
            r1.<init>(r3)
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            androidx.compose.foundation.text.selection.SelectionRegistrarImpl$$ExternalSyntheticLambda0 r3 = new androidx.compose.foundation.text.selection.SelectionRegistrarImpl$$ExternalSyntheticLambda0
            r3.<init>(r1)
            kotlin.collections.CollectionsKt.sortWith(r0, r3)
            r3 = 1
            r2.sorted = r3
        L18:
            java.util.List r3 = r2.getSelectables$foundation_release()
            return r3
    }

    @Override // androidx.compose.foundation.text.selection.SelectionRegistrar
    public androidx.compose.foundation.text.selection.Selectable subscribe(androidx.compose.foundation.text.selection.Selectable r5) {
            r4 = this;
            long r0 = r5.getSelectableId()
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L47
            androidx.collection.MutableLongObjectMap<androidx.compose.foundation.text.selection.Selectable> r0 = r4._selectableMap
            long r1 = r5.getSelectableId()
            boolean r0 = r0.containsKey(r1)
            if (r0 != 0) goto L28
            androidx.collection.MutableLongObjectMap<androidx.compose.foundation.text.selection.Selectable> r0 = r4._selectableMap
            long r1 = r5.getSelectableId()
            r0.set(r1, r5)
            java.util.List<androidx.compose.foundation.text.selection.Selectable> r0 = r4._selectables
            r0.add(r5)
            r0 = 0
            r4.sorted = r0
            return r5
        L28:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Another selectable with the id: "
            r0.<init>(r1)
            java.lang.StringBuilder r5 = r0.append(r5)
            java.lang.String r0 = ".selectableId has already subscribed."
            java.lang.StringBuilder r5 = r5.append(r0)
            java.lang.String r5 = r5.toString()
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r5 = r5.toString()
            r0.<init>(r5)
            throw r0
        L47:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "The selectable contains an invalid id: "
            r0.<init>(r1)
            long r1 = r5.getSelectableId()
            java.lang.StringBuilder r5 = r0.append(r1)
            java.lang.String r5 = r5.toString()
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r5 = r5.toString()
            r0.<init>(r5)
            throw r0
    }

    @Override // androidx.compose.foundation.text.selection.SelectionRegistrar
    public void unsubscribe(androidx.compose.foundation.text.selection.Selectable r4) {
            r3 = this;
            androidx.collection.MutableLongObjectMap<androidx.compose.foundation.text.selection.Selectable> r0 = r3._selectableMap
            long r1 = r4.getSelectableId()
            boolean r0 = r0.containsKey(r1)
            if (r0 != 0) goto Ld
            return
        Ld:
            java.util.List<androidx.compose.foundation.text.selection.Selectable> r0 = r3._selectables
            r0.remove(r4)
            androidx.collection.MutableLongObjectMap<androidx.compose.foundation.text.selection.Selectable> r0 = r3._selectableMap
            long r1 = r4.getSelectableId()
            r0.remove(r1)
            kotlin.jvm.functions.Function1<? super java.lang.Long, kotlin.Unit> r0 = r3.afterSelectableUnsubscribe
            if (r0 == 0) goto L2a
            long r1 = r4.getSelectableId()
            java.lang.Long r4 = java.lang.Long.valueOf(r1)
            r0.invoke(r4)
        L2a:
            return
    }
}
