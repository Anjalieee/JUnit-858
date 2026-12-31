import java.beans.Transient;
import  org.junit.*;


public class addTest{
    @Test
    public void test1forAdd(){
        add add_var=new add();
        Assert.assertEquals(9, add_var.addNumbers(5, 4));
        Assert.assertEquals(-9, add_var.addNumbers(-5, -4));
        Assert.assertEquals(209, add_var.addNumbers(209, 0));
        Assert.assertNotEquals(109, add_var.addNumbers(209, 0));

    }
}