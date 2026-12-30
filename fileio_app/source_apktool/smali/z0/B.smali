.class public final Lz0/B;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LA/s;

.field public static final b:LA/s;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LA/s;

    .line 2
    .line 3
    const/16 v1, 0xa

    .line 4
    .line 5
    invoke-direct {v0, v1}, LA/s;-><init>(I)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Lz0/B;->a:LA/s;

    .line 9
    .line 10
    new-instance v0, LA/s;

    .line 11
    .line 12
    const/16 v1, 0xb

    .line 13
    .line 14
    invoke-direct {v0, v1}, LA/s;-><init>(I)V

    .line 15
    .line 16
    .line 17
    sput-object v0, Lz0/B;->b:LA/s;

    .line 18
    .line 19
    return-void
.end method
