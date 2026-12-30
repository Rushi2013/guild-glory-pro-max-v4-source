.class public final LO0/l;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lo0/E;


# instance fields
.field public final synthetic a:LO0/B;

.field public final synthetic b:LL0/k;


# direct methods
.method public constructor <init>(LO0/B;LL0/k;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LO0/l;->a:LO0/B;

    .line 5
    .line 6
    iput-object p2, p0, LO0/l;->b:LL0/k;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final c(Lo0/G;Ljava/util/List;J)Lo0/F;
    .locals 0

    .line 1
    iget-object p2, p0, LO0/l;->a:LO0/B;

    .line 2
    .line 3
    iget-object p3, p0, LO0/l;->b:LL0/k;

    .line 4
    .line 5
    invoke-virtual {p2, p3}, LO0/B;->setParentLayoutDirection(LL0/k;)V

    .line 6
    .line 7
    .line 8
    sget-object p2, LO0/d;->h:LO0/d;

    .line 9
    .line 10
    sget-object p3, Ls1/u;->d:Ls1/u;

    .line 11
    .line 12
    const/4 p4, 0x0

    .line 13
    invoke-interface {p1, p4, p4, p3, p2}, Lo0/G;->s(IILjava/util/Map;Lkotlin/jvm/functions/Function1;)Lo0/F;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method
