package com.base;

import java.io.File;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.junit.Assert;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public abstract class Base_Class {
	
public  static WebDriver driver;
	
	
	protected static void browserLaunch(String browser) {
		try {
			if(browser.equalsIgnoreCase("chrome")) {
				driver = new ChromeDriver();
	     		}else if(browser.equalsIgnoreCase("firefox")){
				driver = new FirefoxDriver();	
				} else if (browser.equalsIgnoreCase("edge")) {
				 driver = new EdgeDriver(); 		
				}
			
		} catch (Exception e) {
			Assert.fail("ERROR: OCCURED DURING BROWSER LAUNCH");
		}
		driver.manage().window().maximize();
	}
	
	protected static void browserClose() {
		try {
			driver.close();
		}catch(Exception e) {
			Assert.fail("ERROR: OCCURED DURING BROWSER CLOSING");

		}
	}
	
	protected static void browserTerminated() {
		try {
			driver.quit();
		}catch(Exception e) {
			Assert.fail("ERROR: OCCURED DURING BROWSER QUITING");
		}
	}
	
	protected static void navigateTo(String newUrl) {
		try {
			driver.navigate().to(newUrl);
		}catch(Exception e){
			Assert.fail("ERROR: OCCURED DURING NAVIGATE TO");

		}
	}
	
	protected static void navigation(String function) {
		try {
			if(function.equalsIgnoreCase("back")) {
				driver.navigate().back();
			}else if(function.equalsIgnoreCase("forward")){
				driver.navigate().forward();
			}else if(function.equalsIgnoreCase("refresh")) {
				driver.navigate().refresh();
			}
		} catch (Exception e) {
			Assert.fail("ERROR: OCCURED DURING NAVIGATION");
		}	
	}
	
	protected static void launchurl(String url) {
		try {
			driver.get(url);
		}catch(Exception e) {
			Assert.fail("ERROR: OCCURED DURING BROWSER LAUNCH");
		}
	}
	
	protected static void handleAlert(String type) {
		try{
			Alert alert = driver.switchTo().alert();
			if(type.equalsIgnoreCase("accept")) {
				alert.accept();
			}else if (type.equalsIgnoreCase("dismiss")) {
				alert.dismiss();
			}
		}catch(Exception e) {
			Assert.fail("ERROR: OCCURED DURING ALERT");
		}
	}
	
	protected static void mouseAction(WebElement element,String actionType) {
		   
		try {
			 Actions action = new Actions(driver);
			if(actionType.equalsIgnoreCase("click")) {
				action.click(element).perform();	
			}else if(actionType.equalsIgnoreCase("double click")) {
				action.doubleClick(element).perform();
			}else if (actionType.equalsIgnoreCase("right click")) {
				action.contextClick(element).perform();
			}else if(actionType.equalsIgnoreCase("mouse hover")) {
				action.moveToElement(element).perform();
			}else if(actionType.equalsIgnoreCase("click and hold")) {
				action.clickAndHold(element).perform();
			}else if (actionType.equalsIgnoreCase("release")) {
				action.release(element).perform();
			}
			
		}catch (Exception e) {
			Assert.fail("ERROR: OCCURED DURING MOUSE ACTION");
		}
	}
	
	protected static void dragAndDrop(WebElement sourseElement,WebElement targetElement ) {
		
		 try {
			 Actions action = new Actions(driver);
			 action.dragAndDrop(sourseElement, targetElement).perform();
		    } catch (Exception e) {
		        Assert.fail("ERROR: OCCURED DURING DRAG AND DROP");
		    }
		
	}
	
	protected static void indexFrame( int index ) {
		try {
			driver.switchTo().frame(index);
		}catch(Exception e) {
			Assert.fail("ERROR: OCCURED DURING FRAME BY INDEX");
		}
	}
	
	protected static void frameIdOrName( String idOrName ) {
		try {
			driver.switchTo().frame(idOrName);
		}catch(Exception e) {
			Assert.fail("ERROR: OCCURED DURING FRAME BY ID OR NAME");
		}
	}
	
	protected static void frameWebElement( WebElement element ) {
		try {
			driver.switchTo().frame(element);
		}catch(Exception e) {
			Assert.fail("ERROR: OCCURED DURING FRAME BY WEBELEMENT");
		}
	}
	
	 protected static void switchToParentFrame() {
	        try {
	            driver.switchTo().parentFrame();
	        } catch (Exception e) {
	            Assert.fail("ERROR: OCCURED DURING SWITCHING TO PARENT FRAME");
	        }
	    }
	 
	  protected static void switchToDefaultContent() {
	        try {
	            driver.switchTo().defaultContent();
	        } catch (Exception e) {
	            Assert.fail("ERROR: OCCURED DURING SWITCHING TO DEFAULT CONTENT");
	        }
	  }
	  
	  protected static void windowHandles(int num) {
		  try {
			List <String> allWindows = new ArrayList(driver.getWindowHandles());
			driver.switchTo().window(allWindows.get(num));
		}catch(Exception e){
            Assert.fail("ERROR: OCCURED DURING WINDOW HANDLES");

		}
	  } 
     protected static void selectOption(WebElement element,String type,String value) {
	      try {
		  Select select = new Select(element);
		  if(type.equalsIgnoreCase("text")) {
			  select.selectByVisibleText(value);
		  }else if(type.equalsIgnoreCase("index")) {
			  select.selectByIndex(Integer.parseInt(value));
		  }else if (type.equalsIgnoreCase("value")) {
			  select.selectByValue(value);
		  }
	  }catch(Exception e) {
          Assert.fail("ERROR: OCCURED DURING VALUE SELECTION");

	     }
       } 	

     protected static void deselectOption(WebElement element,String type,String value) {
	  try {
		  Select select = new Select(element);
		  if(type.equalsIgnoreCase("text")) {
			  select.deselectByVisibleText(value);
		  }else if(type.equalsIgnoreCase("index")) {
			  select.deselectByIndex(Integer.parseInt(value));
		  }else if (type.equalsIgnoreCase("value")) {
			  select.deselectByValue(value);
		  }
	  }catch(Exception e) {
          Assert.fail("ERROR: OCCURED DURING VALUE DESELECTION");

	  }
  }
     
     protected static void gettingOptions(WebElement element,String type) {
    	 try {
    		 Select select = new Select(element);
    		 if(type.equalsIgnoreCase("all selected options")) {
    			 List<WebElement> allSelectedOptions = select.getAllSelectedOptions();
    			 System.out.println(allSelectedOptions);
    		 }else if(type.equalsIgnoreCase("first selected options")) {
    			 WebElement firstSelectedOption = select.getFirstSelectedOption();
    			 System.out.println(firstSelectedOption);
    		 }else if(type.equalsIgnoreCase("all options")) {
    			 List<WebElement> alloptions = select.getOptions();
    			 System.out.println(alloptions);
    		 }
    	 }catch(Exception e) {
             Assert.fail("ERROR: OCCURED DURING GETTING OPTIONS");

    	 }
     }
     
     protected static void isMultiSelect(WebElement dropdown) {
         try {
             Select select = new Select(dropdown);
              boolean multiple = select.isMultiple();
              System.out.println(multiple);
              
         } catch (Exception e) {
             Assert.fail("ERROR:OCCURED DURING CHECKING DROP DOWN");
            
         }
     }
     protected static void passvalues(WebElement element,String values) {
    	 try {
    		 element.sendKeys(values);
    	 }catch(Exception e) {
    		 System.out.println(e);
    		 Assert.fail("ERROR:OCCURED DURING VALUE PASSING"); 
    	 }
     }
     
     protected static void clickOnElemet(WebElement element) {
    	 try {
    		 element.click();
    	 }catch(Exception e) {
    		 System.out.println(e);
    		 Assert.fail("ERROR:OCCURED DURING CLICKING ELEMENT"); 
    	 }
     }
     
     protected static void elementStatus(WebElement element, String type) {
    	    try {
    	        if (type.equalsIgnoreCase("selected")) {
    	            boolean selected = element.isSelected();
    	            System.out.println(selected);

    	        } else if (type.equalsIgnoreCase("enabled")) {
    	             boolean enabled = element.isEnabled();
    	             System.out.println(enabled);

    	        } else if (type.equalsIgnoreCase("displayed")) {
    	             boolean displayed = element.isDisplayed();
    	             System.out.println(displayed);
    	        }

    	    } catch (Exception e) {
    	        Assert.fail("ERROR:OCCURED DURING CHECKING THE ELEMENT");
    	    }
    	    
    	}
     
     protected static  void  title() {
		try {
				String title = driver.getTitle();
				System.out.println(title);
		}catch(Exception e) {
	        Assert.fail("ERROR:OCCURED DURING GETTING THE TITLE OF THE PAGE");
       }
		 }
     
     protected static void url() {
 		try {
 				String currentUrl = driver.getCurrentUrl();
 				System.out.println(currentUrl);
 		}catch(Exception e) {
 	        Assert.fail("ERROR:OCCURED DURING GETTING CURRENT PAGE URL");
        }
     	  }
     
     protected static void text(WebElement element) {
    	 try {
    		 String text = element.getText();
    		 System.out.println(text);
    	 }catch(Exception e) {
    		 Assert.fail("ERROR:OCCURED DURING GETTING TEXT OF THE WEBELEMENT");
    	 }
     }
     
     protected static void getAlertText() {
    	    try {
    	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    	        Alert alert = wait.until(ExpectedConditions.alertIsPresent());

    	        String alertText = alert.getText();
    	        System.out.println("Alert Text: " + alertText);

    	    } catch (Exception e) {
    	        Assert.fail("ERROR: OCCURED DURING GETTING ALERT TEXT");
    	    }
    	}
     
     protected static void setImplicitWait(long seconds) {
         try {
             driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(seconds));
         } catch (Exception e) {
             Assert.fail("ERROR:OCCURED DURING IMPLICIT WAIT");
         }
     }
     
     protected static void setExplicitWait(WebElement element, long seconds) {
         try {
             WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(seconds));
             wait.until(ExpectedConditions.visibilityOf(element));
         } catch (Exception e) {
             Assert.fail("ERROR:OCCURED DURING EXPLICIT WAIT");
         }
     }
     
     protected static void takeScreenshot(String filePath) {
    	 try {
             File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
             File destFile = new File(filePath);
             FileHandler.copy(srcFile, destFile);

         } catch (Exception e) {
             Assert.fail("ERROR:OCCURED DURING SCREENSHOT");
         }
     }
     
     protected static void scrollIntoView(WebElement element) {
         try {
             JavascriptExecutor js = (JavascriptExecutor) driver;
             js.executeScript("arguments[0].scrollIntoView();", element);
         } catch (Exception e) {
             Assert.fail("ERROR: OCCURRED DURING SCROLL INTO VIEW JAVASCRIPT");
         }
     }
     
     protected static void clickByJS(WebElement element) {
         try {
             JavascriptExecutor js = (JavascriptExecutor) driver;
             js.executeScript("arguments[0].click();", element);
         } catch (Exception e) {
             Assert.fail("ERROR: OCCURRED DURING JAVASCRIPT CLICK");
         }
     }
     
     protected static void scrollDown(int range) {
         try {
             JavascriptExecutor js = (JavascriptExecutor) driver;
             js.executeScript("window.scrollBy(0,range);");
         } catch (Exception e) {
             Assert.fail("ERROR: OCCURRED DURING SCROLL DOWN");
         }
     }
     
     protected static void scrollUp(int range) {
         try {
             JavascriptExecutor js = (JavascriptExecutor) driver;
             js.executeScript("window.scrollBy(0,-range);");
         } catch (Exception e) {
             Assert.fail("ERROR: OCCURRED DURING SCROLL UP");
         }
     }
     
     protected static void setValueByJS(WebElement element, String value ) {
         try {
             JavascriptExecutor js = (JavascriptExecutor) driver;
             js.executeScript("arguments[0].value='value';", element);
         } catch (Exception e) {
             Assert.fail("ERROR: OCCURRED DURING SET VALUE BY JAVASCRIPT");
         }
     }
     
     
     protected static void rangeJs( String range ) {
         try {
             JavascriptExecutor js = (JavascriptExecutor) driver;
             js.executeScript("window.scrollBy(0,range);");
         } catch (Exception e) {
             Assert.fail("ERROR: OCCURRED DURING SET VALUE BY JAVASCRIPT");
         }
     }
     
     
     
}

  


