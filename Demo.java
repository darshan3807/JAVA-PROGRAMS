class MyThread extends Thread{
@Override 
    public void run(){
        for (int i=1; i<=5; i++){
            System.out.println(getName()+ ":" +i);
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}

class MyTask implements Runnable{
    public void run(){
        for (int i=1; i<=5; i++){
            System.out.println(Thread.currentThread().getName()+ ":" +i);

            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}

    public static void main(String [] args){

        MyThread t1 = new MyThread();
        MyThread t2 = new MyThread();

        t1.setName("Thread-A");
        t2.setName("Thread-B");


        t1.start();
        t2.start();

        MyTask task = new MyTask();
        Thread t1 = new Thread(task);
        Thread t2 = new Thread(task);

        t1.setName("Thread-A");
        t1.setPriority(Thread.MAX_PRIORITY);
        t2.setName("Thread-B");
        t2.setPriority(Thread.MAX_PRIORITY);

        t1.start();
        t2.start();
    }
}