package com.chaquo.python.internal;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public class Common {
    public static final java.lang.String ABI_COMMON = "common";
    public static final java.lang.String ASSET_APP = "app";
    public static final java.lang.String ASSET_BOOTSTRAP = "bootstrap";
    public static final java.lang.String ASSET_BOOTSTRAP_NATIVE = "bootstrap-native";
    public static final java.lang.String ASSET_BUILD_JSON = "build.json";
    public static final java.lang.String ASSET_CACERT = "cacert.pem";
    public static final java.lang.String ASSET_DIR = "chaquopy";
    public static final java.lang.String ASSET_REQUIREMENTS = "requirements";
    public static final java.lang.String ASSET_STDLIB = "stdlib";
    public static final java.lang.String COMPILE_SDK_VERSION = "37.0";
    public static final java.lang.String DEFAULT_PYTHON_VERSION = "3.10";
    public static final java.lang.String MIN_AGP_VERSION = "7.3.0";
    public static final int MIN_SDK_VERSION = 24;
    public static final java.util.Map<java.lang.String, java.lang.String> PYTHON_VERSIONS = null;
    public static java.util.List<java.lang.String> PYTHON_VERSIONS_SHORT;

    static {
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            com.chaquo.python.internal.Common.PYTHON_VERSIONS = r0
            java.lang.String r1 = "3.10.22"
            java.lang.String r2 = "0"
            r0.put(r1, r2)
            java.lang.String r1 = "3.11.17"
            r0.put(r1, r2)
            java.lang.String r1 = "3.12.15"
            r0.put(r1, r2)
            java.lang.String r1 = "3.13.16"
            r0.put(r1, r2)
            java.lang.String r1 = "3.14.8"
            r0.put(r1, r2)
            java.lang.String r1 = "3.15.0"
            r0.put(r1, r2)
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            com.chaquo.python.internal.Common.PYTHON_VERSIONS_SHORT = r1
            java.util.Set r0 = r0.keySet()
            java.util.Iterator r0 = r0.iterator()
        L36:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L53
            java.lang.Object r1 = r0.next()
            java.lang.String r1 = (java.lang.String) r1
            java.util.List<java.lang.String> r2 = com.chaquo.python.internal.Common.PYTHON_VERSIONS_SHORT
            r3 = 46
            int r3 = r1.lastIndexOf(r3)
            r4 = 0
            java.lang.String r1 = r1.substring(r4, r3)
            r2.add(r1)
            goto L36
        L53:
            return
    }

    public Common() {
            r0 = this;
            r0.<init>()
            return
    }

    public static java.lang.String assetZip(java.lang.String r1) {
            r0 = 0
            java.lang.String r1 = assetZip(r1, r0)
            return r1
    }

    public static java.lang.String assetZip(java.lang.String r2, java.lang.String r3) {
            java.lang.String r0 = ".imy"
            if (r3 != 0) goto L14
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r2)
            r3.append(r0)
            java.lang.String r2 = r3.toString()
            return r2
        L14:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r2)
            java.lang.String r2 = "-"
            r1.append(r2)
            r1.append(r3)
            r1.append(r0)
            java.lang.String r2 = r1.toString()
            return r2
    }

    public static java.lang.String osName() {
            java.lang.String r0 = "os.name"
            java.lang.String r0 = java.lang.System.getProperty(r0)
            java.lang.String r1 = "mac"
            java.lang.String r2 = "windows"
            java.lang.String r3 = "linux"
            java.lang.String[] r1 = new java.lang.String[]{r3, r1, r2}
            r2 = 0
        L11:
            r3 = 3
            if (r2 >= r3) goto L26
            r3 = r1[r2]
            java.util.Locale r4 = java.util.Locale.ENGLISH
            java.lang.String r4 = r0.toLowerCase(r4)
            boolean r4 = r4.startsWith(r3)
            if (r4 == 0) goto L23
            return r3
        L23:
            int r2 = r2 + 1
            goto L11
        L26:
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "unknown os.name: "
            r2.<init>(r3)
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r1.<init>(r0)
            throw r1
    }

    public static java.util.List<java.lang.String> supportedAbis(java.lang.String r5) {
            java.util.List<java.lang.String> r0 = com.chaquo.python.internal.Common.PYTHON_VERSIONS_SHORT
            boolean r0 = r0.contains(r5)
            if (r0 == 0) goto L3c
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.lang.String r1 = "arm64-v8a"
            r0.add(r1)
            java.lang.String r1 = "x86_64"
            r0.add(r1)
            java.lang.String r1 = "3.10"
            java.lang.String r2 = "3.11"
            java.lang.String r3 = "3.8"
            java.lang.String r4 = "3.9"
            java.lang.String[] r1 = new java.lang.String[]{r3, r4, r1, r2}
            java.util.List r1 = java.util.Arrays.asList(r1)
            boolean r5 = r1.contains(r5)
            if (r5 == 0) goto L37
            java.lang.String r5 = "armeabi-v7a"
            r0.add(r5)
            java.lang.String r5 = "x86"
            r0.add(r5)
        L37:
            r5 = 0
            r0.sort(r5)
            return r0
        L3c:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Unknown Python version: '"
            r1.<init>(r2)
            r1.append(r5)
            java.lang.String r5 = "'"
            r1.append(r5)
            java.lang.String r5 = r1.toString()
            r0.<init>(r5)
            throw r0
    }
}
