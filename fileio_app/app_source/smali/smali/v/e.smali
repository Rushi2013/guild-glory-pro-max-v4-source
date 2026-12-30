.class public abstract Lv/e;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Lv/d;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    invoke-static {}, Lv/e;->a()Lv/d;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sput-object v0, Lv/e;->a:Lv/d;

    .line 6
    .line 7
    return-void
.end method

.method public static final a()Lv/d;
    .locals 2

    .line 1
    new-instance v0, Lv/c;

    .line 2
    .line 3
    const/16 v1, 0x32

    .line 4
    .line 5
    int-to-float v1, v1

    .line 6
    invoke-direct {v0, v1}, Lv/c;-><init>(F)V

    .line 7
    .line 8
    .line 9
    new-instance v1, Lv/d;

    .line 10
    .line 11
    invoke-direct {v1, v0, v0, v0, v0}, Lv/d;-><init>(Lv/a;Lv/a;Lv/a;Lv/a;)V

    .line 12
    .line 13
    .line 14
    return-object v1
.end method

.method public static final b(F)Lv/d;
    .locals 1

    .line 1
    new-instance v0, Lv/b;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lv/b;-><init>(F)V

    .line 4
    .line 5
    .line 6
    new-instance p0, Lv/d;

    .line 7
    .line 8
    invoke-direct {p0, v0, v0, v0, v0}, Lv/d;-><init>(Lv/a;Lv/a;Lv/a;Lv/a;)V

    .line 9
    .line 10
    .line 11
    return-object p0
.end method

.method public static c(FF)Lv/d;
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    int-to-float v1, v0

    .line 3
    int-to-float v0, v0

    .line 4
    new-instance v2, Lv/d;

    .line 5
    .line 6
    new-instance v3, Lv/b;

    .line 7
    .line 8
    invoke-direct {v3, p0}, Lv/b;-><init>(F)V

    .line 9
    .line 10
    .line 11
    new-instance p0, Lv/b;

    .line 12
    .line 13
    invoke-direct {p0, p1}, Lv/b;-><init>(F)V

    .line 14
    .line 15
    .line 16
    new-instance p1, Lv/b;

    .line 17
    .line 18
    invoke-direct {p1, v1}, Lv/b;-><init>(F)V

    .line 19
    .line 20
    .line 21
    new-instance v1, Lv/b;

    .line 22
    .line 23
    invoke-direct {v1, v0}, Lv/b;-><init>(F)V

    .line 24
    .line 25
    .line 26
    invoke-direct {v2, v3, p0, p1, v1}, Lv/d;-><init>(Lv/a;Lv/a;Lv/a;Lv/a;)V

    .line 27
    .line 28
    .line 29
    return-object v2
.end method
