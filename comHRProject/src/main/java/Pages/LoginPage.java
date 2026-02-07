package Pages;import utils.Commonutil1;
import utils.TestNGUtils;

public class LoginPage {
	private String by_username="input[name='txtUserName']";
	private String by_password="input[name='txtPassord']";
	private String by_login="input[name='Submit']";
	private String by_welcomePage ="xpath=[/html/body/div[3]/ul/li[1]";///html/body/div[3]/ul/li[1]
	
	public void login() {
		try {
			Commonutil1.entervalue2(getusername(), "selenium");
			Commonutil1.entervalue2(getpassword(),"selenium");
			Commonutil1.clickElement(getLogin());
			System.out.println("Welcome to github ");
			
		}catch(Exception e) {
			
			TestNGUtils.assertFail(e.getMessage());
		}
	}
	
	
	public String  getusername() {
		return by_username;
	}
		public String  getpassword() {
			return by_password;
		}
		
			public String  getLogin() {
				
				return by_login;
			}
			
				public String  welcomePage() {
					return by_welcomePage;
					
				}
	

	}



