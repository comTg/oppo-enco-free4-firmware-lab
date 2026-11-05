package M8;

import com.oplus.melody.common.helper.MelodyException;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.function.BiConsumer;

/* JADX INFO: compiled from: TimeoutCompletableFuture.java */
/* JADX INFO: loaded from: classes.dex */
public final class N<T> extends CompletableFuture<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ScheduledFuture<?> f2334a;

    public N(long j10, TimeUnit timeUnit) {
        this.f2334a = L.b.f2325a.schedule(new M(this, timeUnit, j10, 0), j10, timeUnit);
    }

    public static CompletableFuture b(MelodyException melodyException) {
        CompletableFuture completableFuture = new CompletableFuture();
        completableFuture.completeExceptionally(melodyException);
        return completableFuture;
    }

    @Override // java.util.concurrent.CompletableFuture, java.util.concurrent.Future
    public final boolean cancel(boolean z6) {
        this.f2334a.cancel(z6);
        return super.cancel(z6);
    }

    @Override // java.util.concurrent.CompletableFuture
    public final boolean complete(T t6) {
        this.f2334a.cancel(true);
        return super.complete(t6);
    }

    @Override // java.util.concurrent.CompletableFuture
    public final boolean completeExceptionally(Throwable th) {
        this.f2334a.cancel(true);
        return super.completeExceptionally(th);
    }

    public N(CompletableFuture<T> completableFuture, long j10, TimeUnit timeUnit) {
        this(j10, timeUnit);
        completableFuture.whenComplete((BiConsumer) new B9.C(this, 12));
    }

    public N(CompletableFuture<T> completableFuture) {
        this(completableFuture, 5L, TimeUnit.SECONDS);
    }
}
