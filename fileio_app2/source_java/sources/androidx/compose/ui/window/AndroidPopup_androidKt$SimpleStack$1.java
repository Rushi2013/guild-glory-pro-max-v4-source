package androidx.compose.ui.window;
/* compiled from: AndroidPopup.android.kt */
@kotlin.Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u0007H\n¢\u0006\u0004\b\b\u0010\t"}, d2 = {"<anonymous>", "Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/layout/MeasureScope;", "measurables", "", "Landroidx/compose/ui/layout/Measurable;", "constraints", "Landroidx/compose/ui/unit/Constraints;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/MeasureScope;Ljava/util/List;J)Landroidx/compose/ui/layout/MeasureResult;"}, k = 3, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AndroidPopup_androidKt$SimpleStack$1 implements androidx.compose.ui.layout.MeasurePolicy {
    public static final androidx.compose.ui.window.AndroidPopup_androidKt$SimpleStack$1 INSTANCE = null;




    static {
            androidx.compose.ui.window.AndroidPopup_androidKt$SimpleStack$1 r0 = new androidx.compose.ui.window.AndroidPopup_androidKt$SimpleStack$1
            r0.<init>()
            androidx.compose.ui.window.AndroidPopup_androidKt$SimpleStack$1.INSTANCE = r0
            return
    }

    public AndroidPopup_androidKt$SimpleStack$1() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    /* renamed from: measure-3p2s80s */
    public final androidx.compose.ui.layout.MeasureResult mo38measure3p2s80s(androidx.compose.ui.layout.MeasureScope r11, java.util.List<? extends androidx.compose.ui.layout.Measurable> r12, long r13) {
            r10 = this;
            int r0 = r12.size()
            if (r0 == 0) goto L8b
            r1 = 1
            r2 = 0
            if (r0 == r1) goto L68
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = r12.size()
            r0.<init>(r1)
            int r1 = r12.size()
            r3 = r2
        L18:
            if (r3 >= r1) goto L2d
            java.lang.Object r4 = r12.get(r3)
            r5 = r0
            java.util.Collection r5 = (java.util.Collection) r5
            androidx.compose.ui.layout.Measurable r4 = (androidx.compose.ui.layout.Measurable) r4
            androidx.compose.ui.layout.Placeable r4 = r4.mo5175measureBRTryo0(r13)
            r5.add(r4)
            int r3 = r3 + 1
            goto L18
        L2d:
            java.util.List r0 = (java.util.List) r0
            int r12 = kotlin.collections.CollectionsKt.getLastIndex(r0)
            if (r12 < 0) goto L55
            r13 = r2
            r14 = r13
        L37:
            java.lang.Object r1 = r0.get(r2)
            androidx.compose.ui.layout.Placeable r1 = (androidx.compose.ui.layout.Placeable) r1
            int r3 = r1.getWidth()
            int r13 = java.lang.Math.max(r13, r3)
            int r1 = r1.getHeight()
            int r14 = java.lang.Math.max(r14, r1)
            if (r2 == r12) goto L52
            int r2 = r2 + 1
            goto L37
        L52:
            r4 = r13
            r5 = r14
            goto L57
        L55:
            r4 = r2
            r5 = r4
        L57:
            androidx.compose.ui.window.AndroidPopup_androidKt$SimpleStack$1$3 r12 = new androidx.compose.ui.window.AndroidPopup_androidKt$SimpleStack$1$3
            r12.<init>(r0)
            r7 = r12
            kotlin.jvm.functions.Function1 r7 = (kotlin.jvm.functions.Function1) r7
            r8 = 4
            r9 = 0
            r6 = 0
            r3 = r11
            androidx.compose.ui.layout.MeasureResult r11 = androidx.compose.ui.layout.MeasureScope.layout$default(r3, r4, r5, r6, r7, r8, r9)
            goto L9a
        L68:
            java.lang.Object r12 = r12.get(r2)
            androidx.compose.ui.layout.Measurable r12 = (androidx.compose.ui.layout.Measurable) r12
            androidx.compose.ui.layout.Placeable r12 = r12.mo5175measureBRTryo0(r13)
            int r1 = r12.getWidth()
            int r2 = r12.getHeight()
            androidx.compose.ui.window.AndroidPopup_androidKt$SimpleStack$1$2 r13 = new androidx.compose.ui.window.AndroidPopup_androidKt$SimpleStack$1$2
            r13.<init>(r12)
            r4 = r13
            kotlin.jvm.functions.Function1 r4 = (kotlin.jvm.functions.Function1) r4
            r5 = 4
            r6 = 0
            r3 = 0
            r0 = r11
            androidx.compose.ui.layout.MeasureResult r11 = androidx.compose.ui.layout.MeasureScope.layout$default(r0, r1, r2, r3, r4, r5, r6)
            goto L9a
        L8b:
            androidx.compose.ui.window.AndroidPopup_androidKt$SimpleStack$1$1 r12 = androidx.compose.ui.window.AndroidPopup_androidKt$SimpleStack$1.AnonymousClass1.INSTANCE
            r4 = r12
            kotlin.jvm.functions.Function1 r4 = (kotlin.jvm.functions.Function1) r4
            r5 = 4
            r6 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r0 = r11
            androidx.compose.ui.layout.MeasureResult r11 = androidx.compose.ui.layout.MeasureScope.layout$default(r0, r1, r2, r3, r4, r5, r6)
        L9a:
            return r11
    }
}
