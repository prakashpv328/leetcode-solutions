class Foo {
    boolean isFirstFinish=false;
    boolean isSecondFinish=false;

    public Foo() {
        
    }

    public synchronized void first(Runnable printFirst) throws InterruptedException {
        
        // printFirst.run() outputs "first". Do not change or remove this line.

        printFirst.run();
        isFirstFinish=true;
        notifyAll();
    }

    public synchronized void second(Runnable printSecond) throws InterruptedException {
        
        // printSecond.run() outputs "second". Do not change or remove this line.
        while(!isFirstFinish) wait();
        printSecond.run();
        isSecondFinish=true;
        notifyAll();
    }

    public synchronized void third(Runnable printThird) throws InterruptedException {
        
        // printThird.run() outputs "third". Do not change or remove this line.
        while(!isSecondFinish) wait();

        printThird.run();
    }
}