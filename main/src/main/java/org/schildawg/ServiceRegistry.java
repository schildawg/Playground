package org.schildawg;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

public class ServiceRegistry {
    private static final ServiceRegistry INSTANCE = new ServiceRegistry();
    private final Map<Class<?>, Object> services = new HashMap<>();

    private ServiceRegistry() {
        // Private constructor to prevent instantiation
    }

    /**
     * Gets the singleton instance of the ServiceRegistry.
     *
     * @return The singleton instance.
     */
    public static ServiceRegistry getInstance() {
        return INSTANCE;
    }

    /**
     * Registers a service implementation for a given interface.
     *
     * @param interfaceType The interface class.
     * @param implementation The implementation object.
     */
    public <T> void registerService(Class<T> interfaceType, T implementation) {
        services.put(interfaceType, implementation);
    }

    /**
     * Retrieves a service implementation by its interface.
     *
     * @param interfaceType The interface class.
     * @return The implementation object, or null if not found.
     */
    public <T> T getService(Class<T> interfaceType) {
        return interfaceType.cast(services.get(interfaceType));
    }

    /**
     * Autowires dependencies into all registered services by looking for setter methods.
     */
    public void autowire() {
        for (Object service : services.values()) {
            Class<?> serviceClass = service.getClass();
            for (Method method : serviceClass.getDeclaredMethods()) {
                if (isSetterMethod(method)) {
                    Class<?> parameterType = method.getParameterTypes()[0];
                    Object dependency = services.get(parameterType);
                    if (dependency != null) {
                        try {
                            method.setAccessible(true);
                            method.invoke(service, dependency);
                        }
                        catch (Exception e) {
                            throw new RuntimeException("Failed to autowire dependency: " + method.getName(), e);
                        }
                    }
                }
            }
        }
    }

    /**
     * Checks if a method is a setter method.
     *
     * @param method The method to check.
     * @return True if the method is a setter method, false otherwise.
     */
    private boolean isSetterMethod(Method method) {
        return method.getName().startsWith("set") &&
                method.getParameterCount() == 1 &&
                method.getReturnType().equals(void.class);
    }
}