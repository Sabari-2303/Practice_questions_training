import static org.testng.Assert.assertEquals;

import org.testng.annotations.Test;

public class stringUtiliyuTest {

  @Test
  public void findLengthTest() {
	  String s="java";
	  int actoutput;
	  int expoutput=4;
	  stringUtiliyu obj=new stringUtiliyu();
	  actoutput=obj.findLength(s);
	  assertEquals(actoutput,expoutput);
	  
	  s="Selenium";
	  expoutput=8;
	  actoutput=obj.findLength(s);
	  assertEquals(actoutput,expoutput);
	  
	  s="jmeter";
	  expoutput=6;
	  actoutput=obj.findLength(s);
	  assertEquals(actoutput,expoutput);
	  
	  
	  
	  
//    throw new RuntimeException("Test not implemented");
  }
}
