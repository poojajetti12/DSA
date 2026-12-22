package VariablesDSA;

public class TrainPlatform {
	public void allocateplatform(byte platform) {
		System.out.println("platform");
	}
	
	//method name is same but no of parameter are different
		public void allocateplatform(int trainnum) {
			System.out.println("trainnum"+trainnum);
		}
		public void allocateplatform(int coaches, int trainnum) {
			System.out.println("trainnum"+trainnum);
			if(coaches>20) {
				System.out.println("allocate special long type plat form"+trainnum);
			}else {
				System.out.println("allocate normal platform:"+trainnum);
			}
		}
		public void allocateplatform(int trainnum,int coaches,boolean isExpress) {
			System.out.println("trainnum:"+trainnum);
			System.out.println("coaches:"+coaches);
			if(isExpress) {
				System.out.println("allocate special express platforms:"+trainnum);
			}else {
				System.out.println("allocate passenger platforms:"+trainnum);
			}
			
		}
		public static void main(String[]args) {
			TrainPlatform tf=new TrainPlatform ();
			tf.allocateplatform(45637);
			System.out.println(".............");
			tf.allocateplatform(45637,28);
			System.out.println(".............");
			tf.allocateplatform(45637,20, true);
			System.out.println(".............");
	}

}
