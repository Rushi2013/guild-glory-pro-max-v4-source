.class public final Lq1/a;
.super Lx1/i;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic h:Lq1/f;

.field public final synthetic i:Ljava/io/File;


# direct methods
.method public constructor <init>(Lq1/f;Ljava/io/File;Lv1/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lq1/a;->h:Lq1/f;

    .line 2
    .line 3
    iput-object p2, p0, Lq1/a;->i:Ljava/io/File;

    .line 4
    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1, p3}, Lx1/i;-><init>(ILv1/d;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/Object;Lv1/d;)Lv1/d;
    .locals 2

    .line 1
    new-instance p1, Lq1/a;

    .line 2
    .line 3
    iget-object v0, p0, Lq1/a;->h:Lq1/f;

    .line 4
    .line 5
    iget-object v1, p0, Lq1/a;->i:Ljava/io/File;

    .line 6
    .line 7
    invoke-direct {p1, v0, v1, p2}, Lq1/a;-><init>(Lq1/f;Ljava/io/File;Lv1/d;)V

    .line 8
    .line 9
    .line 10
    return-object p1
.end method

.method public final d(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-static {p1}, LY/d;->o0(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lq1/a;->h:Lq1/f;

    .line 5
    .line 6
    iget-object p1, p1, Lq1/f;->d:Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;

    .line 7
    .line 8
    iget-object v0, p0, Lq1/a;->i:Ljava/io/File;

    .line 9
    .line 10
    invoke-virtual {p1, v0}, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->exportAccounts(Ljava/io/File;)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LM1/w;

    .line 2
    .line 3
    check-cast p2, Lv1/d;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lq1/a;->b(Ljava/lang/Object;Lv1/d;)Lv1/d;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, Lq1/a;

    .line 10
    .line 11
    sget-object p2, Lr1/m;->a:Lr1/m;

    .line 12
    .line 13
    invoke-virtual {p1, p2}, Lq1/a;->d(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method
