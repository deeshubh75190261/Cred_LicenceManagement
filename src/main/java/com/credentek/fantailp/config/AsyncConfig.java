package com.credentek.fantailp.config;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ThreadPoolExecutor;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;
import org.springframework.web.filter.OncePerRequestFilter;

import com.credentek.fantailp.service.LicenseThreadConfigServiceImpl;

@Configuration
@EnableAsync
public class AsyncConfig {

	private static final Logger log = LogManager.getLogger(AsyncConfig.class);

	@Autowired
	private LicenseThreadConfigServiceImpl runtimeConfigService;

//	@Bean
//	public FilterRegistrationBean<HostHeaderFilter> hostHeaderFilterRegistration() {
//	    FilterRegistrationBean<HostHeaderFilter> registrationBean = new FilterRegistrationBean<>();
//	    registrationBean.setFilter(new doFilterInternal());
//	    registrationBean.addUrlPatterns("/*"); // Use "/*" to match all paths
//	    return registrationBean;
//	}
//
//	@Order(1)
//	private static class HostHeaderFilter extends OncePerRequestFilter {
//
//	    // Define your whitelist of allowed FQDNs
//	    private final List<String> allowedHosts = Arrays.asList("192.168.0.153:3000");
//
//	    @Override
//	    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
//	        String requestHost = request.getHeader("192.168.0.145:8070");
//
//	        // Check if the request host is in the whitelist
//	        if (!isHostAllowed(requestHost)) {
//	            response.setStatus(HttpServletResponse.SC_FORBIDDEN);
//	            response.getWriter().write("Access denied");
//	            return;
//	        }
//
//	        // Proceed with the filter chain
//	        filterChain.doFilter(request, response);
//	    }
//
//	    private boolean isHostAllowed(String host) {
//	        // Ensure host is not null and matches the allowed host without the protocol
//	        return host != null && host.equals("192.168.0.153:3000");
//	    }
//	}

	@Bean(name = "threadPoolLicenseReleaseExecutor")
	public Executor threadPoolLicenseReleaseExecutor() {
		ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();
		configureExecutor(executor, "LICENSE_RELEASE");
		executor.setThreadNamePrefix("LICENSE_RELEASE-Thread-");
		executor.initialize();
		return executor;
	}

	@Bean(name = "threadPoolLicenseRenewExecutor")
	public Executor threadPoolLicenseReneweExecutor() {
		ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();
		configureExecutor(executor, "LICENSE_RENEW");
		executor.setThreadNamePrefix("LICENSE_RENEW-Thread-");
		executor.initialize();
		return executor;
	}

	@Bean(name = "threadPoolLicenseExpiredAlertExecutor")
	public Executor threadPoolLicenseWillExpiredAlertExecutor() {
		ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();
		configureExecutor(executor, "LICENSE_EXPIRY_ALERT");
		executor.setThreadNamePrefix("LICENSE_EXPIRY_ALERT-Thread-");
		executor.initialize();
		return executor;
	}

	@Bean(name = "threadUnAssignedLicenseReleaseExecutor")
	public Executor threadUnAssignedLicenseReleaseExecutor() {
		ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();
		configureExecutor(executor, "UN-ASSIGNED_LICENSE_DELETE");
		executor.setThreadNamePrefix("UN-ASSIGNED_LICENSE_DELETE-Thread-");
		executor.initialize();
		return executor;
	}

	private void configureExecutor(ThreadPoolTaskExecutor executor, String serviceName) {

		int corePoolSize = runtimeConfigService.getCorePoolSize(serviceName);
		int maxPoolSize = runtimeConfigService.getMaxPoolSize(serviceName);
		int queueCapacity = runtimeConfigService.getQueueCapacity(serviceName);

		log.info("corePoolSize={}, maxPoolSize={}, queueCapacity={}", corePoolSize, maxPoolSize, queueCapacity);

		executor.setCorePoolSize(corePoolSize);
		executor.setMaxPoolSize(maxPoolSize);
		executor.setQueueCapacity(queueCapacity);
		executor.setRejectedExecutionHandler(new ThreadPoolExecutor.CallerRunsPolicy());

		log.info("" + serviceName + " configured successfully with corePoolSize={}, maxPoolSize={}, queueCapacity={}",
				corePoolSize, maxPoolSize, queueCapacity);
	}

	@Bean
	public FilterRegistrationBean<InputSanitizationFilter> loggingFilter() {
		FilterRegistrationBean<InputSanitizationFilter> registrationBean = new FilterRegistrationBean<>();

		registrationBean.setFilter(new InputSanitizationFilter());
		registrationBean.addUrlPatterns("/submit/*");

		return registrationBean;
	}
}
