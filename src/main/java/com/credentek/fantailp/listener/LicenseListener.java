package com.credentek.fantailp.listener;

import java.util.Date;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationListener;
import org.springframework.context.event.ContextRefreshedEvent;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;
import org.springframework.stereotype.Component;

import com.credentek.fantailp.config.AsyncConfig;
import com.credentek.fantailp.core.Sequence;
import com.credentek.fantailp.dao.AuthorDao;
import com.credentek.fantailp.entity.Ftp_License_Component_Mst;

import com.credentek.fantailp.entity.Ftp_License_Pre_Allocation_Mst;
import com.credentek.fantailp.service.LicenseScheduledServiceImpl;
import com.credentek.fantailp.service.LicenseThreadConfigServiceImpl;

@Component
public class LicenseListener implements ApplicationListener<ContextRefreshedEvent> {

	private static final Logger log = LogManager.getLogger(LicenseListener.class);

	private final ExecutorService executorService = Executors.newFixedThreadPool(3);

	@Autowired
	private LicenseScheduledServiceImpl licenseScheduledService;
	
	@Autowired
	private AuthorDao authorDao;

	@Autowired
	private LicenseThreadConfigServiceImpl runtimeConfigService;

	@Autowired
	private AsyncConfig asyncConfig;

	@Autowired
	private Sequence mSequnce;
	
	@Override
	public void onApplicationEvent(ContextRefreshedEvent event) {

		log.info("Inside onApplicationEvent() :" + event);
		try {
			
			mSequnce.loadAllSeq();
//			// Submit the release task
//			executorService.submit(this::executeLicenseReleaseTask);
//
//			// Submit the renew task
			executorService.submit(this::executeLicenseRenewTask);
//
//			// Submit the licenExpiryAlert task
			executorService.submit(this::executeLicenseWillExpiredAlertTask);

			// Delete the Unassigned License from Pre-Allocation Mst Table
			executorService.submit(this::executeDeleteUnassignedLicenseTask);

		} catch (Exception e) {
			log.error("Exception occurred: ", e);
		} finally {
			executorService.shutdown();
		}
	}

//	private void executeLicenseReleaseTask() {
//		ThreadPoolTaskExecutor licenseReleaseTaskExecutor = (ThreadPoolTaskExecutor) asyncConfig.threadPoolLicenseReleaseExecutor();
//		licenseReleaseTaskExecutor.execute(() -> {
//			while (true) {
//				try {
//					List<Ftp_License_Pre_Allocation_Mst> pLicenseReleaseRequest = licenseScheduledService
//							.findNamedPoolRecords();
//					log.info("Total = " + pLicenseReleaseRequest.size() + " Named Pool Requests Arrived At "
//							+ new Date());
//					for (Ftp_License_Pre_Allocation_Mst singleNamedRecord : pLicenseReleaseRequest) {
//						licenseScheduledService.resetPoolSize(singleNamedRecord);
//					}
//
//					log.info("executeLicenseReleaseTask");
//					Thread.sleep(runtimeConfigService.getThreadSleepTime("LICENSE_RELEASE") * 60 * 1000);
//				} catch (InterruptedException e) {
//					Thread.currentThread().interrupt();
//				}
//			}
//		});
//	}

	private void executeLicenseRenewTask() {
		ThreadPoolTaskExecutor licenseRenewTaskExecutor = (ThreadPoolTaskExecutor) asyncConfig
				.threadPoolLicenseReneweExecutor();
		licenseRenewTaskExecutor.execute(() -> {
			while (true) {
				try {
					List<Ftp_License_Component_Mst> pLicenseRenewRequest = licenseScheduledService
							.findLicenseExpiredRecords();
					log.info("Total = " + pLicenseRenewRequest.size() + " License Renew Requests Arrived At "
							+ new Date());
					for (Ftp_License_Component_Mst singleExpiredRecord : pLicenseRenewRequest) {
						licenseScheduledService.licenseRenewProcess(singleExpiredRecord);
					}

					log.info("executeLicenseRenewTask");
					Thread.sleep(runtimeConfigService.getThreadSleepTime("LICENSE_RENEW") * 60 * 1000);
				} catch (InterruptedException e) {
					Thread.currentThread().interrupt();
				} 
			}
		});
	}

	private void executeLicenseWillExpiredAlertTask() {
		
		ThreadPoolTaskExecutor licenseWillExpiredAlertTaskExecutor = (ThreadPoolTaskExecutor) asyncConfig
				.threadPoolLicenseWillExpiredAlertExecutor();
		licenseWillExpiredAlertTaskExecutor.execute(() -> {
			while (true) {
				try {
					List<Object[]> pLicenseWillExpiredRequest = licenseScheduledService.findLicenseWillExpiredRecords();
					log.info("Total = " + pLicenseWillExpiredRequest.size() + " License Expired Requests Arrived At "
							+ new Date());
					for (Object[] singleExpiredRecord : pLicenseWillExpiredRequest) {
						 licenseScheduledService.licenseWillExpiredRecordsAddInComProcessAlertDtl(singleExpiredRecord);
					}

					log.info("executeLicenseWillExpiryAlertTask");
					Thread.sleep(runtimeConfigService.getThreadSleepTime("LICENSE_EXPIRY_ALERT") * 60 * 1000);
				} catch (InterruptedException e) {
					Thread.currentThread().interrupt();
				}
			}
		});
	}

	private void executeDeleteUnassignedLicenseTask() {
		ThreadPoolTaskExecutor deleteLicenseTaskExecutor = (ThreadPoolTaskExecutor) asyncConfig
				.threadPoolLicenseReleaseExecutor();
		deleteLicenseTaskExecutor.execute(() -> {
			while (true) {
				try {
					log.info("Inside DeleteUnassignedLicenseTask");
					List<Ftp_License_Pre_Allocation_Mst> pLicenseReleaseRequest = licenseScheduledService.findUnAssignedLicenseRecords();
					log.info("Total UnAssigned License key find :- " + pLicenseReleaseRequest.size());
					for (Ftp_License_Pre_Allocation_Mst singleNamedRecord : pLicenseReleaseRequest) {
						licenseScheduledService.deleteUnAssignedRecords(singleNamedRecord);
					}

					Thread.sleep(runtimeConfigService.getThreadSleepTime("UN-ASSIGNED_LICENSE_DELETE") * 60 * 1000);
					log.info("Going to sleep DeleteUnassignedLicenseTask");
				} catch (InterruptedException e) {
					Thread.currentThread().interrupt();
					log.info("ERROR : executeDeleteUnassignedLicenseTask", e);
				} catch (Exception e) {
					Thread.currentThread().interrupt();
					log.info("ERROR : executeDeleteUnassignedLicenseTask", e);
				}
			}
		});
	}
}
