package com.credentek.fantailp.util;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.PrintStream;
import java.util.ResourceBundle;

import org.apache.logging.log4j.*;

public class PathRead {

	protected Logger log = LogManager.getLogger(PathRead.class);

	public String getPath(String queryID)
	{

		ResourceBundle resourceBundle = ResourceBundle.getBundle("CommonPath");
		
		try 
		{
			String queryString = resourceBundle.getString(queryID);

			log.info("Path" + queryID + " = " + queryString);

			return queryString;
			
		} catch (Exception e)
		{
			log.error("Exception :"+e);
			
			return "error";
		
		}
		
	}
	
	public static  void name() throws FileNotFoundException
	{
		try 
		{
			File file = new File("/home/credentek/Desktop/log/fantailp.txt");
			if(!file.exists())
			{
				file.createNewFile();
			}
			
			PrintStream out = new PrintStream(new FileOutputStream(file));
			System.setOut(out); 
		} 
		catch (FileNotFoundException e) {
			
		}
		catch (Exception e) {
			
		} 
		
	}

	public String getMessageProperty(String queryID) {
		log.info("In getMessageProperty() of PathRead");
		ResourceBundle resourceBundle = ResourceBundle.getBundle("FILEPATH");
		String queryString = resourceBundle.getString(queryID);					
		return queryString;
	}
	
	public String getCountryName(String queryID) {
		log.info("In getCountryName() of PathRead");
		ResourceBundle resourceBundle = ResourceBundle.getBundle("COUNTRY_CODE_NAME");
		String queryString = resourceBundle.getString(queryID);					
		return queryString;
	}
	
	public String getMerchantCountry(String queryID) {	
		log.info("In getMerchantCountry() of PathRead");
		ResourceBundle resourceBundle = ResourceBundle.getBundle("COUNTRY_CD_MERCHANT_COUNTRY");
		String queryString = resourceBundle.getString(queryID);					
		return queryString;
	}
	
	public String getRegionCountry(String queryID) {	
		log.info("In getRegionCountry() of PathRead");
		ResourceBundle resourceBundle = ResourceBundle.getBundle("COUNTRY_REGION");
		String queryString = resourceBundle.getString(queryID);					
		return queryString;
	}
	
	public String getTagRegularExpression(String queryID) {	
		log.info("In getTagRegularExpression() of PathRead");
		ResourceBundle resourceBundle = ResourceBundle.getBundle("CommonRegexDCF");
		String queryString = resourceBundle.getString(queryID);					
		return queryString;
	}
	
	
	
}
