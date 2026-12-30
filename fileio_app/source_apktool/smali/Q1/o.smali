.class public final LQ1/o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lv1/i;


# instance fields
.field public final d:Ljava/lang/Throwable;

.field public final synthetic e:Lv1/i;


# direct methods
.method public constructor <init>(Ljava/lang/Throwable;Lv1/i;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LQ1/o;->d:Ljava/lang/Throwable;

    .line 5
    .line 6
    iput-object p2, p0, LQ1/o;->e:Lv1/i;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final d(Lv1/h;)Lv1/i;
    .locals 1

    .line 1
    iget-object v0, p0, LQ1/o;->e:Lv1/i;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lv1/i;->d(Lv1/h;)Lv1/i;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public final g(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LQ1/o;->e:Lv1/i;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2}, Lv1/i;->g(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public final j(Lv1/h;)Lv1/g;
    .locals 1

    .line 1
    iget-object v0, p0, LQ1/o;->e:Lv1/i;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lv1/i;->j(Lv1/h;)Lv1/g;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public final o(Lv1/i;)Lv1/i;
    .locals 1

    .line 1
    iget-object v0, p0, LQ1/o;->e:Lv1/i;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lv1/i;->o(Lv1/i;)Lv1/i;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
