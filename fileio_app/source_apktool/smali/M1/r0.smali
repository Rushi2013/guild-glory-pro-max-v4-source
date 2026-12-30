.class public final LM1/r0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lv1/g;
.implements Lv1/h;


# static fields
.field public static final d:LM1/r0;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LM1/r0;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LM1/r0;->d:LM1/r0;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final d(Lv1/h;)Lv1/i;
    .locals 0

    .line 1
    invoke-static {p0, p1}, LY/d;->f0(Lv1/g;Lv1/h;)Lv1/i;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final g(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-interface {p2, p1, p0}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final getKey()Lv1/h;
    .locals 0

    .line 1
    return-object p0
.end method

.method public final j(Lv1/h;)Lv1/g;
    .locals 0

    .line 1
    invoke-static {p0, p1}, LY/d;->R(Lv1/g;Lv1/h;)Lv1/g;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final o(Lv1/i;)Lv1/i;
    .locals 0

    .line 1
    invoke-static {p0, p1}, LY/d;->g0(Lv1/g;Lv1/i;)Lv1/i;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method
