.class public abstract LG/i;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LO/o;

.field public static final b:LO/o;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    sget-object v0, LG/h;->f:LG/h;

    .line 2
    .line 3
    new-instance v1, LO/o;

    .line 4
    .line 5
    const v2, 0x38ea4dba

    .line 6
    .line 7
    .line 8
    const/4 v3, 0x0

    .line 9
    invoke-direct {v1, v2, v0, v3}, LO/o;-><init>(ILjava/lang/Object;Z)V

    .line 10
    .line 11
    .line 12
    sput-object v1, LG/i;->a:LO/o;

    .line 13
    .line 14
    sget-object v0, LG/h;->g:LG/h;

    .line 15
    .line 16
    new-instance v1, LO/o;

    .line 17
    .line 18
    const v2, 0x72535ae8

    .line 19
    .line 20
    .line 21
    invoke-direct {v1, v2, v0, v3}, LO/o;-><init>(ILjava/lang/Object;Z)V

    .line 22
    .line 23
    .line 24
    sput-object v1, LG/i;->b:LO/o;

    .line 25
    .line 26
    return-void
.end method
