package files;

public class Libpayload {
	
	public static String libpayload(String isbn, String aisle) {
	return "{\r\n"
			+ "\r\n"
			+ "\"name\":\"Learn Appium Automation with Java\",\r\n"
			+ "\"isbn\":\""+isbn+"\",\r\n"
			+ "\"aisle\":\""+aisle+"\",\r\n"
			+ "\"author\":\"John foe\"\r\n"
			+ "}";

}
	public static String delBook(String ID)
	{
		return "{\r\n"
				+ " \r\n"
				+ "\"ID\" : \""+ID+ "\"\r\n"
				+ " \r\n"
				+ "} ";
	}
}