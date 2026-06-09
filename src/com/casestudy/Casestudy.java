package com.casestudy;

public class Casestudy {

    // A simple class with a finalize method
    static class DemoObject {
        private int id;

        DemoObject(int id) {
            this.id = id;
        }

        @Override
        protected void finalize() throws Throwable {
            System.out.println("Object with id " + id + " is being garbage collected");
        }
    }

    public static void main(String[] args) {
        // Creating objects
        DemoObject obj1 = new DemoObject(1);
        DemoObject obj2 = new DemoObject(2);

        // Nullifying references so they become eligible for GC
        obj1 = null;
        obj2 = null;

        // Requesting garbage collection
        System.out.println("Requesting garbage collection...");
        System.gc();

        // Adding a delay so GC has time to run
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("End of program");
    }
}