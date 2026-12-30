package androidx.lifecycle;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class G {

    /* renamed from: f  reason: collision with root package name */
    public static final java.lang.Class[] f3618f = null;

    /* renamed from: a  reason: collision with root package name */
    public final java.util.LinkedHashMap f3619a;

    /* renamed from: b  reason: collision with root package name */
    public final java.util.LinkedHashMap f3620b;

    /* renamed from: c  reason: collision with root package name */
    public final java.util.LinkedHashMap f3621c;

    /* renamed from: d  reason: collision with root package name */
    public final java.util.LinkedHashMap f3622d;

    /* renamed from: e  reason: collision with root package name */
    public final k1.InterfaceC0410d f3623e;

    static {
            java.lang.Class r0 = java.lang.Boolean.TYPE
            java.lang.Class r2 = java.lang.Double.TYPE
            java.lang.Class r4 = java.lang.Integer.TYPE
            java.lang.Class r6 = java.lang.Long.TYPE
            java.lang.Class r12 = java.lang.Byte.TYPE
            java.lang.Class r14 = java.lang.Character.TYPE
            java.lang.Class r19 = java.lang.Float.TYPE
            java.lang.Class r24 = java.lang.Short.TYPE
            java.lang.Class<android.util.Size> r27 = android.util.Size.class
            java.lang.Class<android.util.SizeF> r28 = android.util.SizeF.class
            java.lang.Class<boolean[]> r1 = boolean[].class
            java.lang.Class<double[]> r3 = double[].class
            java.lang.Class<int[]> r5 = int[].class
            java.lang.Class<long[]> r7 = long[].class
            java.lang.Class<java.lang.String> r8 = java.lang.String.class
            java.lang.Class<java.lang.String[]> r9 = java.lang.String[].class
            java.lang.Class<android.os.Binder> r10 = android.os.Binder.class
            java.lang.Class<android.os.Bundle> r11 = android.os.Bundle.class
            java.lang.Class<byte[]> r13 = byte[].class
            java.lang.Class<char[]> r15 = char[].class
            java.lang.Class<java.lang.CharSequence> r16 = java.lang.CharSequence.class
            java.lang.Class<java.lang.CharSequence[]> r17 = java.lang.CharSequence[].class
            java.lang.Class<java.util.ArrayList> r18 = java.util.ArrayList.class
            java.lang.Class<float[]> r20 = float[].class
            java.lang.Class<android.os.Parcelable> r21 = android.os.Parcelable.class
            java.lang.Class<android.os.Parcelable[]> r22 = android.os.Parcelable[].class
            java.lang.Class<java.io.Serializable> r23 = java.io.Serializable.class
            java.lang.Class<short[]> r25 = short[].class
            java.lang.Class<android.util.SparseArray> r26 = android.util.SparseArray.class
            java.lang.Class[] r0 = new java.lang.Class[]{r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28}
            androidx.lifecycle.G.f3618f = r0
            return
    }

    public G() {
            r2 = this;
            r2.<init>()
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            r2.f3619a = r0
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            r2.f3620b = r0
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            r2.f3621c = r0
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            r2.f3622d = r0
            androidx.lifecycle.F r0 = new androidx.lifecycle.F
            r1 = 0
            r0.<init>(r1, r2)
            r2.f3623e = r0
            return
    }

    public G(java.util.HashMap r4) {
            r3 = this;
            r3.<init>()
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            r3.f3619a = r0
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>()
            r3.f3620b = r1
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>()
            r3.f3621c = r1
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>()
            r3.f3622d = r1
            androidx.lifecycle.F r1 = new androidx.lifecycle.F
            r2 = 0
            r1.<init>(r2, r3)
            r3.f3623e = r1
            r0.putAll(r4)
            return
    }

    public static android.os.Bundle a(androidx.lifecycle.G r10) {
            java.lang.String r0 = "this$0"
            D1.i.e(r10, r0)
            java.util.LinkedHashMap r0 = r10.f3620b
            java.lang.String r1 = "<this>"
            D1.i.e(r0, r1)
            int r1 = r0.size()
            if (r1 == 0) goto L3b
            r2 = 1
            if (r1 == r2) goto L1b
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>(r0)
            goto L3d
        L1b:
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r0 = r0.iterator()
            java.lang.Object r0 = r0.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r1 = r0.getKey()
            java.lang.Object r0 = r0.getValue()
            java.util.Map r1 = java.util.Collections.singletonMap(r1, r0)
            java.lang.String r0 = "with(...)"
            D1.i.d(r1, r0)
            goto L3d
        L3b:
            s1.u r1 = s1.u.f7170d
        L3d:
            java.util.Set r0 = r1.entrySet()
            java.util.Iterator r0 = r0.iterator()
        L45:
            boolean r1 = r0.hasNext()
            java.util.LinkedHashMap r2 = r10.f3619a
            r3 = 0
            r4 = 0
            if (r1 == 0) goto Lbb
            java.lang.Object r1 = r0.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r5 = r1.getKey()
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object r1 = r1.getValue()
            k1.d r1 = (k1.InterfaceC0410d) r1
            android.os.Bundle r1 = r1.a()
            java.lang.String r6 = "key"
            D1.i.e(r5, r6)
            if (r1 != 0) goto L6d
            goto L7e
        L6d:
            java.lang.Class[] r6 = androidx.lifecycle.G.f3618f
        L6f:
            r7 = 29
            if (r4 >= r7) goto L9e
            r7 = r6[r4]
            D1.i.b(r7)
            boolean r7 = r7.isInstance(r1)
            if (r7 == 0) goto L9b
        L7e:
            java.util.LinkedHashMap r4 = r10.f3621c
            r4.get(r5)
            r2.put(r5, r1)
            java.util.LinkedHashMap r2 = r10.f3622d
            java.lang.Object r2 = r2.get(r5)
            P1.r r2 = (P1.r) r2
            if (r2 != 0) goto L91
            goto L45
        L91:
            P1.G r2 = (P1.G) r2
            if (r1 != 0) goto L97
            R1.u r1 = Q1.c.f2721b
        L97:
            r2.g(r3, r1)
            goto L45
        L9b:
            int r4 = r4 + 1
            goto L6f
        L9e:
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "Can't put value with type "
            r0.<init>(r2)
            java.lang.Class r1 = r1.getClass()
            r0.append(r1)
            java.lang.String r1 = " into saved state"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r10.<init>(r0)
            throw r10
        Lbb:
            java.util.Set r10 = r2.keySet()
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = r10.size()
            r0.<init>(r1)
            java.util.ArrayList r1 = new java.util.ArrayList
            int r5 = r0.size()
            r1.<init>(r5)
            java.util.Iterator r10 = r10.iterator()
        Ld5:
            boolean r5 = r10.hasNext()
            if (r5 == 0) goto Lec
            java.lang.Object r5 = r10.next()
            java.lang.String r5 = (java.lang.String) r5
            r0.add(r5)
            java.lang.Object r5 = r2.get(r5)
            r1.add(r5)
            goto Ld5
        Lec:
            r1.g r10 = new r1.g
            java.lang.String r2 = "keys"
            r10.<init>(r2, r0)
            r1.g r0 = new r1.g
            java.lang.String r2 = "values"
            r0.<init>(r2, r1)
            r1.g[] r10 = new r1.C0865g[]{r10, r0}
            android.os.Bundle r0 = new android.os.Bundle
            r1 = 2
            r0.<init>(r1)
        L104:
            if (r4 >= r1) goto L2c3
            r2 = r10[r4]
            java.lang.Object r5 = r2.f7011d
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object r2 = r2.f7012e
            if (r2 != 0) goto L115
            r0.putString(r5, r3)
            goto L29a
        L115:
            boolean r6 = r2 instanceof java.lang.Boolean
            if (r6 == 0) goto L124
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            r0.putBoolean(r5, r2)
            goto L29a
        L124:
            boolean r6 = r2 instanceof java.lang.Byte
            if (r6 == 0) goto L133
            java.lang.Number r2 = (java.lang.Number) r2
            byte r2 = r2.byteValue()
            r0.putByte(r5, r2)
            goto L29a
        L133:
            boolean r6 = r2 instanceof java.lang.Character
            if (r6 == 0) goto L142
            java.lang.Character r2 = (java.lang.Character) r2
            char r2 = r2.charValue()
            r0.putChar(r5, r2)
            goto L29a
        L142:
            boolean r6 = r2 instanceof java.lang.Double
            if (r6 == 0) goto L151
            java.lang.Number r2 = (java.lang.Number) r2
            double r6 = r2.doubleValue()
            r0.putDouble(r5, r6)
            goto L29a
        L151:
            boolean r6 = r2 instanceof java.lang.Float
            if (r6 == 0) goto L160
            java.lang.Number r2 = (java.lang.Number) r2
            float r2 = r2.floatValue()
            r0.putFloat(r5, r2)
            goto L29a
        L160:
            boolean r6 = r2 instanceof java.lang.Integer
            if (r6 == 0) goto L16f
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            r0.putInt(r5, r2)
            goto L29a
        L16f:
            boolean r6 = r2 instanceof java.lang.Long
            if (r6 == 0) goto L17e
            java.lang.Number r2 = (java.lang.Number) r2
            long r6 = r2.longValue()
            r0.putLong(r5, r6)
            goto L29a
        L17e:
            boolean r6 = r2 instanceof java.lang.Short
            if (r6 == 0) goto L18d
            java.lang.Number r2 = (java.lang.Number) r2
            short r2 = r2.shortValue()
            r0.putShort(r5, r2)
            goto L29a
        L18d:
            boolean r6 = r2 instanceof android.os.Bundle
            if (r6 == 0) goto L198
            android.os.Bundle r2 = (android.os.Bundle) r2
            r0.putBundle(r5, r2)
            goto L29a
        L198:
            boolean r6 = r2 instanceof java.lang.CharSequence
            if (r6 == 0) goto L1a3
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            r0.putCharSequence(r5, r2)
            goto L29a
        L1a3:
            boolean r6 = r2 instanceof android.os.Parcelable
            if (r6 == 0) goto L1ae
            android.os.Parcelable r2 = (android.os.Parcelable) r2
            r0.putParcelable(r5, r2)
            goto L29a
        L1ae:
            boolean r6 = r2 instanceof boolean[]
            if (r6 == 0) goto L1b9
            boolean[] r2 = (boolean[]) r2
            r0.putBooleanArray(r5, r2)
            goto L29a
        L1b9:
            boolean r6 = r2 instanceof byte[]
            if (r6 == 0) goto L1c4
            byte[] r2 = (byte[]) r2
            r0.putByteArray(r5, r2)
            goto L29a
        L1c4:
            boolean r6 = r2 instanceof char[]
            if (r6 == 0) goto L1cf
            char[] r2 = (char[]) r2
            r0.putCharArray(r5, r2)
            goto L29a
        L1cf:
            boolean r6 = r2 instanceof double[]
            if (r6 == 0) goto L1da
            double[] r2 = (double[]) r2
            r0.putDoubleArray(r5, r2)
            goto L29a
        L1da:
            boolean r6 = r2 instanceof float[]
            if (r6 == 0) goto L1e5
            float[] r2 = (float[]) r2
            r0.putFloatArray(r5, r2)
            goto L29a
        L1e5:
            boolean r6 = r2 instanceof int[]
            if (r6 == 0) goto L1f0
            int[] r2 = (int[]) r2
            r0.putIntArray(r5, r2)
            goto L29a
        L1f0:
            boolean r6 = r2 instanceof long[]
            if (r6 == 0) goto L1fb
            long[] r2 = (long[]) r2
            r0.putLongArray(r5, r2)
            goto L29a
        L1fb:
            boolean r6 = r2 instanceof short[]
            if (r6 == 0) goto L206
            short[] r2 = (short[]) r2
            r0.putShortArray(r5, r2)
            goto L29a
        L206:
            boolean r6 = r2 instanceof java.lang.Object[]
            r7 = 34
            java.lang.String r8 = " for key \""
            if (r6 == 0) goto L273
            java.lang.Class r6 = r2.getClass()
            java.lang.Class r6 = r6.getComponentType()
            D1.i.b(r6)
            java.lang.Class<android.os.Parcelable> r9 = android.os.Parcelable.class
            boolean r9 = r9.isAssignableFrom(r6)
            if (r9 == 0) goto L228
            android.os.Parcelable[] r2 = (android.os.Parcelable[]) r2
            r0.putParcelableArray(r5, r2)
            goto L29a
        L228:
            java.lang.Class<java.lang.String> r9 = java.lang.String.class
            boolean r9 = r9.isAssignableFrom(r6)
            if (r9 == 0) goto L236
            java.lang.String[] r2 = (java.lang.String[]) r2
            r0.putStringArray(r5, r2)
            goto L29a
        L236:
            java.lang.Class<java.lang.CharSequence> r9 = java.lang.CharSequence.class
            boolean r9 = r9.isAssignableFrom(r6)
            if (r9 == 0) goto L244
            java.lang.CharSequence[] r2 = (java.lang.CharSequence[]) r2
            r0.putCharSequenceArray(r5, r2)
            goto L29a
        L244:
            java.lang.Class<java.io.Serializable> r9 = java.io.Serializable.class
            boolean r9 = r9.isAssignableFrom(r6)
            if (r9 == 0) goto L252
            java.io.Serializable r2 = (java.io.Serializable) r2
            r0.putSerializable(r5, r2)
            goto L29a
        L252:
            java.lang.String r10 = r6.getCanonicalName()
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Illegal value array type "
            r1.<init>(r2)
            r1.append(r10)
            r1.append(r8)
            r1.append(r5)
            r1.append(r7)
            java.lang.String r10 = r1.toString()
            r0.<init>(r10)
            throw r0
        L273:
            boolean r6 = r2 instanceof java.io.Serializable
            if (r6 == 0) goto L27d
            java.io.Serializable r2 = (java.io.Serializable) r2
            r0.putSerializable(r5, r2)
            goto L29a
        L27d:
            boolean r6 = r2 instanceof android.os.IBinder
            if (r6 == 0) goto L287
            android.os.IBinder r2 = (android.os.IBinder) r2
            r0.putBinder(r5, r2)
            goto L29a
        L287:
            boolean r6 = r2 instanceof android.util.Size
            if (r6 == 0) goto L291
            android.util.Size r2 = (android.util.Size) r2
            r0.putSize(r5, r2)
            goto L29a
        L291:
            boolean r6 = r2 instanceof android.util.SizeF
            if (r6 == 0) goto L29e
            android.util.SizeF r2 = (android.util.SizeF) r2
            r0.putSizeF(r5, r2)
        L29a:
            int r4 = r4 + 1
            goto L104
        L29e:
            java.lang.Class r10 = r2.getClass()
            java.lang.String r10 = r10.getCanonicalName()
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Illegal value type "
            r1.<init>(r2)
            r1.append(r10)
            r1.append(r8)
            r1.append(r5)
            r1.append(r7)
            java.lang.String r10 = r1.toString()
            r0.<init>(r10)
            throw r0
        L2c3:
            return r0
    }
}
