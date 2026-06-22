package com.example.demo.util.snario.InterviewProgram;

class MyThread implements Runnable {

	@Override
	public void run() {
		System.out.println("Herculas==>>!");

	}
}

public class ThreadTesting {
	public static void main(String[] args) {
 
		Runnable run = () -> System.out.println("Hi");
		new Thread(run).start();
	
	}

}
