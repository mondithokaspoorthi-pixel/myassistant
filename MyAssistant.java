// TODO Auto-generated method stub
		import java.util.Scanner;
		import java.awt.Desktop;
		import java.net.URI;
		import java.time.LocalDateTime;

		public class MyAssistant {

		    public static void main(String[] args) {
		        Scanner sc = new Scanner(System.in);
		        System.out.println("Hello Spoorthi! I'm your Assistant 💬");
		        System.out.println("How can I help you today?");

		        while (true) {
		            System.out.print("You: ");
		            String command = sc.nextLine().toLowerCase();

		            if (command.contains("hello") || command.contains("hi") ) {
		                System.out.println("Assistant: Hello Spoorthi 💖, nice to see you!");
		            } else if (command.contains("time") || command.contains("date")) {
		                System.out.println("Assistant: The current date and time is " + LocalDateTime.now());
		            } else if (command.contains("open youtube")) {
		                openWebsite("https://www.youtube.com");
		            } else if (command.contains("open google")) {
		                openWebsite("https://www.google.com");
		            } else if (command.contains("open meesho")) {
		                openWebsite("https://www.meesho.com");
		            } else if (command.contains("open myntra")) {
		                openWebsite("https://www.myntra.com");
		            } else if (command.contains("bye") || command.contains("exit")) {
		                System.out.println("Assistant: Bye Spoorthi 👋 Have a great day!");
		                break;
		            } else {
		                System.out.println("Assistant: Sorry, I didn’t understand that 🫤");
		            }
		        }
  
		        sc.close();
		    }

		    public static void openWebsite(String url) {
		        try {
		            Desktop.getDesktop().browse(new URI(url));
		            System.out.println("Assistant: Opening " + url + " for you 🌐");
		        } catch (Exception e) {
		            System.out.println("Assistant: Oops! Couldn’t open that site 😅");
		        }
		    }
		

	}
