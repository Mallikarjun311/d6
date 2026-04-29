package org.example;

public class App {
        public int add(int a,int b){
            return a+b;
        }
        public static void main(String[] args){
            org.example.App app = new org.example.App();
            int result = app.add(2,3);
            System.out.println("2+3 =" + result);
            System.out.println("Application executed successfully!");
        }
    }



