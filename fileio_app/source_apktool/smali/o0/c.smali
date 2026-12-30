.class public abstract Lo0/c;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Lo0/l;

.field public static final b:Lo0/l;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lo0/l;

    .line 2
    .line 3
    sget-object v1, Lo0/a;->l:Lo0/a;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lo0/l;-><init>(Lkotlin/jvm/functions/Function2;)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Lo0/c;->a:Lo0/l;

    .line 9
    .line 10
    new-instance v0, Lo0/l;

    .line 11
    .line 12
    sget-object v1, Lo0/b;->l:Lo0/b;

    .line 13
    .line 14
    invoke-direct {v0, v1}, Lo0/l;-><init>(Lkotlin/jvm/functions/Function2;)V

    .line 15
    .line 16
    .line 17
    sput-object v0, Lo0/c;->b:Lo0/l;

    .line 18
    .line 19
    return-void
.end method
