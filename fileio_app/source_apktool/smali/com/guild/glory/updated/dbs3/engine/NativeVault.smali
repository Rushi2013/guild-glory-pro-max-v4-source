.class public final Lcom/guild/glory/updated/dbs3/engine/NativeVault;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final $stable:I

.field public static final INSTANCE:Lcom/guild/glory/updated/dbs3/engine/NativeVault;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/guild/glory/updated/dbs3/engine/NativeVault;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/guild/glory/updated/dbs3/engine/NativeVault;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/guild/glory/updated/dbs3/engine/NativeVault;->INSTANCE:Lcom/guild/glory/updated/dbs3/engine/NativeVault;

    .line 7
    .line 8
    const-string v0, "dbsvault"

    .line 9
    .line 10
    invoke-static {v0}, Ljava/lang/System;->loadLibrary(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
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

.method public static final native decrypt([BLjava/lang/String;)[B
.end method
