.class public abstract Lx0/q;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Lx0/s;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lx0/s;

    .line 2
    .line 3
    sget-object v1, Lx0/o;->o:Lx0/o;

    .line 4
    .line 5
    const-string v2, "TestTagsAsResourceId"

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    invoke-direct {v0, v2, v3, v1}, Lx0/s;-><init>(Ljava/lang/String;ZLkotlin/jvm/functions/Function2;)V

    .line 9
    .line 10
    .line 11
    sput-object v0, Lx0/q;->a:Lx0/s;

    .line 12
    .line 13
    return-void
.end method
