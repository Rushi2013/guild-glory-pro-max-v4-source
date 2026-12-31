package androidx.compose.ui.autofill;
/* compiled from: Autofill.kt */
@kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB7\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0018\u00010\b¢\u0006\u0002\u0010\u000bJ\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u001b\u001a\u00020\u0013H\u0016R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u001f\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u001d"}, d2 = {"Landroidx/compose/ui/autofill/AutofillNode;", "", "autofillTypes", "", "Landroidx/compose/ui/autofill/AutofillType;", "boundingBox", "Landroidx/compose/ui/geometry/Rect;", "onFill", "Lkotlin/Function1;", "", "", "(Ljava/util/List;Landroidx/compose/ui/geometry/Rect;Lkotlin/jvm/functions/Function1;)V", "getAutofillTypes", "()Ljava/util/List;", "getBoundingBox", "()Landroidx/compose/ui/geometry/Rect;", "setBoundingBox", "(Landroidx/compose/ui/geometry/Rect;)V", "id", "", "getId", "()I", "getOnFill", "()Lkotlin/jvm/functions/Function1;", "equals", "", "other", "hashCode", "Companion", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AutofillNode {
    public static final int $stable = 0;
    public static final androidx.compose.ui.autofill.AutofillNode.Companion Companion = null;
    private static int previousId;
    private final java.util.List<androidx.compose.ui.autofill.AutofillType> autofillTypes;
    private androidx.compose.ui.geometry.Rect boundingBox;
    private final int id;
    private final kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> onFill;

    /* compiled from: Autofill.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0005\u001a\u00020\u0004H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Landroidx/compose/ui/autofill/AutofillNode$Companion;", "", "()V", "previousId", "", "generateId", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

        public static final /* synthetic */ int access$generateId(androidx.compose.ui.autofill.AutofillNode.Companion r0) {
                int r0 = r0.generateId()
                return r0
        }

        private final int generateId() {
                r1 = this;
                monitor-enter(r1)
                androidx.compose.ui.autofill.AutofillNode$Companion r0 = androidx.compose.ui.autofill.AutofillNode.Companion     // Catch: java.lang.Throwable -> L12
                int r0 = androidx.compose.ui.autofill.AutofillNode.access$getPreviousId$cp()     // Catch: java.lang.Throwable -> L12
                int r0 = r0 + 1
                androidx.compose.ui.autofill.AutofillNode.access$setPreviousId$cp(r0)     // Catch: java.lang.Throwable -> L12
                int r0 = androidx.compose.ui.autofill.AutofillNode.access$getPreviousId$cp()     // Catch: java.lang.Throwable -> L12
                monitor-exit(r1)
                return r0
            L12:
                r0 = move-exception
                monitor-exit(r1)
                throw r0
        }
    }

    static {
            androidx.compose.ui.autofill.AutofillNode$Companion r0 = new androidx.compose.ui.autofill.AutofillNode$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.ui.autofill.AutofillNode.Companion = r0
            r0 = 8
            androidx.compose.ui.autofill.AutofillNode.$stable = r0
            return
    }

    public AutofillNode(java.util.List<? extends androidx.compose.ui.autofill.AutofillType> r1, androidx.compose.ui.geometry.Rect r2, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r3) {
            r0 = this;
            r0.<init>()
            r0.autofillTypes = r1
            r0.boundingBox = r2
            r0.onFill = r3
            androidx.compose.ui.autofill.AutofillNode$Companion r1 = androidx.compose.ui.autofill.AutofillNode.Companion
            int r1 = androidx.compose.ui.autofill.AutofillNode.Companion.access$generateId(r1)
            r0.id = r1
            return
    }

    public /* synthetic */ AutofillNode(java.util.List r1, androidx.compose.ui.geometry.Rect r2, kotlin.jvm.functions.Function1 r3, int r4, kotlin.jvm.internal.DefaultConstructorMarker r5) {
            r0 = this;
            r5 = r4 & 1
            if (r5 == 0) goto L8
            java.util.List r1 = kotlin.collections.CollectionsKt.emptyList()
        L8:
            r4 = r4 & 2
            if (r4 == 0) goto Ld
            r2 = 0
        Ld:
            r0.<init>(r1, r2, r3)
            return
    }

    public static final /* synthetic */ int access$getPreviousId$cp() {
            int r0 = androidx.compose.ui.autofill.AutofillNode.previousId
            return r0
    }

    public static final /* synthetic */ void access$setPreviousId$cp(int r0) {
            androidx.compose.ui.autofill.AutofillNode.previousId = r0
            return
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof androidx.compose.ui.autofill.AutofillNode
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            java.util.List<androidx.compose.ui.autofill.AutofillType> r1 = r4.autofillTypes
            androidx.compose.ui.autofill.AutofillNode r5 = (androidx.compose.ui.autofill.AutofillNode) r5
            java.util.List<androidx.compose.ui.autofill.AutofillType> r3 = r5.autofillTypes
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            androidx.compose.ui.geometry.Rect r1 = r4.boundingBox
            androidx.compose.ui.geometry.Rect r3 = r5.boundingBox
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> r1 = r4.onFill
            kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> r5 = r5.onFill
            if (r1 == r5) goto L29
            return r2
        L29:
            return r0
    }

    public final java.util.List<androidx.compose.ui.autofill.AutofillType> getAutofillTypes() {
            r1 = this;
            java.util.List<androidx.compose.ui.autofill.AutofillType> r0 = r1.autofillTypes
            return r0
    }

    public final androidx.compose.ui.geometry.Rect getBoundingBox() {
            r1 = this;
            androidx.compose.ui.geometry.Rect r0 = r1.boundingBox
            return r0
    }

    public final int getId() {
            r1 = this;
            int r0 = r1.id
            return r0
    }

    public final kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> getOnFill() {
            r1 = this;
            kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> r0 = r1.onFill
            return r0
    }

    public int hashCode() {
            r3 = this;
            java.util.List<androidx.compose.ui.autofill.AutofillType> r0 = r3.autofillTypes
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            androidx.compose.ui.geometry.Rect r1 = r3.boundingBox
            r2 = 0
            if (r1 == 0) goto L12
            int r1 = r1.hashCode()
            goto L13
        L12:
            r1 = r2
        L13:
            int r0 = r0 + r1
            int r0 = r0 * 31
            kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> r1 = r3.onFill
            if (r1 == 0) goto L1e
            int r2 = r1.hashCode()
        L1e:
            int r0 = r0 + r2
            return r0
    }

    public final void setBoundingBox(androidx.compose.ui.geometry.Rect r1) {
            r0 = this;
            r0.boundingBox = r1
            return
    }
}
