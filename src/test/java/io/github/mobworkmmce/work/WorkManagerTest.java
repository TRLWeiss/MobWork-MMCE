package io.github.mobworkmmce.work;

import org.junit.Test;

import static org.junit.Assert.assertTrue;

public class WorkManagerTest {
    @Test
    public void workerLeaseOutlivesMmceMaximumIdleRecipeSearchDelay() {
        int mmceMaximumSearchDelay = 100;
        assertTrue(WorkManager.LEASE_TICKS > mmceMaximumSearchDelay);
    }

    @Test
    public void workerLeaseAllowsDefaultWarmupBeforeNextRecipeCheck() {
        int defaultWarmup = 20;
        int mmceInitialSearchDelay = 20;
        assertTrue(WorkManager.LEASE_TICKS >= defaultWarmup + mmceInitialSearchDelay);
    }
}
