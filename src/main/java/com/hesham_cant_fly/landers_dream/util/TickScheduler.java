package com.hesham_cant_fly.landers_dream.util;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import com.hesham_cant_fly.landers_dream.LandersDream;

public abstract class TickScheduler
{
    private static class Task
	{
        int delay;
        final Runnable action;

        Task(final int delay, final Runnable action)
		{
            this.delay = delay;
            this.action = action;
        }
    }

    private static final List<Task> PENDING_TASKS = new ArrayList<>();

    public static void delay(final int ticks, final Runnable action)
	{
        PENDING_TASKS.add(new Task(ticks, action));
    }

    public static void tick()
	{
		final Iterator<Task> iterator = PENDING_TASKS.iterator();
		while (iterator.hasNext()) {
			final Task task = iterator.next();
			task.delay--; 

			if (task.delay <= 0) {
				LandersDream.LOGGER.info("HERE:");
				task.action.run();
				iterator.remove();
			}
		}
    }
}
