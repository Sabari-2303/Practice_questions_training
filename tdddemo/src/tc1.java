import static org.junit.Assert.*;

import org.junit.Test;

public class tc1 {

	@Test
	public void test() {
		fail("Not yet implemented");
		calc obj=new calc();
		int a=2,b=4,expoutput=7,actoutput;
		actoutput=obj.addNumbers(a,b);
		assertEquals(actoutput,expoutput);
	}

}
