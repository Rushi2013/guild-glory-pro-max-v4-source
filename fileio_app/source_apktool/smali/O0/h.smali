.class public final LO0/h;
.super LD1/j;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic e:LO0/B;

.field public final synthetic f:Lkotlin/jvm/functions/Function0;

.field public final synthetic g:LO0/F;

.field public final synthetic h:Ljava/lang/String;

.field public final synthetic i:LL0/k;


# direct methods
.method public constructor <init>(LO0/B;Lkotlin/jvm/functions/Function0;LO0/F;Ljava/lang/String;LL0/k;)V
    .locals 0

    .line 1
    iput-object p1, p0, LO0/h;->e:LO0/B;

    .line 2
    .line 3
    iput-object p2, p0, LO0/h;->f:Lkotlin/jvm/functions/Function0;

    .line 4
    .line 5
    iput-object p3, p0, LO0/h;->g:LO0/F;

    .line 6
    .line 7
    iput-object p4, p0, LO0/h;->h:Ljava/lang/String;

    .line 8
    .line 9
    iput-object p5, p0, LO0/h;->i:LL0/k;

    .line 10
    .line 11
    const/4 p1, 0x0

    .line 12
    invoke-direct {p0, p1}, LD1/j;-><init>(I)V

    .line 13
    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 5

    .line 1
    iget-object v0, p0, LO0/h;->f:Lkotlin/jvm/functions/Function0;

    .line 2
    .line 3
    iget-object v1, p0, LO0/h;->g:LO0/F;

    .line 4
    .line 5
    iget-object v2, p0, LO0/h;->e:LO0/B;

    .line 6
    .line 7
    iget-object v3, p0, LO0/h;->h:Ljava/lang/String;

    .line 8
    .line 9
    iget-object v4, p0, LO0/h;->i:LL0/k;

    .line 10
    .line 11
    invoke-virtual {v2, v0, v1, v3, v4}, LO0/B;->i(Lkotlin/jvm/functions/Function0;LO0/F;Ljava/lang/String;LL0/k;)V

    .line 12
    .line 13
    .line 14
    sget-object v0, Lr1/m;->a:Lr1/m;

    .line 15
    .line 16
    return-object v0
.end method
