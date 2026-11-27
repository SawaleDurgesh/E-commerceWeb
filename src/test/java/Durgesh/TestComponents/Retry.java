package Durgesh.TestComponents;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;
import Durgesh.TestComponents.Retry;

public class Retry implements IRetryAnalyzer{

	int count  = 0;
	int maxTry = 1;
	
	/// this method for flaky test
	
	@Override
	public boolean retry(ITestResult result) {
		// TODO Auto-generated method stub
		if(count<maxTry) {
			count++;
			return true;
		}
		
		return false;
	}

}
