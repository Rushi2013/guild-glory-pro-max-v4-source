.class public final Lx0/k;
.super LS/p;
.source "SourceFile"

# interfaces
.implements Lq0/m0;


# instance fields
.field public final synthetic q:LD1/j;


# direct methods
.method public constructor <init>(Lkotlin/jvm/functions/Function1;)V
    .locals 0

    .line 1
    check-cast p1, LD1/j;

    .line 2
    .line 3
    iput-object p1, p0, Lx0/k;->q:LD1/j;

    .line 4
    .line 5
    invoke-direct {p0}, LS/p;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final C(Lx0/i;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lx0/k;->q:LD1/j;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    return-void
.end method
