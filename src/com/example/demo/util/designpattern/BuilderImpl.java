package com.example.demo.util.designpattern;

public class BuilderImpl {
	private String name;
	private String lastName;
	
	public static class Builder {
		
		private String name;
		private String lastName;
		
		public Builder setName(String name) {
			this.name = name;
			return this;
		}
	
		public Builder setLastName(String lastName) {
			this.lastName = lastName;
			return this;
		}
		public BuilderImpl build() {
	          BuilderImpl builderObj =	new  BuilderImpl();
	          builderObj.lastName =this.lastName;
	          builderObj.name= this.name;
	        return builderObj;
		}
	}
}
