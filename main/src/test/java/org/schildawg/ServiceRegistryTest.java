package org.schildawg;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ServiceRegistryTest {

    interface TestService {
        void performAction();
    }

    static class TestServiceImpl implements TestService {
        @Override
        public void performAction() {
        }
    }

    static class DependentService {
        private TestService testService;

        public void setTestService(TestService testService) {
            this.testService = testService;
        }

        public TestService getTestService() {
            return testService;
        }
    }

    @Test
    void testRegisterAndRetrieveService() {
        ServiceRegistry registry = ServiceRegistry.getInstance();
        TestServiceImpl testService = new TestServiceImpl();
        registry.registerService(TestService.class, testService);

        TestService retrievedService = registry.getService(TestService.class);
        assertNotNull(retrievedService);
        assertEquals(testService, retrievedService);
    }

    @Test
    void testAutowireDependencies() {
        ServiceRegistry registry = ServiceRegistry.getInstance();
        TestServiceImpl testService = new TestServiceImpl();
        registry.registerService(TestService.class, testService);

        DependentService dependentService = new DependentService();
        registry.registerService(DependentService.class, dependentService);

        registry.autowire();

        assertNotNull(dependentService.getTestService());
        assertEquals(testService, dependentService.getTestService());
    }
}