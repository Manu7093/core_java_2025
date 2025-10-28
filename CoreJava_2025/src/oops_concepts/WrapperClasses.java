package fundamental;

public class WrapperClasses {

	public static void main(String[] args) {
		byte b1 = 100; // primitive
		
//		String str1 = b1; // Implicit conversion // primitive to non primitive
//		String str2 = (string) b1; // Explicit conversion//primitive to non primitive

        String str = "100";
        
//      byte b2 = str ; // Implicit conversion //non primitive to primitive
//      byte b2 = (byte)str ; // Explicit conversion//non primitive to primitive

        Boolean bool1 = false;
        Byte byte1 = 100;
        Short short1 = 100;
        Integer int1 = 100;
        Float float1 = 10.5F;
        Long long1 = 1000L;
        Double double1 = 10.5001D;
        Character char1 = 'A';
        
        byte b2 = byte1;//non primitive to primitive with wrapper class
        Byte byte2 = b1;//primitive to non primitive with the wrapper class
        
        byte b3 = 100; // primitive
		
     	String str1 = String.valueOf(b1); // primitive to String
        
        String str3 = "100";
        
        byte b4 = Byte.parseByte(str3); // String to primitive
        short s2 = Short.parseShort(str3); // String to primitive
        int i1 = Integer.parseInt(str3); // String to primitive
        float f1 = Float.parseFloat(str3); // String to primitive
        long l1 = Long.parseLong(str3); // String to primitive
        double d1 = Double.parseDouble(str3); // String to primitive
        
        String str4 = "true";
        boolean bool2 = Boolean.parseBoolean(str4);
        System.out.println(bool2);
        
        String str5 = "Hello";
        		
//        byte b5 = Byte.parseByte(str5); //Error		
        
        boolean bool3 = Boolean.parseBoolean(str5);
        System.out.println(bool3);
       
        String str6 = "A";
        char ch = str.charAt(0);
        System.out.println(ch);
        
        System.out.println(Byte.MIN_VALUE);
        System.out.println(Byte.MAX_VALUE);
        
	}

}
