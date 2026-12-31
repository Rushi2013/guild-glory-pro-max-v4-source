.class public final enum Lcom/nexvo/mods/Screen;
.super Ljava/lang/Enum;
.source "MainActivity.kt"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/nexvo/mods/Screen;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0008\t\u0008\u0086\u0081\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00000\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003j\u0002\u0008\u0004j\u0002\u0008\u0005j\u0002\u0008\u0006j\u0002\u0008\u0007j\u0002\u0008\u0008j\u0002\u0008\t\u00a8\u0006\n"
    }
    d2 = {
        "Lcom/nexvo/mods/Screen;",
        "",
        "<init>",
        "(Ljava/lang/String;I)V",
        "SPLASH",
        "VERIFY",
        "WELCOME",
        "PERMS",
        "MAIN",
        "EXPIRED",
        "app_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field private static final synthetic $ENTRIES:Lkotlin/enums/EnumEntries;

.field private static final synthetic $VALUES:[Lcom/nexvo/mods/Screen;

.field public static final enum EXPIRED:Lcom/nexvo/mods/Screen;

.field public static final enum MAIN:Lcom/nexvo/mods/Screen;

.field public static final enum PERMS:Lcom/nexvo/mods/Screen;

.field public static final enum SPLASH:Lcom/nexvo/mods/Screen;

.field public static final enum VERIFY:Lcom/nexvo/mods/Screen;

.field public static final enum WELCOME:Lcom/nexvo/mods/Screen;


# direct methods
.method private static final synthetic $values()[Lcom/nexvo/mods/Screen;
    .locals 6

    sget-object v0, Lcom/nexvo/mods/Screen;->SPLASH:Lcom/nexvo/mods/Screen;

    sget-object v1, Lcom/nexvo/mods/Screen;->VERIFY:Lcom/nexvo/mods/Screen;

    sget-object v2, Lcom/nexvo/mods/Screen;->WELCOME:Lcom/nexvo/mods/Screen;

    sget-object v3, Lcom/nexvo/mods/Screen;->PERMS:Lcom/nexvo/mods/Screen;

    sget-object v4, Lcom/nexvo/mods/Screen;->MAIN:Lcom/nexvo/mods/Screen;

    sget-object v5, Lcom/nexvo/mods/Screen;->EXPIRED:Lcom/nexvo/mods/Screen;

    filled-new-array/range {v0 .. v5}, [Lcom/nexvo/mods/Screen;

    move-result-object v0

    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 3

    .line 98
    new-instance v0, Lcom/nexvo/mods/Screen;

    const-string v1, "SPLASH"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Lcom/nexvo/mods/Screen;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/nexvo/mods/Screen;->SPLASH:Lcom/nexvo/mods/Screen;

    new-instance v0, Lcom/nexvo/mods/Screen;

    const-string v1, "VERIFY"

    const/4 v2, 0x1

    invoke-direct {v0, v1, v2}, Lcom/nexvo/mods/Screen;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/nexvo/mods/Screen;->VERIFY:Lcom/nexvo/mods/Screen;

    new-instance v0, Lcom/nexvo/mods/Screen;

    const-string v1, "WELCOME"

    const/4 v2, 0x2

    invoke-direct {v0, v1, v2}, Lcom/nexvo/mods/Screen;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/nexvo/mods/Screen;->WELCOME:Lcom/nexvo/mods/Screen;

    new-instance v0, Lcom/nexvo/mods/Screen;

    const-string v1, "PERMS"

    const/4 v2, 0x3

    invoke-direct {v0, v1, v2}, Lcom/nexvo/mods/Screen;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/nexvo/mods/Screen;->PERMS:Lcom/nexvo/mods/Screen;

    new-instance v0, Lcom/nexvo/mods/Screen;

    const-string v1, "MAIN"

    const/4 v2, 0x4

    invoke-direct {v0, v1, v2}, Lcom/nexvo/mods/Screen;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/nexvo/mods/Screen;->MAIN:Lcom/nexvo/mods/Screen;

    new-instance v0, Lcom/nexvo/mods/Screen;

    const-string v1, "EXPIRED"

    const/4 v2, 0x5

    invoke-direct {v0, v1, v2}, Lcom/nexvo/mods/Screen;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/nexvo/mods/Screen;->EXPIRED:Lcom/nexvo/mods/Screen;

    invoke-static {}, Lcom/nexvo/mods/Screen;->$values()[Lcom/nexvo/mods/Screen;

    move-result-object v0

    sput-object v0, Lcom/nexvo/mods/Screen;->$VALUES:[Lcom/nexvo/mods/Screen;

    check-cast v0, [Ljava/lang/Enum;

    invoke-static {v0}, Lkotlin/enums/EnumEntriesKt;->enumEntries([Ljava/lang/Enum;)Lkotlin/enums/EnumEntries;

    move-result-object v0

    sput-object v0, Lcom/nexvo/mods/Screen;->$ENTRIES:Lkotlin/enums/EnumEntries;

    return-void
.end method

.method private constructor <init>(Ljava/lang/String;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 98
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    return-void
.end method

.method public static getEntries()Lkotlin/enums/EnumEntries;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/enums/EnumEntries<",
            "Lcom/nexvo/mods/Screen;",
            ">;"
        }
    .end annotation

    sget-object v0, Lcom/nexvo/mods/Screen;->$ENTRIES:Lkotlin/enums/EnumEntries;

    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/nexvo/mods/Screen;
    .locals 1

    const-class v0, Lcom/nexvo/mods/Screen;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    .line 98
    check-cast p0, Lcom/nexvo/mods/Screen;

    return-object p0
.end method

.method public static values()[Lcom/nexvo/mods/Screen;
    .locals 1

    sget-object v0, Lcom/nexvo/mods/Screen;->$VALUES:[Lcom/nexvo/mods/Screen;

    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    .line 98
    check-cast v0, [Lcom/nexvo/mods/Screen;

    return-object v0
.end method
