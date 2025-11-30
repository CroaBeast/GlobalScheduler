package me.croabeast.scheduler;

import lombok.RequiredArgsConstructor;

import java.util.Objects;

@RequiredArgsConstructor
public abstract class GlobalRunnable implements Runnable {

    private final GlobalScheduler scheduler;
    private GlobalTask task;

    public synchronized boolean isCancelled() {
        return task != null && task.isCancelled();
    }

    public synchronized void cancel() {
        if (task != null) task.cancel();
    }

    private class AlreadyScheduledException extends RuntimeException {
        AlreadyScheduledException() {
            super("Task " + task.getTaskId() + " is already scheduled");
        }
    }

    private void checkTask() {
        if (task != null)
            throw new AlreadyScheduledException();
    }

    public synchronized GlobalTask runTask() {
        checkTask();
        return task = scheduler.runTask(this);
    }

    public synchronized GlobalTask runTaskAsynchronously() {
        checkTask();
        return task = scheduler.runTaskAsynchronously(this);
    }

    public synchronized GlobalTask runTaskLater(long delay) {
        checkTask();
        return task = scheduler.runTaskLater(this, delay);
    }

    public synchronized GlobalTask runTaskLaterAsynchronously(long delay) {
        checkTask();
        return task = scheduler.runTaskLaterAsynchronously(this, delay);
    }

    public synchronized GlobalTask runTaskTimer(long delay, long period) {
        checkTask();
        return task = scheduler.runTaskTimer(this, delay, period);
    }

    public synchronized GlobalTask runTaskTimerAsynchronously(long delay, long period) {
        checkTask();
        return task = scheduler.runTaskTimerAsynchronously(this, delay, period);
    }

    public synchronized int getTaskId() {
        return Objects.requireNonNull(task, "Task not scheduled yet").getTaskId();
    }
}
