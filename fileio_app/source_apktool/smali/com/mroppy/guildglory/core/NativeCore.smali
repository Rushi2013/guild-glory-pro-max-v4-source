.class public final Lcom/mroppy/guildglory/core/NativeCore;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-string v0, "glory_core"

    .line 2
    .line 3
    invoke-static {v0}, Ljava/lang/System;->loadLibrary(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final native activateLicense(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
.end method

.method public static final native checkAccountsStatus()Z
.end method

.method public static final native checkHonorScores()Z
.end method

.method public static final native checkSavedLicense()Ljava/lang/String;
.end method

.method public static final native clearConsole()V
.end method

.method public static final native clearTokenCache(Ljava/lang/String;)Z
.end method

.method public static final native deleteAccountsFiltered(Ljava/lang/String;I)I
.end method

.method public static final native getSnapshot()Ljava/lang/String;
.end method

.method public static final native init(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;
.end method

.method public static final native runAccountTool(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z
.end method

.method public static final native saveProxiesJson(Ljava/lang/String;)Z
.end method

.method public static final native setAccountsJson(Ljava/lang/String;)Z
.end method

.method public static final native startGuestGen(Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;ZZLjava/lang/String;Ljava/lang/String;Z)Z
.end method

.method public static final native startMatches(Ljava/lang/String;ILjava/lang/String;)Z
.end method

.method public static final native stopGuestGen()Z
.end method

.method public static final native stopMatches(IZ)Z
.end method

.method public static final native syncRemoteState(Z)Ljava/lang/String;
.end method

.method public static final native testProxies()Z
.end method

.method public static final native updateSettingsJson(Ljava/lang/String;)Z
.end method

.method public static final native verifyCredit(Ljava/lang/String;)Z
.end method
