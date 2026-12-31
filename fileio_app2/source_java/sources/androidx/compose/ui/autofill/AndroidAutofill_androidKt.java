package androidx.compose.ui.autofill;
/* compiled from: AndroidAutofill.android.kt */
@kotlin.Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u001a\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0001\u001a\u0014\u0010\u0006\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0007\u001a\u00020\bH\u0001¨\u0006\t"}, d2 = {"performAutofill", "", "Landroidx/compose/ui/autofill/AndroidAutofill;", "values", "Landroid/util/SparseArray;", "Landroid/view/autofill/AutofillValue;", "populateViewStructure", "root", "Landroid/view/ViewStructure;", "ui_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AndroidAutofill_androidKt {
    public static final void performAutofill(androidx.compose.ui.autofill.AndroidAutofill r6, android.util.SparseArray<android.view.autofill.AutofillValue> r7) {
            int r0 = r7.size()
            r1 = 0
        L5:
            if (r1 >= r0) goto L5e
            int r2 = r7.keyAt(r1)
            java.lang.Object r3 = r7.get(r2)
            android.view.autofill.AutofillValue r3 = (android.view.autofill.AutofillValue) r3
            androidx.compose.ui.autofill.AutofillApi26Helper r4 = androidx.compose.ui.autofill.AutofillApi26Helper.INSTANCE
            boolean r4 = r4.isText(r3)
            if (r4 == 0) goto L2b
            androidx.compose.ui.autofill.AutofillTree r4 = r6.getAutofillTree()
            androidx.compose.ui.autofill.AutofillApi26Helper r5 = androidx.compose.ui.autofill.AutofillApi26Helper.INSTANCE
            java.lang.CharSequence r3 = r5.textValue(r3)
            java.lang.String r3 = r3.toString()
            r4.performAutofill(r2, r3)
            goto L43
        L2b:
            androidx.compose.ui.autofill.AutofillApi26Helper r2 = androidx.compose.ui.autofill.AutofillApi26Helper.INSTANCE
            boolean r2 = r2.isDate(r3)
            if (r2 != 0) goto L56
            androidx.compose.ui.autofill.AutofillApi26Helper r2 = androidx.compose.ui.autofill.AutofillApi26Helper.INSTANCE
            boolean r2 = r2.isList(r3)
            if (r2 != 0) goto L4e
            androidx.compose.ui.autofill.AutofillApi26Helper r2 = androidx.compose.ui.autofill.AutofillApi26Helper.INSTANCE
            boolean r2 = r2.isToggle(r3)
            if (r2 != 0) goto L46
        L43:
            int r1 = r1 + 1
            goto L5
        L46:
            kotlin.NotImplementedError r6 = new kotlin.NotImplementedError
            java.lang.String r7 = "An operation is not implemented: b/138604541:  Add onFill() callback for toggle"
            r6.<init>(r7)
            throw r6
        L4e:
            kotlin.NotImplementedError r6 = new kotlin.NotImplementedError
            java.lang.String r7 = "An operation is not implemented: b/138604541: Add onFill() callback for list"
            r6.<init>(r7)
            throw r6
        L56:
            kotlin.NotImplementedError r6 = new kotlin.NotImplementedError
            java.lang.String r7 = "An operation is not implemented: b/138604541: Add onFill() callback for date"
            r6.<init>(r7)
            throw r6
        L5e:
            return
    }

    public static final void populateViewStructure(androidx.compose.ui.autofill.AndroidAutofill r16, android.view.ViewStructure r17) {
            r0 = r17
            androidx.compose.ui.autofill.AutofillApi23Helper r1 = androidx.compose.ui.autofill.AutofillApi23Helper.INSTANCE
            androidx.compose.ui.autofill.AutofillTree r2 = r16.getAutofillTree()
            java.util.Map r2 = r2.getChildren()
            int r2 = r2.size()
            int r1 = r1.addChildCount(r0, r2)
            androidx.compose.ui.autofill.AutofillTree r2 = r16.getAutofillTree()
            java.util.Map r2 = r2.getChildren()
            java.util.Set r2 = r2.entrySet()
            java.util.Iterator r2 = r2.iterator()
        L24:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto Lec
            java.lang.Object r3 = r2.next()
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            java.lang.Object r4 = r3.getKey()
            java.lang.Number r4 = (java.lang.Number) r4
            int r7 = r4.intValue()
            java.lang.Object r3 = r3.getValue()
            androidx.compose.ui.autofill.AutofillNode r3 = (androidx.compose.ui.autofill.AutofillNode) r3
            androidx.compose.ui.autofill.AutofillApi23Helper r4 = androidx.compose.ui.autofill.AutofillApi23Helper.INSTANCE
            android.view.ViewStructure r4 = r4.newChild(r0, r1)
            if (r4 == 0) goto Le8
            androidx.compose.ui.autofill.AutofillApi26Helper r5 = androidx.compose.ui.autofill.AutofillApi26Helper.INSTANCE
            androidx.compose.ui.autofill.AutofillApi26Helper r6 = androidx.compose.ui.autofill.AutofillApi26Helper.INSTANCE
            android.view.autofill.AutofillId r6 = r6.getAutofillId(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6)
            r5.setAutofillId(r4, r6, r7)
            androidx.compose.ui.autofill.AutofillApi23Helper r5 = androidx.compose.ui.autofill.AutofillApi23Helper.INSTANCE
            android.view.View r6 = r16.getView()
            android.content.Context r6 = r6.getContext()
            java.lang.String r8 = r6.getPackageName()
            r9 = 0
            r10 = 0
            r6 = r4
            r5.setId(r6, r7, r8, r9, r10)
            androidx.compose.ui.autofill.AutofillApi26Helper r5 = androidx.compose.ui.autofill.AutofillApi26Helper.INSTANCE
            androidx.compose.ui.autofill.ContentDataType$Companion r6 = androidx.compose.ui.autofill.ContentDataType.Companion
            int r6 = r6.m3468getTextA48pgw8()
            r5.setAutofillType(r4, r6)
            androidx.compose.ui.autofill.AutofillApi26Helper r5 = androidx.compose.ui.autofill.AutofillApi26Helper.INSTANCE
            java.util.List r6 = r3.getAutofillTypes()
            java.util.ArrayList r7 = new java.util.ArrayList
            int r8 = r6.size()
            r7.<init>(r8)
            int r8 = r6.size()
            r9 = 0
            r10 = r9
        L8a:
            if (r10 >= r8) goto L9f
            java.lang.Object r11 = r6.get(r10)
            r12 = r7
            java.util.Collection r12 = (java.util.Collection) r12
            androidx.compose.ui.autofill.AutofillType r11 = (androidx.compose.ui.autofill.AutofillType) r11
            java.lang.String r11 = androidx.compose.ui.autofill.AndroidAutofillType_androidKt.getAndroidType(r11)
            r12.add(r11)
            int r10 = r10 + 1
            goto L8a
        L9f:
            java.util.List r7 = (java.util.List) r7
            java.util.Collection r7 = (java.util.Collection) r7
            java.lang.String[] r6 = new java.lang.String[r9]
            java.lang.Object[] r6 = r7.toArray(r6)
            java.lang.String[] r6 = (java.lang.String[]) r6
            r5.setAutofillHints(r4, r6)
            androidx.compose.ui.geometry.Rect r3 = r3.getBoundingBox()
            if (r3 != 0) goto Lbc
            java.lang.String r3 = "Autofill Warning"
            java.lang.String r4 = "Bounding box not set.\n                        Did you call perform autofillTree before the component was positioned? "
            android.util.Log.w(r3, r4)
            goto Le8
        Lbc:
            float r5 = r3.getLeft()
            int r10 = java.lang.Math.round(r5)
            float r5 = r3.getTop()
            int r11 = java.lang.Math.round(r5)
            float r5 = r3.getRight()
            int r5 = java.lang.Math.round(r5)
            float r3 = r3.getBottom()
            int r3 = java.lang.Math.round(r3)
            int r14 = r5 - r10
            int r15 = r3 - r11
            androidx.compose.ui.autofill.AutofillApi23Helper r8 = androidx.compose.ui.autofill.AutofillApi23Helper.INSTANCE
            r12 = 0
            r13 = 0
            r9 = r4
            r8.setDimens(r9, r10, r11, r12, r13, r14, r15)
        Le8:
            int r1 = r1 + 1
            goto L24
        Lec:
            return
    }
}
