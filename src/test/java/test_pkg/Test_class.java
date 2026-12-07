package test_pkg;

import org.testng.annotations.Test;

import base_pkg.Base_class;

public class Test_class extends Base_class{

	@Test
	public void testmthd() {
		Page_classobj.loginmthd("student" , "Password123");
}
}