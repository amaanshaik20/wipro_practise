package com.wipro.day9;
//Decorator Pattern	
interface Tea{
	void brew();
}
 
class BasicTea implements Tea{
	public void brew() {
		System.out.print("Tea ");
	}
}
class CustomTea implements Tea {
	protected Tea tea;//important (creating reference of the Tea interface)
	public CustomTea(Tea tea){
		this.tea=tea;
	}	
	@Override
	public void brew() {
		this.tea.brew();
	}	
}
class MilkTea extends CustomTea {
	public MilkTea(Tea tea) {
		super(tea);
	}	
	public void brew() {
		super.brew();//calling overridden method from the base class CustomTea 
		System.out.println("with milk and sugar");
	}	
}
 
class GingerTea extends CustomTea{
	public GingerTea(Tea tea) {
		super(tea);		
	}
	public void brew() {
		super.brew();
		System.out.println("with ginger flavor");
	}	
}
class LemonTea extends CustomTea{
	public LemonTea(Tea tea) {
		// TODO Auto-generated constructor stub
		super(tea);
	}
	public void brew() {
		super.brew();
		System.out.println("With Lemon ");
	}
}