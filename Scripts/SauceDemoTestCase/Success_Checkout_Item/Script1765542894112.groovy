import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testng.keyword.TestNGBuiltinKeywords as TestNGKW
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys

WebUI.openBrowser('')

WebUI.navigateToUrl('https://www.saucedemo.com/')

WebUI.setText(findTestObject('LoginPage/Username'), 'standard_user')

WebUI.delay(1)

WebUI.setText(findTestObject('LoginPage/Password'), 'secret_sauce')

WebUI.delay(1)

WebUI.click(findTestObject('LoginPage/ButtonLogin'), FailureHandling.STOP_ON_FAILURE)

WebUI.delay(1)

WebUI.click(findTestObject('AddToCart/Bike-Light'))

WebUI.delay(1)

WebUI.scrollToElement(findTestObject('AddToCart/ShoppingCartContainer'), 0)

WebUI.delay(1)

WebUI.click(findTestObject('AddToCart/ShoppingCartContainer'))

WebUI.delay(1)

WebUI.scrollToElement(findTestObject('AddToCart/btn_checkout'), 0)

WebUI.delay(1)

WebUI.click(findTestObject('AddToCart/btn_checkout'))

WebUI.delay(1)

WebUI.setText(findTestObject('AddToCart/buyer_firstName'), 'Wulan nurfadilah Sulistiani')

WebUI.delay(1)

WebUI.setText(findTestObject('AddToCart/buyer_lastName'), 'SastraRaharja')

WebUI.delay(1)

WebUI.setText(findTestObject('AddToCart/ZipPostalCode'), '99999')

WebUI.delay(1)

WebUI.click(findTestObject('AddToCart/button_continue'))

WebUI.delay(1)

WebUI.scrollToElement(findTestObject('AddToCart/button_finish'), 0)

WebUI.delay(1)

WebUI.click(findTestObject('AddToCart/button_finish'))

WebUI.delay(1)

WebUI.click(findTestObject('AddToCart/back_to_home'))

WebUI.closeBrowser()

