.class public final enum Lcom/softworks/ytlite/WatchProfile$Action;
.super Ljava/lang/Enum;
.source "WatchProfile.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/softworks/ytlite/WatchProfile;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "Action"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/softworks/ytlite/WatchProfile$Action;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0008\u0005\u0008\u0086\u0081\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\u0008\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\u0008\u0003j\u0002\u0008\u0004j\u0002\u0008\u0005\u00a8\u0006\u0006"
    }
    d2 = {
        "Lcom/softworks/ytlite/WatchProfile$Action;",
        "",
        "(Ljava/lang/String;I)V",
        "SKIP",
        "BACK",
        "PAUSE",
        "app_debug"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field private static final synthetic $ENTRIES:Lkotlin/enums/EnumEntries;

.field private static final synthetic $VALUES:[Lcom/softworks/ytlite/WatchProfile$Action;

.field public static final enum BACK:Lcom/softworks/ytlite/WatchProfile$Action;

.field public static final enum PAUSE:Lcom/softworks/ytlite/WatchProfile$Action;

.field public static final enum SKIP:Lcom/softworks/ytlite/WatchProfile$Action;


# direct methods
.method private static final synthetic $values()[Lcom/softworks/ytlite/WatchProfile$Action;
    .locals 3

    sget-object v0, Lcom/softworks/ytlite/WatchProfile$Action;->SKIP:Lcom/softworks/ytlite/WatchProfile$Action;

    sget-object v1, Lcom/softworks/ytlite/WatchProfile$Action;->BACK:Lcom/softworks/ytlite/WatchProfile$Action;

    sget-object v2, Lcom/softworks/ytlite/WatchProfile$Action;->PAUSE:Lcom/softworks/ytlite/WatchProfile$Action;

    filled-new-array {v0, v1, v2}, [Lcom/softworks/ytlite/WatchProfile$Action;

    move-result-object v0

    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 5

    .line 14
    new-instance v0, Lcom/softworks/ytlite/WatchProfile$Action;

    const/4 v1, 0x4

    new-array v2, v1, [B

    fill-array-data v2, :array_0

    const/16 v3, 0x8

    new-array v4, v3, [B

    fill-array-data v4, :array_1

    invoke-static {v2, v4}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v2

    const/4 v4, 0x0

    invoke-direct {v0, v2, v4}, Lcom/softworks/ytlite/WatchProfile$Action;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/softworks/ytlite/WatchProfile$Action;->SKIP:Lcom/softworks/ytlite/WatchProfile$Action;

    new-instance v0, Lcom/softworks/ytlite/WatchProfile$Action;

    new-array v1, v1, [B

    fill-array-data v1, :array_2

    new-array v2, v3, [B

    fill-array-data v2, :array_3

    invoke-static {v1, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x1

    invoke-direct {v0, v1, v2}, Lcom/softworks/ytlite/WatchProfile$Action;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/softworks/ytlite/WatchProfile$Action;->BACK:Lcom/softworks/ytlite/WatchProfile$Action;

    new-instance v0, Lcom/softworks/ytlite/WatchProfile$Action;

    const/4 v1, 0x5

    new-array v1, v1, [B

    fill-array-data v1, :array_4

    new-array v2, v3, [B

    fill-array-data v2, :array_5

    invoke-static {v1, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x2

    invoke-direct {v0, v1, v2}, Lcom/softworks/ytlite/WatchProfile$Action;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/softworks/ytlite/WatchProfile$Action;->PAUSE:Lcom/softworks/ytlite/WatchProfile$Action;

    invoke-static {}, Lcom/softworks/ytlite/WatchProfile$Action;->$values()[Lcom/softworks/ytlite/WatchProfile$Action;

    move-result-object v0

    sput-object v0, Lcom/softworks/ytlite/WatchProfile$Action;->$VALUES:[Lcom/softworks/ytlite/WatchProfile$Action;

    sget-object v0, Lcom/softworks/ytlite/WatchProfile$Action;->$VALUES:[Lcom/softworks/ytlite/WatchProfile$Action;

    check-cast v0, [Ljava/lang/Enum;

    invoke-static {v0}, Lkotlin/enums/EnumEntriesKt;->enumEntries([Ljava/lang/Enum;)Lkotlin/enums/EnumEntries;

    move-result-object v0

    sput-object v0, Lcom/softworks/ytlite/WatchProfile$Action;->$ENTRIES:Lkotlin/enums/EnumEntries;

    return-void

    nop

    :array_0
    .array-data 1
        -0x2bt
        -0x26t
        0x77t
        0xet
    .end array-data

    :array_1
    .array-data 1
        -0x7at
        -0x6ft
        0x3et
        0x5et
        -0x14t
        -0x1et
        -0x38t
        -0x67t
    .end array-data

    :array_2
    .array-data 1
        -0x4t
        0x27t
        -0x38t
        -0x15t
    .end array-data

    :array_3
    .array-data 1
        -0x42t
        0x66t
        -0x75t
        -0x60t
        0x4at
        0x6ct
        -0x69t
        -0x4ft
    .end array-data

    :array_4
    .array-data 1
        0x2at
        -0x56t
        0x3at
        0x3ct
        0x10t
    .end array-data

    nop

    :array_5
    .array-data 1
        0x7at
        -0x15t
        0x6ft
        0x6ft
        0x55t
        0x24t
        -0x33t
        0x4at
    .end array-data
.end method

.method private constructor <init>(Ljava/lang/String;I)V
    .locals 0
    .param p1, "$enum$name"    # Ljava/lang/String;
    .param p2, "$enum$ordinal"    # I
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 14
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    return-void
.end method

.method public static getEntries()Lkotlin/enums/EnumEntries;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/enums/EnumEntries<",
            "Lcom/softworks/ytlite/WatchProfile$Action;",
            ">;"
        }
    .end annotation

    sget-object v0, Lcom/softworks/ytlite/WatchProfile$Action;->$ENTRIES:Lkotlin/enums/EnumEntries;

    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/softworks/ytlite/WatchProfile$Action;
    .locals 1

    const-class v0, Lcom/softworks/ytlite/WatchProfile$Action;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object v0

    check-cast v0, Lcom/softworks/ytlite/WatchProfile$Action;

    return-object v0
.end method

.method public static values()[Lcom/softworks/ytlite/WatchProfile$Action;
    .locals 1

    sget-object v0, Lcom/softworks/ytlite/WatchProfile$Action;->$VALUES:[Lcom/softworks/ytlite/WatchProfile$Action;

    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lcom/softworks/ytlite/WatchProfile$Action;

    return-object v0
.end method
