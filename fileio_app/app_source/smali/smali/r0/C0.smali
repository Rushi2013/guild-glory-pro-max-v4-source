.class public final Lr0/C0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LS/r;


# instance fields
.field public final d:LG/f0;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/high16 v0, 0x3f800000    # 1.0f

    .line 5
    .line 6
    invoke-static {v0}, LG/d;->H(F)LG/f0;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iput-object v0, p0, Lr0/C0;->d:LG/f0;

    .line 11
    .line 12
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

.method public final q()F
    .locals 1

    .line 1
    iget-object v0, p0, Lr0/C0;->d:LG/f0;

    .line 2
    .line 3
    invoke-virtual {v0}, LG/f0;->g()F

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method
