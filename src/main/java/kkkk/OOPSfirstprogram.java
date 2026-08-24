package kkkk;
class instagram{
	static void scrollreels()
	{
		System.out.println("Scroll");
	}
	static void commentreels()
	{
		System.out.println("Comment");
	}
	static void sharereels()
	{
		System.out.println("Share");
	}
}

class gmail{
	static void sendmail()
	{
		System.out.println("Draftmail and send");
	}
}

class whatsapp{
static void sendmessage()
{
	System.out.println("Send message");
}
static void voicenote()
{
	System.out.println("Hear Voice note");
}
}

public class OOPSfirstprogram {
	public static void main(String[]args) {
	 instagram navi=new instagram();
	 navi.scrollreels();
	 navi.commentreels();
	 navi.sharereels();
	
	 gmail navee=new gmail();
	 navee.sendmail();
	 
	 whatsapp neela=new whatsapp();
	 neela.sendmessage();
	 neela.voicenote();
	 
	}
	
}

