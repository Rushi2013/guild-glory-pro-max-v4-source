package Y0;
/* renamed from: Y0.a  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0178a extends android.view.View.AccessibilityDelegate {

    /* renamed from: a  reason: collision with root package name */
    public final Y0.AbstractC0179b f3153a;

    public C0178a(Y0.AbstractC0179b r1) {
            r0 = this;
            r0.<init>()
            r0.f3153a = r1
            return
    }

    @Override // android.view.View.AccessibilityDelegate
    public final boolean dispatchPopulateAccessibilityEvent(android.view.View r2, android.view.accessibility.AccessibilityEvent r3) {
            r1 = this;
            Y0.b r0 = r1.f3153a
            android.view.View$AccessibilityDelegate r0 = r0.f3155a
            boolean r2 = r0.dispatchPopulateAccessibilityEvent(r2, r3)
            return r2
    }

    @Override // android.view.View.AccessibilityDelegate
    public final android.view.accessibility.AccessibilityNodeProvider getAccessibilityNodeProvider(android.view.View r2) {
            r1 = this;
            Y0.b r0 = r1.f3153a
            y.s r2 = r0.a(r2)
            if (r2 == 0) goto Ld
            java.lang.Object r2 = r2.f7949e
            android.view.accessibility.AccessibilityNodeProvider r2 = (android.view.accessibility.AccessibilityNodeProvider) r2
            goto Le
        Ld:
            r2 = 0
        Le:
            return r2
    }

    @Override // android.view.View.AccessibilityDelegate
    public final void onInitializeAccessibilityEvent(android.view.View r2, android.view.accessibility.AccessibilityEvent r3) {
            r1 = this;
            Y0.b r0 = r1.f3153a
            android.view.View$AccessibilityDelegate r0 = r0.f3155a
            r0.onInitializeAccessibilityEvent(r2, r3)
            return
    }

    @Override // android.view.View.AccessibilityDelegate
    public final void onInitializeAccessibilityNodeInfo(android.view.View r18, android.view.accessibility.AccessibilityNodeInfo r19) {
            r17 = this;
            r0 = r18
            r1 = r19
            r2 = 1
            Z0.e r3 = new Z0.e
            r3.<init>(r1)
            int r4 = Y0.AbstractC0197u.f3180a
            int r4 = android.os.Build.VERSION.SDK_INT
            r6 = 28
            java.lang.Class<java.lang.Boolean> r7 = java.lang.Boolean.class
            if (r4 < r6) goto L1d
            boolean r8 = Y0.r.c(r18)
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r8)
            goto L2c
        L1d:
            r8 = 2131034185(0x7f050049, float:1.767888E38)
            java.lang.Object r8 = r0.getTag(r8)
            boolean r9 = r7.isInstance(r8)
            if (r9 == 0) goto L2b
            goto L2c
        L2b:
            r8 = 0
        L2c:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            r9 = 0
            if (r8 == 0) goto L39
            boolean r8 = r8.booleanValue()
            if (r8 == 0) goto L39
            r8 = r2
            goto L3a
        L39:
            r8 = r9
        L3a:
            java.lang.String r10 = "androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY"
            if (r4 < r6) goto L42
            A0.z.m(r1, r8)
            goto L52
        L42:
            android.os.Bundle r11 = r19.getExtras()
            if (r11 == 0) goto L52
            int r12 = r11.getInt(r10, r9)
            r12 = r12 & (-2)
            r8 = r8 | r12
            r11.putInt(r10, r8)
        L52:
            if (r4 < r6) goto L5d
            boolean r7 = Y0.r.b(r18)
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r7)
            goto L6d
        L5d:
            r8 = 2131034180(0x7f050044, float:1.767887E38)
            java.lang.Object r8 = r0.getTag(r8)
            boolean r7 = r7.isInstance(r8)
            if (r7 == 0) goto L6c
            r7 = r8
            goto L6d
        L6c:
            r7 = 0
        L6d:
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            if (r7 == 0) goto L79
            boolean r7 = r7.booleanValue()
            if (r7 == 0) goto L79
            r7 = r2
            goto L7a
        L79:
            r7 = r9
        L7a:
            if (r4 < r6) goto L80
            A0.z.r(r1, r7)
            goto L95
        L80:
            android.os.Bundle r8 = r19.getExtras()
            if (r8 == 0) goto L95
            int r11 = r8.getInt(r10, r9)
            r11 = r11 & (-3)
            if (r7 == 0) goto L90
            r7 = 2
            goto L91
        L90:
            r7 = r9
        L91:
            r7 = r7 | r11
            r8.putInt(r10, r7)
        L95:
            java.lang.Class<java.lang.CharSequence> r7 = java.lang.CharSequence.class
            if (r4 < r6) goto L9e
            java.lang.CharSequence r8 = Y0.r.a(r18)
            goto Lad
        L9e:
            r8 = 2131034181(0x7f050045, float:1.7678872E38)
            java.lang.Object r8 = r0.getTag(r8)
            boolean r10 = r7.isInstance(r8)
            if (r10 == 0) goto Lac
            goto Lad
        Lac:
            r8 = 0
        Lad:
            java.lang.CharSequence r8 = (java.lang.CharSequence) r8
            if (r4 < r6) goto Lb5
            A0.z.l(r1, r8)
            goto Lbe
        Lb5:
            android.os.Bundle r6 = r19.getExtras()
            java.lang.String r10 = "androidx.view.accessibility.AccessibilityNodeInfoCompat.PANE_TITLE_KEY"
            r6.putCharSequence(r10, r8)
        Lbe:
            r6 = 30
            if (r4 < r6) goto Lc7
            java.lang.CharSequence r7 = Y0.AbstractC0195s.a(r18)
            goto Ld7
        Lc7:
            r8 = 2131034186(0x7f05004a, float:1.7678882E38)
            java.lang.Object r8 = r0.getTag(r8)
            boolean r7 = r7.isInstance(r8)
            if (r7 == 0) goto Ld6
            r7 = r8
            goto Ld7
        Ld6:
            r7 = 0
        Ld7:
            java.lang.CharSequence r7 = (java.lang.CharSequence) r7
            if (r4 < r6) goto Le1
            U0.a.h(r1, r7)
        Lde:
            r6 = r17
            goto Leb
        Le1:
            android.os.Bundle r6 = r19.getExtras()
            java.lang.String r8 = "androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY"
            r6.putCharSequence(r8, r7)
            goto Lde
        Leb:
            Y0.b r7 = r6.f3153a
            r7.getClass()
            android.view.View$AccessibilityDelegate r7 = r7.f3155a
            r7.onInitializeAccessibilityNodeInfo(r0, r1)
            java.lang.CharSequence r7 = r19.getText()
            r8 = 26
            if (r4 >= r8) goto L20f
            android.os.Bundle r4 = r19.getExtras()
            java.lang.String r8 = "androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY"
            r4.remove(r8)
            android.os.Bundle r4 = r19.getExtras()
            java.lang.String r10 = "androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY"
            r4.remove(r10)
            android.os.Bundle r4 = r19.getExtras()
            java.lang.String r11 = "androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY"
            r4.remove(r11)
            android.os.Bundle r4 = r19.getExtras()
            java.lang.String r12 = "androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY"
            r4.remove(r12)
            r4 = 2131034179(0x7f050043, float:1.7678868E38)
            java.lang.Object r13 = r0.getTag(r4)
            android.util.SparseArray r13 = (android.util.SparseArray) r13
            if (r13 == 0) goto L163
            java.util.ArrayList r14 = new java.util.ArrayList
            r14.<init>()
            r15 = r9
        L132:
            int r5 = r13.size()
            if (r15 >= r5) goto L14d
            java.lang.Object r5 = r13.valueAt(r15)
            java.lang.ref.WeakReference r5 = (java.lang.ref.WeakReference) r5
            java.lang.Object r5 = r5.get()
            if (r5 != 0) goto L14b
            java.lang.Integer r5 = java.lang.Integer.valueOf(r15)
            r14.add(r5)
        L14b:
            int r15 = r15 + r2
            goto L132
        L14d:
            r5 = r9
        L14e:
            int r15 = r14.size()
            if (r5 >= r15) goto L163
            java.lang.Object r15 = r14.get(r5)
            java.lang.Integer r15 = (java.lang.Integer) r15
            int r15 = r15.intValue()
            r13.remove(r15)
            int r5 = r5 + r2
            goto L14e
        L163:
            boolean r5 = r7 instanceof android.text.Spanned
            if (r5 == 0) goto L177
            r5 = r7
            android.text.Spanned r5 = (android.text.Spanned) r5
            int r13 = r7.length()
            java.lang.Class<android.text.style.ClickableSpan> r14 = android.text.style.ClickableSpan.class
            java.lang.Object[] r5 = r5.getSpans(r9, r13, r14)
            android.text.style.ClickableSpan[] r5 = (android.text.style.ClickableSpan[]) r5
            goto L178
        L177:
            r5 = 0
        L178:
            if (r5 == 0) goto L20f
            int r13 = r5.length
            if (r13 <= 0) goto L20f
            android.os.Bundle r1 = r19.getExtras()
            java.lang.String r13 = "androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ACTION_ID_KEY"
            r14 = 2131034112(0x7f050000, float:1.7678732E38)
            r1.putInt(r13, r14)
            java.lang.Object r1 = r0.getTag(r4)
            android.util.SparseArray r1 = (android.util.SparseArray) r1
            if (r1 != 0) goto L198
            android.util.SparseArray r1 = new android.util.SparseArray
            r1.<init>()
            r0.setTag(r4, r1)
        L198:
            r4 = r9
        L199:
            int r13 = r5.length
            if (r4 >= r13) goto L20f
            r13 = r5[r4]
            r14 = r9
        L19f:
            int r15 = r1.size()
            if (r14 >= r15) goto L1be
            java.lang.Object r15 = r1.valueAt(r14)
            java.lang.ref.WeakReference r15 = (java.lang.ref.WeakReference) r15
            java.lang.Object r15 = r15.get()
            android.text.style.ClickableSpan r15 = (android.text.style.ClickableSpan) r15
            boolean r15 = r13.equals(r15)
            if (r15 == 0) goto L1bc
            int r13 = r1.keyAt(r14)
            goto L1c4
        L1bc:
            int r14 = r14 + r2
            goto L19f
        L1be:
            int r13 = Z0.e.f3309d
            int r14 = r13 + 1
            Z0.e.f3309d = r14
        L1c4:
            java.lang.ref.WeakReference r14 = new java.lang.ref.WeakReference
            r15 = r5[r4]
            r14.<init>(r15)
            r1.put(r13, r14)
            r14 = r5[r4]
            r15 = r7
            android.text.Spanned r15 = (android.text.Spanned) r15
            java.util.ArrayList r9 = r3.b(r8)
            int r16 = r15.getSpanStart(r14)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r16)
            r9.add(r2)
            java.util.ArrayList r2 = r3.b(r10)
            int r9 = r15.getSpanEnd(r14)
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            r2.add(r9)
            java.util.ArrayList r2 = r3.b(r11)
            int r9 = r15.getSpanFlags(r14)
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            r2.add(r9)
            java.util.ArrayList r2 = r3.b(r12)
            java.lang.Integer r9 = java.lang.Integer.valueOf(r13)
            r2.add(r9)
            r2 = 1
            int r4 = r4 + r2
            r9 = 0
            goto L199
        L20f:
            r1 = 2131034178(0x7f050042, float:1.7678866E38)
            java.lang.Object r0 = r0.getTag(r1)
            java.util.List r0 = (java.util.List) r0
            if (r0 != 0) goto L21e
            java.util.List r0 = java.util.Collections.emptyList()
        L21e:
            r9 = 0
        L21f:
            int r1 = r0.size()
            if (r9 >= r1) goto L231
            java.lang.Object r1 = r0.get(r9)
            Z0.c r1 = (Z0.c) r1
            r3.a(r1)
            r1 = 1
            int r9 = r9 + r1
            goto L21f
        L231:
            return
    }

    @Override // android.view.View.AccessibilityDelegate
    public final void onPopulateAccessibilityEvent(android.view.View r2, android.view.accessibility.AccessibilityEvent r3) {
            r1 = this;
            Y0.b r0 = r1.f3153a
            android.view.View$AccessibilityDelegate r0 = r0.f3155a
            r0.onPopulateAccessibilityEvent(r2, r3)
            return
    }

    @Override // android.view.View.AccessibilityDelegate
    public final boolean onRequestSendAccessibilityEvent(android.view.ViewGroup r2, android.view.View r3, android.view.accessibility.AccessibilityEvent r4) {
            r1 = this;
            Y0.b r0 = r1.f3153a
            android.view.View$AccessibilityDelegate r0 = r0.f3155a
            boolean r2 = r0.onRequestSendAccessibilityEvent(r2, r3, r4)
            return r2
    }

    @Override // android.view.View.AccessibilityDelegate
    public final boolean performAccessibilityAction(android.view.View r6, int r7, android.os.Bundle r8) {
            r5 = this;
            Y0.b r0 = r5.f3153a
            r0.getClass()
            r1 = 2131034178(0x7f050042, float:1.7678866E38)
            java.lang.Object r1 = r6.getTag(r1)
            java.util.List r1 = (java.util.List) r1
            if (r1 != 0) goto L14
            java.util.List r1 = java.util.Collections.emptyList()
        L14:
            r2 = 0
            r3 = r2
        L16:
            int r4 = r1.size()
            if (r3 >= r4) goto L30
            java.lang.Object r4 = r1.get(r3)
            Z0.c r4 = (Z0.c) r4
            java.lang.Object r4 = r4.f3307a
            android.view.accessibility.AccessibilityNodeInfo$AccessibilityAction r4 = (android.view.accessibility.AccessibilityNodeInfo.AccessibilityAction) r4
            int r4 = r4.getId()
            if (r4 != r7) goto L2d
            goto L30
        L2d:
            int r3 = r3 + 1
            goto L16
        L30:
            android.view.View$AccessibilityDelegate r0 = r0.f3155a
            boolean r0 = r0.performAccessibilityAction(r6, r7, r8)
            if (r0 != 0) goto L94
            r1 = 2131034112(0x7f050000, float:1.7678732E38)
            if (r7 != r1) goto L94
            if (r8 == 0) goto L94
            java.lang.String r7 = "ACCESSIBILITY_CLICKABLE_SPAN_ID"
            r0 = -1
            int r7 = r8.getInt(r7, r0)
            r8 = 2131034179(0x7f050043, float:1.7678868E38)
            java.lang.Object r8 = r6.getTag(r8)
            android.util.SparseArray r8 = (android.util.SparseArray) r8
            if (r8 == 0) goto L93
            java.lang.Object r7 = r8.get(r7)
            java.lang.ref.WeakReference r7 = (java.lang.ref.WeakReference) r7
            if (r7 == 0) goto L93
            java.lang.Object r7 = r7.get()
            android.text.style.ClickableSpan r7 = (android.text.style.ClickableSpan) r7
            if (r7 == 0) goto L93
            android.view.accessibility.AccessibilityNodeInfo r8 = r6.createAccessibilityNodeInfo()
            java.lang.CharSequence r8 = r8.getText()
            boolean r0 = r8 instanceof android.text.Spanned
            if (r0 == 0) goto L7c
            r0 = r8
            android.text.Spanned r0 = (android.text.Spanned) r0
            int r8 = r8.length()
            java.lang.Class<android.text.style.ClickableSpan> r1 = android.text.style.ClickableSpan.class
            java.lang.Object[] r8 = r0.getSpans(r2, r8, r1)
            android.text.style.ClickableSpan[] r8 = (android.text.style.ClickableSpan[]) r8
            goto L7d
        L7c:
            r8 = 0
        L7d:
            r0 = r2
        L7e:
            if (r8 == 0) goto L93
            int r1 = r8.length
            if (r0 >= r1) goto L93
            r1 = r8[r0]
            boolean r1 = r7.equals(r1)
            if (r1 == 0) goto L90
            r7.onClick(r6)
            r2 = 1
            goto L93
        L90:
            int r0 = r0 + 1
            goto L7e
        L93:
            r0 = r2
        L94:
            return r0
    }

    @Override // android.view.View.AccessibilityDelegate
    public final void sendAccessibilityEvent(android.view.View r2, int r3) {
            r1 = this;
            Y0.b r0 = r1.f3153a
            android.view.View$AccessibilityDelegate r0 = r0.f3155a
            r0.sendAccessibilityEvent(r2, r3)
            return
    }

    @Override // android.view.View.AccessibilityDelegate
    public final void sendAccessibilityEventUnchecked(android.view.View r2, android.view.accessibility.AccessibilityEvent r3) {
            r1 = this;
            Y0.b r0 = r1.f3153a
            android.view.View$AccessibilityDelegate r0 = r0.f3155a
            r0.sendAccessibilityEventUnchecked(r2, r3)
            return
    }
}
