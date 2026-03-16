package org.example.todoapispring;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class TimeMonitorAspect {
    @Around("@annotation(TimeMonitor)")
    public Object Logging(ProceedingJoinPoint joinPoint) { //#lookdown
        long start = System.currentTimeMillis();
        Object val=null;
        try {
            val=joinPoint.proceed();//execute the join point,here messageService of FakeTodoService

        } catch (Throwable e) {
            System.out.println("Error occurred here");
        } finally {
            long end = System.currentTimeMillis();
            System.out.println("Time taken:" + (end - start)+"ms...");
            System.out.println("Logged in successfullyyyy");

        }
        return val;
//if the exception is not handled here, spring will handle then
    }//advice.
}

//#lookdown
//public void Logging(ProceedingJoinPoint joinPoint) {

/**
 * 🔥 VERY IMPORTANT RULE (Around Advice)
 *
 * If the target method returns a value,
 * then the @Around advice MUST also return that value.
 *
 * Otherwise Spring AOP proxy will return null to the caller.
 *
 * ---------------------------------------------------------
 *
 * ✅ What is happening in this case:
 *
 * The target service method:
 *
 * public String messageService() {
 *     for (long i = 0; i < 1000000000; i++) {
 *     }
 *     return "Todo:From fake todo service";
 * }
 *
 * This method returns a String.
 *
 * BUT the @Around advice is declared as:
 *
 * @Around("@annotation(TimeMonitor)")
 * public void Logging(ProceedingJoinPoint joinPoint)
 *
 * This advice returns void.
 *
 * ---------------------------------------------------------
 *
 * ⚙ Execution Flow:
 *
 * Client calls → Spring AOP Proxy
 * Proxy invokes → Around Advice
 * Around Advice executes → Target Method using joinPoint.proceed()
 *
 * Since the advice does NOT return the result obtained from proceed(),
 * the proxy returns null to the client.
 *
 * Hence the final output becomes null.
 *
 * ---------------------------------------------------------
 *
 * ✅ Correct Approach:
 *
 * Around advice should return Object and must return
 * the result obtained from joinPoint.proceed().
 *
 * Example:
 *
 * @Around("@annotation(TimeMonitor)")
 * public Object Logging(ProceedingJoinPoint joinPoint) throws Throwable {
 *
 *     Object result = joinPoint.proceed();
 *     return result;
 * }
 *
 * ---------------------------------------------------------
 *
 * ⭐ Key Takeaway:
 *
 * Around advice has full control over method execution.
 * It is responsible for:
 * 1. Calling the target method.
 * 2. Returning the target method result.
 *
 * If result is not returned → Spring will return null.
 */

//Note the logging will still come before because of spring handling logging in different way so dont get confused
//under the hoood it is still coming before or after

//if we will use third party loggers we can then differentiate out clearly