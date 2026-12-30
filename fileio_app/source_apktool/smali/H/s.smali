.class public final LH/s;
.super LH/C;
.source "SourceFile"


# static fields
.field public static final c:LH/s;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, LH/s;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x3

    .line 5
    invoke-direct {v0, v1, v1, v2}, LH/C;-><init>(III)V

    .line 6
    .line 7
    .line 8
    sput-object v0, LH/s;->c:LH/s;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final a(LA/p;LF0/n;LG/H0;LG/t;)V
    .locals 0

    .line 1
    invoke-static {p3, p4}, LG/d;->N(LG/H0;LG/t;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method
